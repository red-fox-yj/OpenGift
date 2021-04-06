package com.example.android.activity;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.android.R;

import java.util.Arrays;

public class GiftListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gift_list);
        //获取模型输入单元信息
        Toast.makeText(this, Arrays.toString(getIntent().getIntArrayExtra("model-B1")), Toast.LENGTH_SHORT).show();
        Toast.makeText(this, Arrays.toString(getIntent().getIntArrayExtra("model-B2")), Toast.LENGTH_SHORT).show();
    }
}
