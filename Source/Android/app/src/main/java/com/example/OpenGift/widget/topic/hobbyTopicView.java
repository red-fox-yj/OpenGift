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
 * description :爱好答题自定义控件
 * filename : hobbyTopic.java
 */
public class hobbyTopicView extends LinearLayout {
    View inflate;
    public int numLimit=12;
    public int numNow=0;
    public double[] index =new double []{0,0,0,0,0,0,0,0,0,0,0,0};
    public hobbyTopicView(Context context) {
        super(context);
        init();
    }

    public hobbyTopicView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public hobbyTopicView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    /**
    初始化
     */
    private void init(){
        inflate = inflate(getContext(), R.layout.layout_topic_hobby, this);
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
        //控件绑定
        RelativeLayout item4=findViewById(R.id.item4);
        ImageView item4_is_chose=findViewById(R.id.item4_is_chose);
        //设置监听
        item4.setOnClickListener(v->{
            if(item4_is_chose.getVisibility()==View.VISIBLE){
                item4_is_chose.setVisibility(INVISIBLE);
                index[3]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item4_is_chose.setVisibility(VISIBLE);
                    index[3]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item5=findViewById(R.id.item5);
        ImageView item5_is_chose=findViewById(R.id.item5_is_chose);
        //设置监听
        item5.setOnClickListener(v->{
            if(item5_is_chose.getVisibility()==View.VISIBLE){
                item5_is_chose.setVisibility(INVISIBLE);
                index[4]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item5_is_chose.setVisibility(VISIBLE);
                    index[4]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item6=findViewById(R.id.item6);
        ImageView item6_is_chose=findViewById(R.id.item6_is_chose);
        //设置监听
        item6.setOnClickListener(v->{
            if(item6_is_chose.getVisibility()==View.VISIBLE){
                item6_is_chose.setVisibility(INVISIBLE);
                index[5]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item6_is_chose.setVisibility(VISIBLE);
                    index[5]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item7=findViewById(R.id.item7);
        ImageView item7_is_chose=findViewById(R.id.item7_is_chose);
        //设置监听
        item7.setOnClickListener(v->{
            if(item7_is_chose.getVisibility()==View.VISIBLE){
                item7_is_chose.setVisibility(INVISIBLE);
                index[6]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item7_is_chose.setVisibility(VISIBLE);
                    index[6]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item8=findViewById(R.id.item8);
        ImageView item8_is_chose=findViewById(R.id.item8_is_chose);
        //设置监听
        item8.setOnClickListener(v->{
            if(item8_is_chose.getVisibility()==View.VISIBLE){
                item8_is_chose.setVisibility(INVISIBLE);
                index[7]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item8_is_chose.setVisibility(VISIBLE);
                    index[7]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item9=findViewById(R.id.item9);
        ImageView item9_is_chose=findViewById(R.id.item9_is_chose);
        //设置监听
        item9.setOnClickListener(v->{
            if(item9_is_chose.getVisibility()==View.VISIBLE){
                item9_is_chose.setVisibility(INVISIBLE);
                index[8]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item9_is_chose.setVisibility(VISIBLE);
                    index[8]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item10=findViewById(R.id.item10);
        ImageView item10_is_chose=findViewById(R.id.item10_is_chose);
        //设置监听
        item10.setOnClickListener(v->{
            if(item10_is_chose.getVisibility()==View.VISIBLE){
                item10_is_chose.setVisibility(INVISIBLE);
                index[9]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item10_is_chose.setVisibility(VISIBLE);
                    index[9]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item11=findViewById(R.id.item11);
        ImageView item11_is_chose=findViewById(R.id.item11_is_chose);
        //设置监听
        item11.setOnClickListener(v->{
            if(item11_is_chose.getVisibility()==View.VISIBLE){
                item11_is_chose.setVisibility(INVISIBLE);
                index[10]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item11_is_chose.setVisibility(VISIBLE);
                    index[10]=1;
                    numNow++;
                }
            }
        });
        //控件绑定
        RelativeLayout item12=findViewById(R.id.item12);
        ImageView item12_is_chose=findViewById(R.id.item12_is_chose);
        //设置监听
        item12.setOnClickListener(v->{
            if(item12_is_chose.getVisibility()==View.VISIBLE){
                item12_is_chose.setVisibility(INVISIBLE);
                index[11]=0;
                numNow--;
            }else{
                if(numNow<numLimit){
                    item12_is_chose.setVisibility(VISIBLE);
                    index[11]=1;
                    numNow++;
                }
            }
        });
    }
}
