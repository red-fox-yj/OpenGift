package com.example.android.activity;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.android.R;

import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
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

    /**
    读取json文件里面的模型参数数据
     */
    public RealMatrix readModelParam(String filepath, String param) throws IOException, JSONException {
        //打开存放在assets文件夹下面的json格式的文件并且放在文件输入流里面
        InputStreamReader inputStreamReader = new InputStreamReader(getAssets().open(filepath), StandardCharsets.UTF_8);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        String line;
        StringBuilder stringBuilder = new StringBuilder();
        while((line = bufferedReader.readLine()) != null) {
            stringBuilder.append(line);
        }
        bufferedReader.close();
        inputStreamReader.close();

        JSONArray jsonArray = new JSONObject(stringBuilder.toString()).getJSONArray(param);
        //将JSONArray转数组
        double[][] params = new double[jsonArray.length()][jsonArray.getJSONArray(0).length()];
        for (int i = 0; i < jsonArray.length(); i++) {
            for(int j=0;j<jsonArray.getJSONArray(i).length();j++){
                params[i][j]=jsonArray.getJSONArray(i).getDouble(j);
            }
        }
        //将数组转化为矩阵
        return new Array2DRowRealMatrix(params);
    }
}
