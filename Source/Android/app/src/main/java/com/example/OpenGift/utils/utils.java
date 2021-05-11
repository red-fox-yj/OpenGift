package com.example.OpenGift.utils;

import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.TextView;


/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :静态方法库
 * filename : utils.java
 */
public class utils {

    /**
     * 判断输入框是否为空
     */
    public static boolean isEmpty(EditText EditText_input){
        return EditText_input.getText().toString().equals("");
    }

    /**
    更新status值，加载动画
     */
    public static void setStatus(TextView status,String tip){
        status.setText(tip);
        Animation translateAnimation = new TranslateAnimation(0, 10, 0, 10);
        translateAnimation.setInterpolator(new CycleInterpolator(3));
        translateAnimation.setDuration(800);
        status.startAnimation(translateAnimation);
    }

    /**
     * 数据加密
     * @param message
     */
    public static String encryptString(String message){
        StringBuilder encode_result=new StringBuilder("");
        for(int i=0;i<message.length();i++){
            //判断是否为字母
            if(Character.isLowerCase(message.charAt(i))||Character.isUpperCase(message.charAt(i))){
                if((64<message.charAt(i)&&message.charAt(i)<78)||(96<message.charAt(i)&&message.charAt(i)<110)){
                    encode_result.append("00").append((message.charAt(i) + 13) * 2).append("|");
                }
                else {
                    encode_result.append("01").append(message.charAt(i) - 23).append("|");
                }
            }
            else {
                //为数字
                encode_result.append("02").append(message.charAt(i)).append("|");
            }
        }
        return encode_result.toString();
    }
}
