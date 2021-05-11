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
 * description :颜色答题自定义控件
 * filename : colorTopic.java
 */
public class colorTopicView extends LinearLayout {
    View inflate;
    public int numLimit=3;
    public int numNow=0;
    public double[] index =new double []{0,0,0,0,0,0,0,0};
    public colorTopicView(Context context) {
        super(context);
        init();
    }

    public colorTopicView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public colorTopicView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    /**
    初始化
     */
    private void init(){
        inflate = inflate(getContext(), R.layout.layout_color_view, this);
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
    }
}
