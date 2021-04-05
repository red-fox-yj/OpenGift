package com.example.android.activity;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.android.R;
import com.example.android.widget.topic.*;

import java.util.Arrays;

/*
答题活动
 */
public class TopicActivity  extends AppCompatActivity {
    private TranslateAnimation mHiddenAction;
    private TranslateAnimation mShowAction;
    sexTopicView sexTopic;
    ageTopicView ageTopic;
    colorTopicView colorTopic;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);
        initAnimation();
        init();
    }

    /**
     * 初始化动画
     */
    public void initAnimation(){
        //隐藏动画
        mHiddenAction = new TranslateAnimation(Animation.RELATIVE_TO_SELF,
                0.0f, Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF,
                -2.0f);
        //显示动画
        mShowAction = new TranslateAnimation(Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f, Animation.RELATIVE_TO_SELF,
                -2.0f, Animation.RELATIVE_TO_SELF, 0.0f);
        mShowAction.setDuration(700);
        mHiddenAction.setDuration(700);
    }

    public void init(){
        sexTopic=findViewById(R.id.sexTopic);
        ageTopic=findViewById(R.id.ageTopic);
        colorTopic=findViewById(R.id.colorTopic);
        findViewById(R.id.next).setOnClickListener(v->{
            sexTopic.startAnimation(mHiddenAction);
            sexTopic.setVisibility(View.GONE);
            colorTopic.startAnimation(mShowAction);
            colorTopic.setVisibility(View.VISIBLE);
            Toast.makeText(this, Arrays.toString(sexTopic.index)+Arrays.toString(ageTopic.index), Toast.LENGTH_SHORT).show();
        });
    }
}
