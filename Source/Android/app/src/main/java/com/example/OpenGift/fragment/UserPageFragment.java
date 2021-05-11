package com.example.OpenGift.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.OpenGift.MyApplication;
import com.example.OpenGift.R;
import com.example.OpenGift.activity.MainActivity;
import com.example.OpenGift.activity.UserModifyActivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Objects;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :用户个人信息片段
 * filename : UserPageFragment.java
 */
public class UserPageFragment extends Fragment {
    MyApplication app;
    View fragmentView;
    TextView tv_id;
    TextView tv_email;
    TextView tv_records;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_page, container, false);
        initView();
        loadInformation();
        return fragmentView;
    }

    /**
    初始化控件
     */
    private void initView(){
        app=(MyApplication)getActivity().getApplication();
        tv_id=fragmentView.findViewById(R.id.tv_id);
        tv_email=fragmentView.findViewById(R.id.tv_email);
        tv_records=fragmentView.findViewById(R.id.tv_records);
        fragmentView.findViewById(R.id.bt_modify).setOnClickListener(v->{
            //跳转到用户名密码修改页面
            Intent newIntent =new Intent(getActivity(), UserModifyActivity.class);
            startActivity(newIntent);
        });
        fragmentView.findViewById(R.id.bt_logout).setOnClickListener(v->{
            MainActivity activity =(MainActivity)getActivity();
            SharedPreferences sp = activity.getSharedPreferences("OpenGift", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();
            editor.remove("id");
            editor.remove("password");
            editor.remove("email");
            editor.apply();
            activity.setTabSelection(3);
            loadInformation();
        });
        fragmentView.findViewById(R.id.bt_refresh).setOnClickListener(v->{
            tv_records.setText("查询中...");
            loadGiftRecord();
        });
    }

    /**
     * 加载用户名密码以及礼物挑选记录信息
     */
    private void loadInformation(){
        SharedPreferences sp = Objects.requireNonNull(getActivity()).getSharedPreferences("OpenGift", Context.MODE_PRIVATE);
        String sp_id = sp.getString("id", null);
        tv_id.setText(sp_id);
        String sp_email = sp.getString("email", null);
        tv_email.setText(sp_email);
        loadGiftRecord();
    }

    /**
     * 加载礼物挑选记录信息
     */
    private void loadGiftRecord(){
        new Thread() {
            @Override
            public void run() {
                //连接数据库
                try {
                    Class.forName("com.mysql.jdbc.Driver");//动态加载类
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
                Connection connection = null;
                //连接数据库
                try {
                    connection = (Connection) DriverManager.getConnection("jdbc:mysql://cdb-g76irqy0.cd.tencentcdb.com:10186/mysql", "root", "red-fox-yj2020");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    SharedPreferences sp = Objects.requireNonNull(getActivity().getSharedPreferences("OpenGift", Context.MODE_PRIVATE));
                    String sp_email = sp.getString("email", null);
                    String sql = "SELECT time , record FROM GIFT_RECORDS WHERE  email =" + "'" + sp_email+ "'"; //要执行的sql语句
                    System.out.println(sql);
                    try {
                        ResultSet result = stmt.executeQuery(sql); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
                        if (result.next()) {
                            StringBuilder recordsStr= new StringBuilder(new String(""));
                            do {
                                recordsStr.append("\n").append(result.getObject(1).toString()).append(" ").append(app.indexToGift.get((int)result.getObject(2)));
                            } while (result.next());
                            getActivity().runOnUiThread(()->{
                                tv_records.setText(recordsStr);
                            });
                        } else {
                            getActivity().runOnUiThread(()->{
                                tv_records.setText("暂无礼物挑选记录");
                            });
                        }
                        result.close();
                    } catch (SQLException e) {
                        //数据库查询失败
                        getActivity().runOnUiThread(() -> {
                            tv_records.setText("数据库查询失败," + e.toString());
                            e.printStackTrace();
                        });
                    }
                    try {//释放链接
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                } else {
                    getActivity().runOnUiThread(() -> {
                        tv_records.setText("数据库连接失败");
                    });
                }
            }
        }.start();
    }
}
