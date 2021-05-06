package com.example.OpenGift.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.TextView;

import com.example.OpenGift.activity.MainActivity;


/**
静态方法库
 */
public class utils {

    public static String serverPath="10.128.40.176:8001";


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
     登出
     */
    public static void logout(MainActivity activity){
        SharedPreferences sp = activity.getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.remove("id");
        editor.remove("password");
        editor.remove("email");
        editor.apply();
        activity.setTabSelection(3);
    }
}
