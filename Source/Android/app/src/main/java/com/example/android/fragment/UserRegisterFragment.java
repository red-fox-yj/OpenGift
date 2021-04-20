package com.example.android.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.android.R;
import com.example.android.activity.MainActivity;
import com.example.android.connect.JWebSocketClient;
import com.google.gson.Gson;
import java.net.URI;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import static com.example.android.utils.utils.isEmpty;
import static com.example.android.utils.utils.saveToSp;
import static com.example.android.utils.utils.setStatus;

public class UserRegisterFragment extends Fragment {
    URI uri;
    View fragmentView;
    Handler tv_handler;
    Handler bt_handler;
    Handler et_handler;
    EditText et_user_id;
    EditText et_user_password;
    TextView status;
    EditText et_verification;
    EditText et_user_email;
    Button bt_send_verification;
    int num;
    JWebSocketClient client;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_register, container, false);
        initView();
        connectServer();
        return fragmentView;
    }

    /*
    初始化
     */
    private void initView(){
        uri= URI.create("ws://10.128.3.143:8001/wss");
        et_user_id=fragmentView.findViewById(R.id.et_user_id);
        et_user_password=fragmentView.findViewById(R.id.et_user_password);
        et_user_email=fragmentView.findViewById(R.id.et_user_email);
        et_verification=fragmentView.findViewById(R.id.et_verification);
        status=fragmentView.findViewById(R.id.status);
        bt_send_verification=fragmentView.findViewById(R.id.bt_send_verification);
        num=60;
        fragmentView.findViewById(R.id.bt_register).setOnClickListener(v->{
            if(checkEmpty()){
                DBisrepeat("id",et_user_id.getText().toString());
            }
        });
        fragmentView.findViewById(R.id.bt_send_verification).setOnClickListener(v->{
            if (client != null && client.isOpen()) {
                if(isEmpty(et_user_email)){
                    setStatus(status,"邮箱不能为空");
                }else {
                    DBisrepeat("email",et_user_email.getText().toString());
                }
            }else{
                setStatus(status,"服务器连接失败");
            }
        });
        //更新状态信息的Handler
        tv_handler=new Handler(){
            @Override
            public void handleMessage(Message msg){
                switch (msg.what){
                    case 1:{
                        setStatus(status,"用户名重复");
                        break;
                    }
                    case 2:{
                        setStatus(status,"邮箱重复");
                        break;
                    }
                    case 3:{
                        setStatus(status,"用户注册中...");
                        //进一步更新ui
                        send_register_request();
                        break;
                    }
                    case 4:{
                        setStatus(status,"验证码发送中...");
                        //进一步更新ui
                        send_validation_request();
                        break;
                    }
                    case 5:{
                        setStatus(status,"数据库查询失败");
                        break;
                    }
                    case 6:{
                        setStatus(status,"数据库连接失败");
                        break;
                    }
                }
            }
        };
        //更新发送验证码按钮的Handler
        bt_handler = new Handler(){
            public void handleMessage(android.os.Message msg) {
                if(msg.what==2){
                    bt_send_verification.setText("重新发送"+num+"s");
                }
                else if (msg.what==1){
                    bt_send_verification.setText("发送验证码");
                    bt_send_verification.setEnabled(true);
                }
                else if(msg.what==3){
                    //使按钮无效
                    bt_send_verification.setEnabled(false);
                }
            };
        };
        et_handler = new Handler(){
            public void handleMessage(android.os.Message msg) {
                if(msg.what==1){
                    //禁止输入
                    et_user_id.setEnabled(false);
                    et_user_password.setEnabled(false);
                }
            };
        };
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
                Message msg = Message.obtain();
                if (map.get("response").equals("注册成功")) {
                    new Thread(){
                        @Override
                        public void run() {
                            try {
                                //注册成功时禁止输入
                                msg.what=1;
                                et_handler.sendMessage(msg);
                                //延时两秒之后进行页面跳转
                                Thread.sleep(2000);
                                //保存有效的用户名密码到本地
                                saveToSp(getActivity(),et_user_id.getText().toString(),et_user_password.getText().toString());
                                MainActivity activity =(MainActivity)getActivity();
                                activity.setTabSelection(3);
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
     * 发送用户注册请求
     */
    public void send_register_request(){
        System.out.println("新用户注册");
        Map<String, Object> map = new HashMap<>();
        map.put("type", "register");
        map.put("email", et_user_email.getText().toString());
        map.put("id", et_user_id.getText().toString());
        map.put("verification", et_verification.getText().toString());
        map.put("password", et_user_password.getText().toString());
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
        bt_handler.sendEmptyMessage(3);
        map.put("type","verification");
        map.put("email",et_user_email.getText().toString());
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
                    num=num-1;
                    //按钮文本倒计时
                    bt_handler.sendEmptyMessage(2);
                }
                //使按钮有效
                bt_handler.sendEmptyMessage(1);
                num=60;
            }
        }.start();
    }


    /**
     * 空检查
     */
    public boolean checkEmpty(){
        if (client != null && client.isOpen()) {//服务器连接成功
            if (isEmpty(et_user_id)) {
                setStatus(status,"用户名不能为空");
                return false;
            }else if (isEmpty(et_user_email)) {
                setStatus(status,"邮箱不能为空");
                return false;
            }else if(isEmpty(et_verification)){
                setStatus(status,"验证码不能为空");
                return false;
            }else if(isEmpty(et_user_password)){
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
    public void DBisrepeat(final String list_name, final String value) {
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
                try {
                    connection = (Connection) DriverManager.getConnection("jdbc:mysql://cdb-g76irqy0.cd.tencentcdb.com:10186/mysql", "root", "red-fox-yj2020");
                } catch (SQLException e) {
                    System.out.println("数据库连接失败");
                    System.out.println(e.toString());
                    e.printStackTrace();
                }
                Message msg = Message.obtain();
                msg.obj = list_name;
                if(connection!=null){
                    System.out.println("数据库连接成功");
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    String username_sql = "SELECT * FROM USER WHERE " + list_name + "=" + "'"+value+"'"; //要执行的sql语句
                    try {
                        ResultSet result = stmt.executeQuery(username_sql); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
                        if(result.next()){
                            //用户名已存在
                            if(list_name.equals("id")) {
                                msg.what = 1;
                            }//邮箱已经存在
                            else if(list_name.equals("email")){
                                msg.what = 2;
                            }
                        }
                        else {
                            //用户名或者邮箱未重复
                            if(list_name.equals("id")) {
                                //用户注册操作
                                msg.what = 3;
                            }
                            else if(list_name.equals("email")){
                                //发送验证码操作
                                msg.what = 4;
                            }
                        }
                        tv_handler.sendMessage(msg);
                        result.close();
                    } catch (SQLException e) {
                        System.out.println("数据库查询失败：" + e.toString());
                        msg.what = 5;
                        tv_handler.sendMessage(msg);
                        e.printStackTrace();
                    }
                    try {//释放链接
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }else{
                    msg.what = 6;//数据库连接失败
                    tv_handler.sendMessage(msg);
                }
            }
        }.start();
    }
}
