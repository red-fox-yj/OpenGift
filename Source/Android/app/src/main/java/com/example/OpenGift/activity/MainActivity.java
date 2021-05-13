package com.example.OpenGift.activity;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;

import com.example.OpenGift.fragment.*;

import android.Manifest;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.OpenGift.R;
import com.tbruyelle.rxpermissions2.RxPermissions;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :Fragment管理活动
 * filename : MainActivity.java
 */
public class MainActivity extends FragmentActivity implements View.OnClickListener {

    /**
     * 用于展示礼物的Fragment
     */
    private GiftFragment giftFragment;

    /**
     * 用于展示历史的Fragment
     */
    private DownloadModelFragment downloadModelFragment;

    /**
     * 用于展示说明的Fragment
     */
    private InstructionFragment instructionFragment;

    /**
     * 用于展示用户登录的Fragment
     */
    private UserEnterFragment userEnterFragment;

    /**
     * 用于展示用户页面的Fragment
     */
    private UserPageFragment userPageFragment;

    /**
     * 礼物界面布局
     */
    private RelativeLayout giftLayout;

    /**
     * 历史界面布局
     */
    private RelativeLayout historyLayout;

    /**
     * 说明界面布局
     */
    private RelativeLayout instructionLayout;

    /**
     * 用户界面布局
     */
    private RelativeLayout userLayout;

    /**
     * 在Tab布局上显示礼物标题的控件
     */
    private TextView giftText;

    /**
     * 在Tab布局上显示历史标题的控件
     */
    private TextView historyText;

    /**
     * 在Tab布局上显示说明标题的控件
     */
    private TextView instructionText;

    /**
     * 在Tab布局上显示用户标题的控件
     */
    private TextView userText;

    /**
     * 第一次按下返回键的时间
     */
    private long firstPressedTime;

    /**
     * 用于对Fragment进行管理
     */
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        System.out.println("onCreate");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // 初始化布局元素
        initViews();
        fragmentManager = getSupportFragmentManager();
        askPermission();
        // 第一次启动时选中第0个tab
        if(getIntent().getIntExtra("清除MainActivity",0)==1){
            setTabSelection(3);
        }
        else {
            setTabSelection(0);
        }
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
     * 权限申请
     */
    private void askPermission(){
        RxPermissions rxPermissions = new RxPermissions(MainActivity.this);
        rxPermissions
                .request(Manifest.permission.WRITE_EXTERNAL_STORAGE,
                        Manifest.permission.READ_EXTERNAL_STORAGE)
                .subscribe(granted -> {
                    if (granted) {
                        //所有权限请求都同意
                    } else {
                        Toast.makeText(getApplicationContext(), "权限不全，OpenGift将无法正常工作", Toast.LENGTH_SHORT).show();
                        //至少有一个权限被拒绝
                    }
                });
    }


