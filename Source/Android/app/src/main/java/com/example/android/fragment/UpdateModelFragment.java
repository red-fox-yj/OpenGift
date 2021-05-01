package com.example.android.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import com.example.android.R;

public class UpdateModelFragment extends Fragment {
    View fragmentView;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView=inflater.inflate(R.layout.fragment_update_model, container, false);
        initView();
        return fragmentView;
    }

    private void initView(){
        fragmentView.findViewById(R.id.bt_update).setOnClickListener(v->{
            Toast.makeText(getActivity(), "更新成功", Toast.LENGTH_SHORT).show();
        });
    }

}
