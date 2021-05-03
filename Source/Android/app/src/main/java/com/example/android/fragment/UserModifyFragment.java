package com.example.android.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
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
import java.util.Objects;

import static com.example.android.utils.utils.isEmpty;
import static com.example.android.utils.utils.setStatus;
import static com.example.android.utils.utils.logout;
import static com.example.android.utils.utils.url;

public class UserModifyFragment extends Fragment {
    URI uri;
    View fragmentView;
    EditText et_password;
    EditText et_id;
    TextView status;
    EditText et_verification;
    Button bt_send_verification;
    int num;//用来倒计时的全局变量
    JWebSocketClient client;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_modify, container, false);
        initView();
        connectServer();
        return fragmentView;
    }
    /**
     初始化
     */
    private void initView(){
        uri= URI.create(url);
        et_password=fragmentView.findViewById(R.id.et_password);
        et_id=fragmentView.findViewById(R.id.et_id);
        et_verification=fragmentView.findViewById(R.id.et_verification);
        status=fragmentView.findViewById(R.id.tv_status);
        bt_send_verification=fragmentView.findViewById(R.id.bt_send_verification);

        num=60;

        fragmentView.findViewById(R.id.bt_modify).setOnClickListener(v->{
            if(checkEmpty()){
                setStatus(status,"用户名密码修改中...");
                send_modify_request();
            }
        });
        fragmentView.findViewById(R.id.bt_send_verification).setOnClickListener(v->{
            if (client != null && client.isOpen()) {
                setStatus(status,"发送验证码中...");
                send_validation_request();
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
                if (map.get("response").equals("用户名密码修改成功")) {
                    new Thread(){
                        @Override
                        public void run() {
                            try {
                                //延时两秒之后进行页面跳转
                                Thread.sleep(2000);
                                MainActivity activity =(MainActivity)getActivity();
                                assert activity != null;
                                logout(activity);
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
     * 发送用修改用户名密码请求
     */
    public void send_modify_request(){
        Map<String, Object> map = new HashMap<>();
        map.put("type", "modify");
        map.put("id", et_id.getText().toString());
        map.put("verification", et_verification.getText().toString());
        map.put("password", et_password.getText().toString());
        SharedPreferences sp = Objects.requireNonNull(getActivity()).getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        map.put("email", sp.getString("email", null));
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
        Objects.requireNonNull(getActivity()).runOnUiThread(()->{
            bt_send_verification.setEnabled(false);
        });
        map.put("type","verification");
        SharedPreferences sp = Objects.requireNonNull(getActivity()).getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        map.put("email", sp.getString("email", null));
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
                    if(getActivity()!=null){
                        getActivity().runOnUiThread(()->{
                            bt_send_verification.setText("重新发送"+num+"s");
                        });
                    }else {
                        break;
                    }
                }
                if(getActivity()!=null){
                    getActivity().runOnUiThread(()->{
                        bt_send_verification.setText("发送验证码");
                        bt_send_verification.setEnabled(true);
                    });
                }
                num=60;
            }
        }.start();
    }


    /**
     * 空检查
     */
    public boolean checkEmpty(){
        if (client != null && client.isOpen()) {//服务器连接成功
            if (isEmpty(et_id)) {
                setStatus(status,"用户名不能为空");
                return false;
            }else if(isEmpty(et_password)){
                setStatus(status,"密码不能为空");
                return false;
            }else if(isEmpty(et_verification)){
                setStatus(status,"验证码不能为空");
                return false;
            }else{
                return true;
            }
        }else {
            setStatus(status,"服务器连接失败");
            return false;
        }
    }

//    /**
//     * 连接数据库判断邮箱是否存在
//     */
//    public void DB_is_exist(String type) {
//        //开启子线程连接数据库
//        new Thread(){
//            @Override
//            public void run() {
//                //连接数据库
//                try {
//                    Class.forName("com.mysql.jdbc.Driver");//动态加载类
//                } catch (ClassNotFoundException e) {
//                    e.printStackTrace();
//                }
//                Connection connection=null;
//                //连接数据库
//                try {
//                    connection = (Connection) DriverManager.getConnection("jdbc:mysql://cdb-g76irqy0.cd.tencentcdb.com:10186/mysql", "root", "red-fox-yj2020");
//                } catch (SQLException e) {
//                    e.printStackTrace();
//                }
//                if(connection!=null){
//                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
//                    try {
//                        stmt = connection.createStatement();
//                    } catch (SQLException e) {
//                        e.printStackTrace();
//                    }
//                    String username_sql = "SELECT * FROM USER WHERE email =" + "'"+et_email.getText().toString()+"'"; //要执行的sql语句
//                    try {
//                        ResultSet result = stmt.executeQuery(username_sql); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
//                        if(result.next()){
//                            //邮箱存在
//                            if(type.equals("modify")) {
//                                //修改密码
//                                Objects.requireNonNull(getActivity()).runOnUiThread(() -> {
//                                    setStatus(status,"用户名密码修改中...");
//                                    send_modify_request();
//                                });
//                            }
//                            else if(type.equals("validation")){
//                                //发送验证码
//                                Objects.requireNonNull(getActivity()).runOnUiThread(() -> {
//                                    setStatus(status,"发送验证码中...");
//                                    send_validation_request();
//                                });
//                            }
//                        }
//                        else {
//                            //邮箱不存在
//                            Objects.requireNonNull(getActivity()).runOnUiThread(() -> {
//                                setStatus(status,"此邮箱还未注册");
//                                send_validation_request();
//                            });
//                        }
//                        result.close();
//                    } catch (SQLException e) {
//                        //数据库查询失败
//                        Objects.requireNonNull(getActivity()).runOnUiThread(() -> {
//                            setStatus(status,"数据库查询失败");
//                        });
//                        e.printStackTrace();
//                    }
//                    try {//释放链接
//                        connection.close();
//                    } catch (SQLException e) {
//                        e.printStackTrace();
//                    }
//                }else{
//                    //数据库连接失败
//                    Objects.requireNonNull(getActivity()).runOnUiThread(() -> {
//                        setStatus(status,"数据库连接失败");
//                    });
//                }
//            }
//        }.start();
//    }
}
