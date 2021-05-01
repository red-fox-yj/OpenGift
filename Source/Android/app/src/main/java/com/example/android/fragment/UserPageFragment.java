package com.example.android.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.android.R;
import com.example.android.activity.MainActivity;

public class UserPageFragment extends Fragment {
    View fragmentView;
    TextView user_name;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_page, container, false);
        initView();
        SharedPreferences sp = getActivity().getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        String sp_user_name = sp.getString("user_id", null);
        user_name.setText(sp_user_name);
        fragmentView.findViewById(R.id.logout).setOnClickListener(v->{
            logout();
        });
        return fragmentView;
    }

    /**
    绑定控件
     */
    private void initView(){
        user_name=fragmentView.findViewById(R.id.user_name);
        fragmentView.findViewById(R.id.bt_modify).setOnClickListener(v->{
            MainActivity activity =(MainActivity)getActivity();
            activity.setTabSelection(6);
        });
    }

    /**
    登出
     */
    private void logout(){
        SharedPreferences sp = getActivity().getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.remove("user_id");
        editor.remove("user_password");
        editor.apply();
        MainActivity activity =(MainActivity)getActivity();
        activity.setTabSelection(3);
    }
}
