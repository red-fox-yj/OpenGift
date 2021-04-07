package com.example.android.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.fragment.app.Fragment;

import com.example.android.R;
import com.example.android.activity.MainActivity;

public class UserEnterFragment extends Fragment {
    View fragmentView;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_enter, container, false);
        fragmentView.findViewById(R.id.login).setOnClickListener(v->{
            login();
        });
        return fragmentView;
    }

    /*
    用户登录
     */
    private void login(){
        SharedPreferences sp = getActivity().getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        EditText et_user_name=fragmentView.findViewById(R.id.et_user_name);
        EditText et_user_password=fragmentView.findViewById(R.id.et_user_password);
        editor.putString("user_name", String.valueOf(et_user_name.getText()));
        editor.putString("user_password", String.valueOf(et_user_password.getText()));
        editor.apply();
        MainActivity activity = (MainActivity) getActivity();
        activity.setTabSelection(3);
    }
}
