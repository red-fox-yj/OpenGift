package com.example.android.activity;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.RemoteViews;
import android.widget.TextClock;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import com.example.android.R;

import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;

public class GiftListActivity extends AppCompatActivity {
    HashMap<Integer, String> giftIndex;
    TextView giftList1;
    TextView giftList2;
    TextView tv_gift1;
    TextView tv_gift2;
    TextView tv_gift3;
    TextView headLine;
    Handler tv_handler;
    Button no;
    private NotificationManager nm;
    public static int id = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gift_list);
        initView();
        //获取模型输入单元信息
        Toast.makeText(this, Arrays.toString(getIntent().getDoubleArrayExtra("model-B1")), Toast.LENGTH_SHORT).show();
        Toast.makeText(this, Arrays.toString(getIntent().getDoubleArrayExtra("model-B2")), Toast.LENGTH_SHORT).show();
        calculateModel_B(new Array2DRowRealMatrix(getIntent().getDoubleArrayExtra("model-B1")),"model-B1.json");
    }

    /**
    初始化
     */
    private void initView(){
        giftIndex= new HashMap<Integer, String>();
        giftIndex.put(0, "洗护");
        giftIndex.put(1, "美妆");
        giftIndex.put(2, "男装");
        giftIndex.put(3, "女装");
        giftIndex.put(4, "运动");
        giftIndex.put(5, "数码");
        giftIndex.put(6, "手机");
        giftIndex.put(7, "电器");
        giftIndex.put(8, "食品");
        giftIndex.put(9, "箱包");
        giftIndex.put(10, "鞋靴");
        giftIndex.put(11, "饰品");
        giftIndex.put(12, "车品");
        giftIndex.put(13, "保健");
        giftIndex.put(14, "鲜花");
        giftIndex.put(15, "盆栽");
        giftList1=findViewById(R.id.giftList1);
        giftList2=findViewById(R.id.giftList2);
        tv_gift1=findViewById(R.id.tv_gift1);
        tv_gift2=findViewById(R.id.tv_gift2);
        tv_gift3=findViewById(R.id.tv_gift3);
        headLine=findViewById(R.id.headLine);
        nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        no=findViewById(R.id.no);
        no.setOnClickListener(v->{
            //返回主页面
            finish();
        });
        findViewById(R.id.bt_to_gift1).setOnClickListener(v->{
            //跳转到淘宝界面
            totaoBao();
        });

        //设置字体
        //汉仪尚巍手书
        headLine.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYShangWeiShouShuW.ttf"));
        //汉仪铸字木头人字体
        tv_gift1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYZhuZiMuTouRenW.ttf"));
        tv_gift2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYZhuZiMuTouRenW.ttf"));
        tv_gift3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYZhuZiMuTouRenW.ttf"));


        tv_handler=new Handler(){
            @Override
            public void handleMessage(Message msg){
                switch (msg.what){
                    case 1:{
                        //giftList1.setText(msg.obj.toString());
                        giftList1.setText("洗护，美妆");
                        showNotification();
                        break;
                    }
                    default:{

                    }
                }
            }
        };
    }

    /**
     * 显示通知栏
     */
    private void  showNotification(){
        Intent intent = new Intent(this, MainActivity.class);
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        //8.0 以后需要加上channelId 才能正常显示
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            String channelId = "default";
            String channelName = "默认通知";
            manager.createNotificationChannel(new NotificationChannel(channelId, channelName, NotificationManager.IMPORTANCE_HIGH));
        }

