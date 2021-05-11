package com.example.OpenGift.fragment;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.example.OpenGift.R;
import com.example.OpenGift.activity.TopicActivity;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :礼物片段
 * filename : GiftFragment.java
 */
public class GiftFragment extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View fragmentView=inflater.inflate(R.layout.fragment_gift, container, false);
        fragmentView.findViewById(R.id.gift_select).setOnClickListener(v->{
            Intent newIntent = new Intent(getActivity(), TopicActivity.class);
            startActivity(newIntent);
        });
        return fragmentView;
    }
}
