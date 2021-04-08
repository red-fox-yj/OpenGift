package com.example.android.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.android.R;
import com.example.android.activity.MainActivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserEnterFragment extends Fragment {
    View fragmentView;
    Handler mHandler;
    EditText et_user_id;
    EditText et_user_password;
    TextView status;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_enter, container, false);
        initView();
        return fragmentView;
    }

    /*
    控件绑定
     */
    private void initView(){
        status=fragmentView.findViewById(R.id.status);
        et_user_id=fragmentView.findViewById(R.id.et_user_id);
        et_user_password=fragmentView.findViewById(R.id.et_user_password);
        fragmentView.findViewById(R.id.login).setOnClickListener(v->{
            login();
        });
        fragmentView.findViewById(R.id.bt_register).setOnClickListener(v->{
            //跳转到注册片段
            MainActivity activity = (MainActivity) getActivity();
            activity.setTabSelection(4);
        });
        mHandler=new Handler(){
            @Override
            public void handleMessage(Message msg) {
                switch (msg.what){
                    case 1:{
                        //保存有效的用户名密码到本地
                        SharedPreferences sp = getActivity().getSharedPreferences("open_gift", Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sp.edit();
                        editor.putString("user_id", String.valueOf(et_user_id.getText()));
                        editor.putString("user_password", String.valueOf(et_user_password.getText()));
                        editor.apply();
                        //密码正确，跳转到用户界面
                        MainActivity activity = (MainActivity) getActivity();
                        activity.setTabSelection(3);
                        break;
                    }
                    case 2:{
                        //用户名不存在
                        status.setText("用户名不存在");
                        status.startAnimation(shakeAnimation(3));
                        break;
                    }
                    case 3:{
                        //数据库查询失败
                        status.setText("数据库查询失败");
                        status.startAnimation(shakeAnimation(3));
                        break;
                    }
                    case 4:{
                        //数据库连接失败
                        status.setText("数据库连接失败");
                        status.startAnimation(shakeAnimation(3));
                        break;
                    }
                    case 5:{
                        //密码错误
                        status.setText("密码错误");
                        status.startAnimation(shakeAnimation(3));
                        break;
                    }
                }
            }
        };
    }

    /*
    用户登录
     */
    private void login(){
        //非空检查
        if(!checkEmpty()){
            return;
        }
        //合法性检查
        if(!checkLegal()){
            return;
        }
        //链接数据库进行登录
        loginDB(String.valueOf(et_user_id.getText()),String.valueOf(et_user_password.getText()));
    }

    /*
    非空检查
     */
    private boolean checkEmpty(){
        if(String.valueOf(et_user_id.getText()).equals("")){
            status.setText("用户名不能为空");
            status.startAnimation(shakeAnimation(3));
            return false;
        }
        if(String.valueOf(et_user_password.getText()).equals("")){
            status.setText("密码不能为空");
            status.startAnimation(shakeAnimation(3));
            return false;
        }
        return true;
    }

    /*
    合法性检查
     */
    private boolean checkLegal(){
        return true;
    }

    /*
    抖动动画
     */
    public Animation shakeAnimation(int CycleTimes) {
        Animation translateAnimation = new TranslateAnimation(0, 10, 0, 10);
        translateAnimation.setInterpolator(new CycleInterpolator(CycleTimes));
        translateAnimation.setDuration(800);
        return translateAnimation;
    }

    /*
    连接数据库进行登录
     */
    private void loginDB(String user_id,String user_password){
        new Thread(){
            @Override
            public void run(){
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
                if(connection!=null){
                    //数据库连接成功
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    String sql_line = "SELECT password FROM USER WHERE id=" + "'"+user_id+"'"; //要执行的sql语句
                    try {
                        ResultSet result = stmt.executeQuery(sql_line); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
                        if(result.next()){
                            //用户名存在，检查密码是否正确
                            System.out.println(result.getString("password")+"---"+user_password);
                            if(result.getString("password").equals(user_password)){
                                //密码正确，进行跳转
                                msg.what = 1;
                                mHandler.sendMessage(msg);
                            }else {
                                //密码错误，更新ui
                                msg.what = 5;
                                mHandler.sendMessage(msg);
                            }
                        }
                        else {
                            //用户名不存在，更新ui
                            msg.what = 2;
                            mHandler.sendMessage(msg);
                        }
                        result.close();
                    } catch (SQLException e) {
                        //数据库查询失败，更新ui
                        msg.what = 3;
                        mHandler.sendMessage(msg);
                        e.printStackTrace();
                    }
                    try {
                        //释放链接
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }else {
                    //数据库连接失败，更新ui
                    msg.what = 4;
                    mHandler.sendMessage(msg);
                }
            }
        }.start();
    }
}