    /**
     * 在这里获取到每个需要用到的控件的实例，并给它们设置好必要的点击事件。
     */
    private void initViews() {
        giftLayout = findViewById(R.id.gift_layout);
        historyLayout = findViewById(R.id.history_layout);
        instructionLayout = findViewById(R.id.instruction_layout);
        userLayout = findViewById(R.id.user_layout);
        
        giftText = (TextView) findViewById(R.id.gift_text);
        historyText = (TextView) findViewById(R.id.history_text);
        instructionText = (TextView) findViewById(R.id.instruction_text);
        userText = (TextView) findViewById(R.id.user_text);
        
        giftLayout.setOnClickListener(this);
        historyLayout.setOnClickListener(this);
        instructionLayout.setOnClickListener(this);
        userLayout.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.gift_layout:
                // 当点击了礼物tab时，选中第1个tab
                setTabSelection(0);
                break;
            case R.id.history_layout:
                // 当点击了历史tab时，选中第2个tab
                setTabSelection(1);
                break;
            case R.id.instruction_layout:
                // 当点击了说明tab时，选中第3个tab
                setTabSelection(2);
                break;
            case R.id.user_layout:
                // 当点击了用户tab时，选中第4个tab
                setTabSelection(3);
                break;
            default:
                break;
        }
    }

    /**
     * 根据传入的index参数来用户选中的tab页。
     *
     * @param index
     *            每个tab页对应的下标。0表示礼物，1表示历史，2表示说明，3表示用户。
     */
    public void setTabSelection(int index) {
        // 每次选中之前先清除掉上次的选中状态
        clearSelection();
        // 开启一个Fragment事务
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        // 先隐藏掉所有的Fragment，以防止有多个Fragment显示在界面上的情况
        hideFragments(transaction);
        switch (index) {
            case 0:
                // 当点击了礼物tab时，改变控件的文字颜色
                giftLayout.setBackgroundColor(Color.parseColor("#afeeee"));
                giftText.setTextColor(Color.WHITE);
                if (giftFragment == null) {
                    // 如果GiftFragment为空，则创建一个并添加到界面上
                    giftFragment = new GiftFragment();
                    transaction.add(R.id.fragment, giftFragment);

                } else {
                    // 如果GiftFragment不为空，则直接将它显示出来
                    transaction.show(giftFragment);
                }
                break;
            case 1:
                // 当点击了模型tab时，改变控件的文字颜色
                historyLayout.setBackgroundColor(Color.parseColor("#afeeee"));
                historyText.setTextColor(Color.WHITE);
                if (downloadModelFragment == null) {
                    // 如果HistoryFragment为空，则创建一个并添加到界面上
                    downloadModelFragment = new DownloadModelFragment();
                    transaction.add(R.id.fragment, downloadModelFragment);
                } else {
                    // 如果HistoryFragment不为空，则直接将它显示出来
                    transaction.show(downloadModelFragment);
                }
                break;
            case 2:
                // 当点击了说明tab时，改变控件的文字颜色
                instructionLayout.setBackgroundColor(Color.parseColor("#afeeee"));
                instructionText.setTextColor(Color.WHITE);
                if (instructionFragment == null) {
                    // 如果InstructionFragment为空，则创建一个并添加到界面上
                    instructionFragment = new InstructionFragment();
                    transaction.add(R.id.fragment, instructionFragment);
                } else {
                    // 如果InstructionFragment不为空，则直接将它显示出来
                    transaction.show(instructionFragment);
                }
                break;
            case 3:
                // 当点击了用户tab时，改变控件的文字颜色
                userLayout.setBackgroundColor(Color.parseColor("#afeeee"));
                userText.setTextColor(Color.WHITE);
                if(!isLogin()){
                    //用户未登录
                    if (userEnterFragment == null) {
                        // 如果UserFragment为空，则创建一个并添加到界面上
                        userEnterFragment = new UserEnterFragment();
                        transaction.add(R.id.fragment, userEnterFragment);
                    } else {
                        // 如果UserFragment不为空，则直接将它显示出来
                        transaction.show(userEnterFragment);
                    }
                }else{
                    //用户已登录
                    if (userPageFragment == null) {
                        // 如果UserFragment为空，则创建一个并添加到界面上
                        userPageFragment = new UserPageFragment();
                        transaction.add(R.id.fragment, userPageFragment);
                    } else {
                        // 如果UserFragment不为空，则直接将它显示出来
                        transaction.show(userPageFragment);
                    }
                }
                break;
            case 4:
                //每次登录时都重新创建用户信息片段
                userLayout.setBackgroundColor(Color.parseColor("#afeeee"));
                userText.setTextColor(Color.WHITE);
                if (userPageFragment != null) {
                    FragmentTransaction removeTransaction = fragmentManager.beginTransaction();
                    removeTransaction.remove(userPageFragment);
                    removeTransaction.commit();
                }
                userPageFragment = new UserPageFragment();
                transaction.add(R.id.fragment, userPageFragment);
                break;
        }
        transaction.commit();
    }

    /**
    判断用户是否登录
     */
    private boolean isLogin(){
        SharedPreferences sp = getSharedPreferences("OpenGift", Context.MODE_PRIVATE);
        String sp_name = sp.getString("id", null);
        String sp_password = sp.getString("password", null);
        String sp_email = sp.getString("email", null);
        return sp_name != null && sp_password != null&&sp_email!=null;
    }

    /**
     * 清除掉所有的选中状态。
     */
    private void clearSelection() {
        giftText.setTextColor(Color.parseColor("#0A0A0A"));
        giftLayout.setBackgroundColor(Color.parseColor("#f08080"));
        historyText.setTextColor(Color.parseColor("#0A0A0A"));
        historyLayout.setBackgroundColor(Color.parseColor("#f08080"));
        instructionText.setTextColor(Color.parseColor("#0A0A0A"));
        instructionLayout.setBackgroundColor(Color.parseColor("#f08080"));
        userText.setTextColor(Color.parseColor("#0A0A0A"));
        userLayout.setBackgroundColor(Color.parseColor("#f08080"));
    }

    /**
     * 将所有的Fragment都置为隐藏状态。
     *
     * @param transaction
     *            用于对Fragment执行操作的事务
     */
    private void hideFragments(FragmentTransaction transaction) {
        if (giftFragment != null) {
            transaction.hide(giftFragment);
        }
        if (downloadModelFragment != null) {
            transaction.hide(downloadModelFragment);
        }
        if (instructionFragment != null) {
            transaction.hide(instructionFragment);
        }
        if (userEnterFragment != null) {
            transaction.hide(userEnterFragment);
        }
        if (userPageFragment != null) {
            transaction.hide(userPageFragment);
        }
    }

    @Override
    public void onBackPressed() {
        if (System.currentTimeMillis() - firstPressedTime < 2000) {
            super.onBackPressed();
        } else {
            Toast.makeText(MainActivity.this, "再按一次退出", Toast.LENGTH_SHORT).show();
            firstPressedTime = System.currentTimeMillis();
        }
    }
}