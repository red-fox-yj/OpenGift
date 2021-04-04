package com.example.android.activity;

import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.app.Fragment;
import androidx.appcompat.app.AppCompatActivity;
import com.example.android.R;
import com.example.android.fragment.*;

/*
答题活动
 */
public class TopicActivity  extends AppCompatActivity {
    FragmentManager mFragmentManager;
    FragmentTransaction mFragmentTransaction;
    age_fragment ageFragment;
    sex_fragment sexFragment;
    int index=0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);
        initView();
        toAgePage();
    }

    /*
    初始化
     */
    private void initView(){
        mFragmentManager=getFragmentManager();
        findViewById(R.id.next).setOnClickListener(v->{
            switch (index){
                case 0:{
                    save();
                    //跳转到年龄页
                    toSexPage();
                    index++;
                }
                case  1:{
                    save();
                    //跳转到颜色页
                    index++;
                }
                case  2:{
                    save();
                    //跳转到爱好页
                    index++;
                }
                case  3:{
                    save();
                    //跳转到礼物清单生成页
                }
            }
        });
    }

    /*
    切换年龄答题
     */
    private void toAgePage(){
        mFragmentTransaction = mFragmentManager.beginTransaction();
        //实例化要管理的fragment
        ageFragment = new age_fragment();
        //通过添加（事务处理的方式）将fragment加到对应的布局中
        mFragmentTransaction.add(R.id.fragment,ageFragment);
        //事务处理完需要提交
        mFragmentTransaction.commit();
    }

    /*
    切换性别答题
     */
    private void toSexPage(){
        //清除年龄答题
        remove(ageFragment);
        //重新进行提交
        mFragmentTransaction = mFragmentManager.beginTransaction();
        //实例化要管理的fragment
        sexFragment = new sex_fragment();
        //通过添加（事务处理的方式）将fragment加到对应的布局中
        mFragmentTransaction.add(R.id.fragment,sexFragment);
        //事务处理完需要提交
        mFragmentTransaction.commit();
    }

    private void save(){

    }

    /*
    清除Fragment
     */
    private void remove(Fragment f){
        mFragmentTransaction = mFragmentManager.beginTransaction();
        mFragmentTransaction.remove(f);
        mFragmentTransaction.commit();
    }
}
