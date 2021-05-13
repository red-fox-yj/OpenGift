package com.example.OpenGift.activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import com.example.OpenGift.R;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :欢迎活动
 * filename : WelcomeActivity.java
 */
public class WelcomeActivity  extends AppCompatActivity {
    private TranslateAnimation mHiddenAction;
    private TranslateAnimation mShowAction;
    private TextView welcome;
    private ImageButton enter;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        initView();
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
     *  界面初始化
     */
    public void initView(){
        CircularProgressBar circularProgressBar = findViewById(R.id.circle);
        enter = findViewById(R.id.enter);
        welcome=findViewById(R.id.welcome);
        enter.setOnClickListener(v -> {
            Intent newIntent = new Intent(WelcomeActivity.this, MainActivity.class);
            startActivity(newIntent);
            finish();//将最上面的Activity移出栈，避免可以返回此页面
        });
        circularProgressBar.setProgressWithAnimation(100f, (long) 2000);
        initAnimation();
        initThread();
    }

    /**
     * 初始化动画
     */
    public void initAnimation(){
        //隐藏动画
        mHiddenAction = new TranslateAnimation(Animation.RELATIVE_TO_SELF,
                0.0f, Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF,
                1.0f);
        //显示动画
        mShowAction = new TranslateAnimation(Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF,
                -2.0f, Animation.RELATIVE_TO_SELF, 0.0f);
        mShowAction.setDuration(700);
        mHiddenAction.setDuration(700);
    }

    /**
     * 初始化计时线程
     */
    public void initThread(){
        new Thread(){
            @Override
            public void run() {
                int i=0;
                while(i<2){
                    i++;
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                runOnUiThread(() -> {
                    enter.startAnimation(mShowAction);
                    enter.setVisibility(View.VISIBLE);
                    welcome.startAnimation(mShowAction);
                    welcome.setVisibility(View.VISIBLE);
                });
            }
        }.start();
    }
}
