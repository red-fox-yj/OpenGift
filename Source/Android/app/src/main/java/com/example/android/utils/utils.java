package com.example.android.utils;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.TextView;


/**
静态方法库
 */
public class utils {

    /**
    将有效的用户名和密码保存到本地
     */
    public static void saveToSp(Activity activity,String user_id, String user_password){
        SharedPreferences sp = activity.getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putString("user_id", user_id);
        editor.putString("user_password", user_password);
        editor.apply();
    }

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
}
