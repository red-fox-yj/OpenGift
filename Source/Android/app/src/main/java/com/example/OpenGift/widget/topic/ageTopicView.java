package com.example.OpenGift.widget.topic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.example.OpenGift.R;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :年龄答题自定义控件
 * filename : ageTopicView.java
 */
public class ageTopicView extends LinearLayout {
    View inflate;
    public int numLimit=1;
    public int numNow=0;
    public double[] index =new double []{0,0,0};
    public ageTopicView(Context context) {
        super(context);
        init();
    }

    public ageTopicView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public ageTopicView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    /**
    初始化
     */
    private void init(){
        inflate = inflate(getContext(), R.layout.layout_topic_age, this);
        //控件绑定
        RelativeLayout item1=findViewById(R.id.item1);
        ImageView item1_is_chose=findViewById(R.id.item1_is_chose);
        //设置监听
        item1.setOnClickListener(v->{
            if(item1_is_chose.getVisibility()==View.VISIBLE){
                item1_is_chose.setVisibility(INVISIBLE);
                index[0]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item1_is_chose.setVisibility(VISIBLE);
                    index[0]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item2=findViewById(R.id.item2);
        ImageView item2_is_chose=findViewById(R.id.item2_is_chose);
        //设置监听
        item2.setOnClickListener(v->{
            if(item2_is_chose.getVisibility()==View.VISIBLE){
                item2_is_chose.setVisibility(INVISIBLE);
                index[1]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item2_is_chose.setVisibility(VISIBLE);
                    index[1]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item3=findViewById(R.id.item3);
        ImageView item3_is_chose=findViewById(R.id.item3_is_chose);
        //设置监听
        item3.setOnClickListener(v->{
            if(item3_is_chose.getVisibility()==View.VISIBLE){
                item3_is_chose.setVisibility(INVISIBLE);
                index[2]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item3_is_chose.setVisibility(VISIBLE);
                    index[2]=1;
                    numNow++;
                }
            }
        });
    }
}
