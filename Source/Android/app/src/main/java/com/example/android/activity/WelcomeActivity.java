package com.example.android.activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import com.example.android.R;

public class WelcomeActivity  extends AppCompatActivity {
    private TranslateAnimation mHiddenAction;
    private TranslateAnimation mShowAction;
    private ProgressBar bar;
    private TextView textView;
    private ImageButton enter;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        initView();
        initAnimation();
        initThread();
    }

    /**
     *  界面初始化
     */
    public void initView(){
        bar = findViewById(R.id.progressBar);
        textView= findViewById(R.id.textView);
        enter = findViewById(R.id.enter);
        enter.setOnClickListener(v -> {
            Intent newIntent = new Intent(WelcomeActivity.this, TopicActivity.class);
            startActivity(newIntent);
        });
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
     * 初始化滚动条加载线程
     */
    public void initThread(){
        new Thread(){
            @Override
            public void run() {
                int i=0;
                while(i<100){
                    i++;
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    final int j=i;
                    bar.setProgress(i);
                    runOnUiThread(() -> textView.setText(j+"%"));
                }
                runOnUiThread(() -> {
                    enter.startAnimation(mShowAction);
                    enter.setVisibility(View.VISIBLE);
                    bar.startAnimation(mHiddenAction);
                    bar.setVisibility(View.INVISIBLE);
                    textView.startAnimation(mHiddenAction);
                    textView.setVisibility(View.INVISIBLE);
                });
            }
        }.start();
    }
}
