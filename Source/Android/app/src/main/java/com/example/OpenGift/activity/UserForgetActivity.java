package com.example.OpenGift.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.OpenGift.MyApplication;
import com.example.OpenGift.R;
import com.example.OpenGift.connect.JWebSocketClient;
import com.google.gson.Gson;

import java.net.URI;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import static com.example.OpenGift.utils.utils.encryptString;
import static com.example.OpenGift.utils.utils.isEmpty;
import static com.example.OpenGift.utils.utils.setStatus;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :忘记密码活动
 * filename : UserForgetActivity.java
 */
public class UserForgetActivity extends AppCompatActivity {
    MyApplication app;
    URI uri;
    EditText et_password;
    TextView status;
    EditText et_verification;
    EditText et_email;
    Button bt_send_verification;
    int num;//用来倒计时的全局变量
    JWebSocketClient client;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_forget_password);
        initView();
        connectServer();
    }

    /**
     * 防止横竖屏切换时销毁activity
     * @param newConfig
     */
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    /**
     初始化
     */
    private void initView(){
        app=(MyApplication)getApplication();
        uri= URI.create("ws://"+app.serverPath+"/wss");
        et_password=findViewById(R.id.et_password);
        et_email=findViewById(R.id.et_email);
        et_verification=findViewById(R.id.et_verification);
        status=findViewById(R.id.tv_status);
        bt_send_verification=findViewById(R.id.bt_send_verification);

        num=60;

        findViewById(R.id.bt_modify).setOnClickListener(v->{
            if(checkEmpty()){
                dbExist("forget");
            }
        });
        findViewById(R.id.bt_send_verification).setOnClickListener(v->{
            if (client != null && client.isOpen()) {
                if(isEmpty(et_email)){
                    setStatus(status,"邮箱不能为空");
                }else {
                    dbExist("validation");
                }
            }else{
                setStatus(status,"服务器连接失败");
            }
        });
        client= new JWebSocketClient(uri) {
            @Override
            public void onMessage(String message) {
                //message就是接收到的消息
                System.out.println("收到的消息为："+message);
                //string转字典
                Gson gson = new Gson();
                Map<String, String> map = new HashMap<String, String>();
                map = gson.fromJson(message, map.getClass());
                setStatus(status,map.get("response"));
                if (map.get("response").equals("密码修改成功")) {
                    new Thread(){
                        @Override
                        public void run() {
                            try {
                                //延时两秒之后进行页面跳转
                                Thread.sleep(2000);
                                //清除用户信息
                                SharedPreferences sp = getSharedPreferences("OpenGift", Context.MODE_PRIVATE);
                                SharedPreferences.Editor editor = sp.edit();
                                editor.remove("id");
                                editor.remove("password");
                                editor.remove("email");
                                editor.apply();
                                //跳转回回主界面
                                Intent newIntent =new Intent(UserForgetActivity.this,MainActivity.class);
                                newIntent.putExtra("清除MainActivity",1);
                                startActivity(newIntent);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    }.start();
                }
            }
        };
    }


    /**
     连接服务器
     */
    private void connectServer(){
        //开启子线程建立服务器连接
        Thread connect_thread=new Thread(){
            @Override
            public void run() {
                //建立服务器连接
                try {
                    if(!client.connectBlocking()){
                        setStatus(status,"服务器连接失败");
                    }else {
                        setStatus(status,"服务器连接成功");
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };
        //开启另一个子线程监听服务器超时
        Thread time_thread=new Thread(){
            @Override
            public void run() {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if(client==null||!client.isOpen()){
                    setStatus(status,"服务器连接超时");
                    //杀死连接线程
                    connect_thread.interrupt();
                }
            }
        };
        time_thread.start();
        connect_thread.start();
    }

    /**
     * 发送用户忘记密码请求
     */
    public void send_forget_request(){
        Map<String, Object> map = new HashMap<>();
        map.put("type", "forget");
        map.put("email", et_email.getText().toString());
        map.put("verification", encryptString(et_verification.getText().toString()));
        map.put("password", encryptString(et_password.getText().toString()));
        //map转string
        Gson gson = new Gson();
        String map_string = gson.toJson(map);
        client.send(map_string);
    }

    /**
     * 发送邮箱验证请求
     */
    public void send_validation_request(){
        System.out.println("邮箱验证");
        final Map<String,Object> map=new HashMap<>();
        //使按钮无效
        runOnUiThread(()->{
            bt_send_verification.setEnabled(false);
        });
        map.put("type","verification");
        map.put("email",et_email.getText().toString());
        //map转string
        Gson gson = new Gson();
        String map_string = gson.toJson(map);
        client.send(map_string);
        //开启子线程倒计时更新ui
        new Thread(){
            @Override
            public void run() {
                while (num>0){
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    runOnUiThread(()->{
                        bt_send_verification.setText("重新发送"+num+"s");
                    });
                }
                runOnUiThread(()->{
                    bt_send_verification.setText("发送验证码");
                    bt_send_verification.setEnabled(true);
                });
                num=60;
            }
        }.start();
    }


    /**
     * 空检查
     */
    public boolean checkEmpty(){
        if (client != null && client.isOpen()) {//服务器连接成功
            if (isEmpty(et_email)) {
                setStatus(status,"邮箱不能为空");
                return false;
            }else if(isEmpty(et_verification)){
                setStatus(status,"验证码不能为空");
                return false;
            }else if(isEmpty(et_password)){
                setStatus(status,"密码不能为空");
                return false;
            }else{
                return true;
            }
        }else {
            setStatus(status,"服务器连接失败");
            return false;
        }
    }

    /**
     * 连接数据库判断邮箱是否存在
     */
    public void dbExist(String type) {
        //开启子线程连接数据库
        new Thread(){
            @Override
            public void run() {
                //连接数据库
                try {
                    Class.forName("com.mysql.jdbc.Driver");//动态加载类
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
                Connection connection=null;
                //连接数据库
                try {
                    connection = (Connection) DriverManager.getConnection("jdbc:mysql://cdb-g76irqy0.cd.tencentcdb.com:10186/mysql", "root", "red-fox-yj2020");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if(connection!=null){
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    String username_sql = "SELECT * FROM USER WHERE email =" + "'"+et_email.getText().toString()+"'"; //要执行的sql语句
                    try {
                        ResultSet result = stmt.executeQuery(username_sql); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
                        if(result.next()){
                            //邮箱存在
                            if(type.equals("forget")) {
                                //修改密码
                                runOnUiThread(() -> {
                                    setStatus(status,"密码重置中...");
                                    send_forget_request();
                                });
                            }
                            else if(type.equals("validation")){
                                //发送验证码
                                runOnUiThread(() -> {
                                    setStatus(status,"发送验证码中...");
                                    send_validation_request();
                                });
                            }
                        }
                        else {
                            //邮箱不存在
                            runOnUiThread(() -> {
                                setStatus(status,"此邮箱还未注册");
                                send_validation_request();
                            });
                        }
                        result.close();
                    } catch (SQLException e) {
                        //数据库查询失败
                        runOnUiThread(() -> {
                            setStatus(status,"数据库查询失败");
                        });
                        e.printStackTrace();
                    }
                    try {//释放链接
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }else{
                    //数据库连接失败
                    runOnUiThread(() -> {
                        setStatus(status,"数据库连接失败");
                    });
                }
            }
        }.start();
    }
}
