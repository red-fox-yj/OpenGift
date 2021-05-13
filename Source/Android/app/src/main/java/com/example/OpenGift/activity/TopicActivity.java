package com.example.OpenGift.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.OpenGift.R;
import com.example.OpenGift.widget.topic.*;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :答题活动
 * filename :TopicActivity.java
 */
public class  TopicActivity  extends AppCompatActivity {
    private TranslateAnimation mHiddenAction;
    private TranslateAnimation mShowAction;
    sexTopicView sexTopic;
    ageTopicView ageTopic;
    colorTopicView colorTopic;
    hobbyTopicView hobbyTopic;
    int index=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        System.out.println("onCreate");
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);
        initAnimation();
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
    double数组合并
     */
    private double[] concat(double[] a, double[] b) {
        double[] c= new double[a.length+b.length];
        System.arraycopy(a, 0, c, 0, a.length);
        System.arraycopy(b, 0, c, a.length, b.length);
        return c;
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

    /**
     * 初始化控件
     */
    public void initView(){
        sexTopic=findViewById(R.id.sexTopic);
        ageTopic=findViewById(R.id.ageTopic);
        colorTopic=findViewById(R.id.colorTopic);
        hobbyTopic=findViewById(R.id.hobbyTopic);
        findViewById(R.id.next).setOnClickListener(v->{
            switch (index){
                case 0:{
                    if(sexTopic.numNow<1){
                        Toast.makeText(this, "至少选择一项", Toast.LENGTH_SHORT).show();
                    }else {
                        sexTopic.startAnimation(mHiddenAction);
                        sexTopic.setVisibility(View.GONE);
                        ageTopic.startAnimation(mShowAction);
                        ageTopic.setVisibility(View.VISIBLE);
                        index++;
                    }
                    break;
                }
                case 1:{
                    if(ageTopic.numNow<1){
                        Toast.makeText(this, "至少选择一项", Toast.LENGTH_SHORT).show();
                    }else {
                        ageTopic.startAnimation(mHiddenAction);
                        ageTopic.setVisibility(View.GONE);
                        colorTopic.startAnimation(mShowAction);
                        colorTopic.setVisibility(View.VISIBLE);
                        index++;
                    }
                    break;
                }
                case 2:{
                    if(colorTopic.numNow<1){
                        Toast.makeText(this, "至少选择一项", Toast.LENGTH_SHORT).show();
                    }else {
                        colorTopic.startAnimation(mHiddenAction);
                        colorTopic.setVisibility(View.GONE);
                        hobbyTopic.startAnimation(mShowAction);
                        hobbyTopic.setVisibility(View.VISIBLE);
                        index++;
                    }
                    break;
                }
                case 3:{
                    if(hobbyTopic.numNow<1){
                        Toast.makeText(this, "至少选择一项", Toast.LENGTH_SHORT).show();
                    }else {
                        Intent newIntent = new Intent(TopicActivity.this, GiftListActivity.class);
                        //传递模型输入单元
                        newIntent.putExtra("BPNN",concat(sexTopic.index,concat(ageTopic.index,concat(hobbyTopic.index,colorTopic.index))));
                        startActivity(newIntent);
                        finish();//将最上面的Activity移出栈，避免可以返回此页面
                    }
                    break;
                }
                default:{
                    break;
                }
            }
        });
    }
}
