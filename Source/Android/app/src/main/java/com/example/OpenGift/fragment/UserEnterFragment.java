package com.example.OpenGift.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.OpenGift.R;
import com.example.OpenGift.activity.MainActivity;
import com.example.OpenGift.activity.UserForgetActivity;
import com.example.OpenGift.activity.UserRegisterActivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static com.example.OpenGift.utils.utils.setStatus;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :用户登录片段
 * filename : UserEnterFragment.java
 */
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
    初始化
     */
    private void initView(){
        status=fragmentView.findViewById(R.id.status);
        et_id=fragmentView.findViewById(R.id.et_id);
        et_password=fragmentView.findViewById(R.id.et_password);
        fragmentView.findViewById(R.id.login).setOnClickListener(v->{
            login();
        });
        fragmentView.findViewById(R.id.bt_register).setOnClickListener(v->{
            //跳转到注册页面
            Intent newIntent =new Intent(getActivity(), UserRegisterActivity.class);
            startActivity(newIntent);
        });
        fragmentView.findViewById(R.id.bt_forget_password).setOnClickListener(v->{
            //跳转到忘记密码页面
            Intent newIntent =new Intent(getActivity(), UserForgetActivity.class);
            startActivity(newIntent);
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
    连接数据库进行登录
     */
    private void loginDB(String id,String password){
        setStatus(status,"公开版本已禁用数据库直连登录，请先实现服务端认证接口");
    }

    /**
     将有效的用户名、密码、邮箱保存到本地
     */
    public void saveToSp( String id, String password, String email){
        SharedPreferences sp = getActivity().getSharedPreferences("OpenGift", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("id", id);
        editor.putString("password", password);
        editor.putString("email", email);
        editor.apply();
    }
}
