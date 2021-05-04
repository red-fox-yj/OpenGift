package com.example.OpenGift.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.OpenGift.R;
import com.example.OpenGift.activity.MainActivity;

import java.util.Objects;

import static com.example.OpenGift.utils.utils.logout;

public class UserPageFragment extends Fragment {
    View fragmentView;
    TextView tv_id;
    TextView tv_email;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_user_page, container, false);
        initView();
        loadInformation();
        return fragmentView;
    }

    /**
    初始化控件
     */
    private void initView(){
        tv_id=fragmentView.findViewById(R.id.tv_id);
        tv_email=fragmentView.findViewById(R.id.tv_email);
        fragmentView.findViewById(R.id.bt_modify).setOnClickListener(v->{
            MainActivity activity =(MainActivity)getActivity();
            assert activity != null;
            activity.setTabSelection(6);
        });
        fragmentView.findViewById(R.id.logout).setOnClickListener(v->{
            MainActivity activity =(MainActivity)getActivity();
            assert activity != null;
            logout(activity);
        });
    }

    private void loadInformation(){
        SharedPreferences sp = Objects.requireNonNull(getActivity()).getSharedPreferences("open_gift", Context.MODE_PRIVATE);
        String sp_id = sp.getString("id", null);
        tv_id.setText(sp_id);
        String sp_email = sp.getString("email", null);
        tv_email.setText(sp_email);
    }
}