//        //设置TaskStackBuilder
//        TaskStackBuilder stackBuilder = TaskStackBuilder.create(this);
//        stackBuilder.addParentStack(MainActivity.class);
//        stackBuilder.addNextIntent(intent);
//
//        PendingIntent pendingIntent1 = stackBuilder.getPendingIntent(0, PendingIntent.FLAG_UPDATE_CURRENT);

        RemoteViews remoteViews=new RemoteViews(getPackageName(),R.layout.remoteview_notification);
        remoteViews.setTextViewText(R.id.msg,"这是我");
        remoteViews.setImageViewResource(R.id.icon,R.drawable.ic_opengift);
        PendingIntent pendingIntent2=PendingIntent.getActivity(this,0,new Intent(this,TopicActivity.class),PendingIntent.FLAG_UPDATE_CURRENT);
        remoteViews.setOnClickPendingIntent(R.id.open_activity2,pendingIntent2);

        Notification notification = new NotificationCompat.Builder(this, "default")
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("标题")
                .setContentText("这是内容，点击我可以跳转")
                .setAutoCancel(true)
                .setDefaults(Notification.DEFAULT_ALL)
                .setWhen(System.currentTimeMillis())
                .setContent(remoteViews)
                .build();

        manager.notify(0,notification);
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

    /**
    双曲正切函数
     */
    public double tanh(double value) {
        double ex = Math.pow(Math.E, value);// e^x
        double ey = Math.pow(Math.E, -value);//e^(-x)
        double sinhx = ex-ey;
        double coshx = ex+ey;
        return sinhx/coshx;
    }

    public boolean checkPackage(String packageName)
    {
        if (packageName == null || "".equals(packageName))
            return false;
        try
        {
            this.getPackageManager().getApplicationInfo(packageName, PackageManager
                    .GET_UNINSTALLED_PACKAGES);
            return true;
        }
        catch (PackageManager.NameNotFoundException e)
        {
            return false;
        }
    }

    void totaoBao(){
        if (!checkPackage("com.taobao.taobao")){
            Toast.makeText(GiftListActivity.this,"请安装淘宝app！",Toast.LENGTH_LONG).show();
            Intent intent=new Intent(GiftListActivity.this,WebTaobaoActivity.class);
            intent.putExtra("url","https://item.taobao.com/item.htm?spm=a1z0d.6639537.1997196601.14.45d07484uw9hPZ&id=565080000925");
            startActivity(intent);
            return;
        }
        String tbPath="https://s.taobao.com/search?q=洗护&imgfile=&commend=all&ssid=s5-e&search_type=item&sourceId=tb.index&spm=a21bo.2017.201856-taobao-item.1&ie=utf8&initiative_id=tbindexz_20170306";
        Intent intent = new Intent();
        intent.setAction("Android.intent.action.VIEW");
        Uri uri = Uri.parse(tbPath); // 商品地址
        intent.setData(uri);//com.taobao.search.sf.MainSearchResultActivity
        intent.setClassName("com.taobao.taobao", "com.taobao.search.sf.MainSearchResultActivity");
        startActivity(intent);
    }

    /**
    model-B1计算结果
     */
    private void calculateModel_B(RealMatrix input,String modelPath){
        //开启线程进行计算
        new Thread(){
            @Override
            public void run(){
                RealMatrix w1 = null;
                RealMatrix b1 = null;
                RealMatrix w2 = null;
                RealMatrix b2 = null;
                try {
                    w1=readModelParam(modelPath,"w1");
                     b1=readModelParam(modelPath,"b1");
                    w2=readModelParam(modelPath,"w2");
                    b2=readModelParam(modelPath,"b2");
                } catch (IOException | JSONException e) {
                    e.printStackTrace();
                }
                //代入参数进行计算
                //step1
                RealMatrix z1=w1.multiply(input).add(b1);
                //step2
                double [][] temp=z1.getData();
                for(int i=0;i<temp.length;i++){
                    for (int j=0;j<temp[i].length;j++){
                        temp[i][j]=tanh(temp[i][j]);
                    }
                }
                RealMatrix a1=new Array2DRowRealMatrix(temp);
                //step3
                RealMatrix z2=w2.multiply(a1);
                //step4
                temp=z2.getData();
                for(int i=0;i<temp.length;i++){
                    for (int j=0;j<temp[i].length;j++){
                        temp[i][j]=1 / (1 + Math.exp(-temp[i][j]));
                    }
                }
                RealMatrix a2 = new Array2DRowRealMatrix(temp);
                //step5
                StringBuilder result= new StringBuilder();
                temp=a2.getData();
                for(int i=0;i<temp.length;i++){
                    for (int j=0;j<temp[i].length;j++){
                        if(temp[i][j]>0.5){
                            temp[i][j]=1;
                            result.append(giftIndex.get(i)).append(",");
                        }else {
                            temp[i][j]=0;
                        }
                    }
                }
                System.out.println("input:"+input.getRowDimension()+","+input.getColumnDimension());
                System.out.println("w1:"+w1.getRowDimension()+","+w1.getColumnDimension());
                System.out.println("b1:"+b1.getRowDimension()+","+b1.getColumnDimension());
                System.out.println("w2"+w2.getRowDimension()+","+w2.getColumnDimension());
                System.out.println("b2:"+b2.getRowDimension()+","+b2.getColumnDimension());
                System.out.println("结果为:"+ result);
                Message msg=Message.obtain();
                if(modelPath.equals("model-B1.json")){
                    msg.what=1;
                }else {
                    msg.what=2;
                }
                msg.obj=result;
                tv_handler.sendMessage(msg);
            }
        }.start();
    }
//    @Override
//    public boolean onKeyDown(int keyCode, KeyEvent event) {
//        if (keyCode == KeyEvent.KEYCODE_BACK) {
//            //重定向返回键
//            startActivity(new Intent(GiftListActivity.this,MainActivity.class));
//        }
//        return false;//其他事件正常
//    }
}
