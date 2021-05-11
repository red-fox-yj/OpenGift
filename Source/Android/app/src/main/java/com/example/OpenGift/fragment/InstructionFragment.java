package com.example.OpenGift.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.OpenGift.R;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :说明片段
 * filename : InstructionFragment.java
 */
public class InstructionFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_instruction, container, false);
    }
}
