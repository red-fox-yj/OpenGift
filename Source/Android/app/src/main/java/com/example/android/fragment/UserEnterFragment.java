package com.example.android.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import java.util.Objects;

import static com.example.android.utils.utils.setStatus;

public class UserEnterFragment extends Fragment {
    View fragmentView;
    EditText et_id;
    EditText et_password;
    TextView status;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_enter, container, false);
        initView();
        return fragmentView;
    }

    /**
    控件绑定
     */
    private void initView(){
        status=fragmentView.findViewById(R.id.status);
        et_id=fragmentView.findViewById(R.id.et_id);
        et_password=fragmentView.findViewById(R.id.et_password);
        fragmentView.findViewById(R.id.login).setOnClickListener(v->{
            login();
        });
        fragmentView.findViewById(R.id.bt_register).setOnClickListener(v->{
            //跳转到注册片段
            MainActivity activity = (MainActivity) getActivity();
            assert activity != null;
            activity.setTabSelection(4);
        });
        fragmentView.findViewById(R.id.bt_forget_password).setOnClickListener(v->{
            //跳转到修改密码片段
            //跳转到注册片段
            MainActivity activity = (MainActivity) getActivity();
            assert activity != null;
            activity.setTabSelection(5);
        });
    }

    /**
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
        loginDB(String.valueOf(et_id.getText()),String.valueOf(et_password.getText()));
    }

    /**
    非空检查
     */
    private boolean checkEmpty(){
        if(String.valueOf(et_id.getText()).equals("")){
            setStatus(status,"用户名不能为空");
            return false;
        }
        if(String.valueOf(et_password.getText()).equals("")){
            setStatus(status,"密码不能为空");
            return false;
        }
        return true;
    }

    /**
    合法性检查
     */
    private boolean checkLegal(){
        return true;
    }

    /**
    连接数据库进行登录
     */
    private void loginDB(String id,String password){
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
                if(connection!=null){
                    //数据库连接成功
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    String sql_line = "SELECT id,password,email FROM USER WHERE id=" + "'"+id+"'"; //要执行的sql语句
                    try {
                        ResultSet result = stmt.executeQuery(sql_line); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
                        if(result.next()){
                            //用户名存在，检查密码是否正确
                            if(result.getString("password").equals(password)){
                                //密码正确，进行跳转
                                //保存有效的用户名、密码、邮箱地址到本地
                                saveToSp(result.getString("id"),result.getString("password"),result.getString("email"));
                                //跳转到用户界面
                                MainActivity activity = (MainActivity) getActivity();
                                assert activity != null;
                                activity.setTabSelection(3);
                            }else {
                                //密码错误，更新ui
                                setStatus(status,"密码错误");
                            }
                        }
                        else {
                            //用户名不存在，更新ui
                            setStatus(status,"用户名不存在");
                        }
                        result.close();
                    } catch (SQLException e) {
                        //数据库查询失败，更新ui
                        setStatus(status,"数据库查询失败");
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
                    setStatus(status,"数据库连接失败");
                }
            }
        }.start();
    }

    /**
     将有效的用户名、密码、邮箱保存到本地
     */
    public void saveToSp( String id, String password, String email){
        SharedPreferences sp = getActivity().getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("id", id);
        editor.putString("password", password);
        editor.putString("email", email);
        editor.apply();
    }
}
