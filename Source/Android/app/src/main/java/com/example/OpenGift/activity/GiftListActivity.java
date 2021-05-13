package com.example.OpenGift.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.OpenGift.MyApplication;
import com.example.OpenGift.R;

import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Objects;



/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :礼物清单活动
 * filename : GiftListActivity.java
 */
public class GiftListActivity extends AppCompatActivity {
    MyApplication app;
    TextView tv_giftList1;
    TextView tv_giftList2;
    TextView tv_gift1;
    TextView tv_gift2;
    TextView tv_gift3;
    TextView tv_headLine;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gift_list);
        initView();
        generateGiftList_BPNN_RBM();
    }

    /**
     * 防止横竖屏切换时销毁activity
     * @param newConfig
     */
    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    /**
     * 初始化
     */
    private void initView() {
        app = (MyApplication) getApplication();
        tv_giftList1 = findViewById(R.id.tv_giftList1);
        tv_giftList2 = findViewById(R.id.tv_giftList2);
        tv_gift1 = findViewById(R.id.tv_gift1);
        tv_gift2 = findViewById(R.id.tv_gift2);
        tv_gift3 = findViewById(R.id.tv_gift3);
        tv_headLine = findViewById(R.id.tv_headLine);
        findViewById(R.id.bt_back).setOnClickListener(v -> {
            //返回主页面
            finish();
        });
        findViewById(R.id.bt_to_gift1).setOnClickListener(v -> {
            toTaoBao(tv_gift1.getText().toString());
            if (isLogin()) {
                saveGiftRecords(tv_gift1);
            }
        });
        findViewById(R.id.bt_to_gift2).setOnClickListener(v -> {
            toTaoBao(tv_gift2.getText().toString());
            if (isLogin()) {
                saveGiftRecords(tv_gift2);
            }
        });
        findViewById(R.id.bt_to_gift3).setOnClickListener(v -> {
            toTaoBao(tv_gift3.getText().toString());
            if (isLogin()) {
                saveGiftRecords(tv_gift3);
            }
        });
        //设置字体
        //汉仪尚巍手书
        tv_headLine.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYShangWeiShouShuW.ttf"));
        //汉仪铸字木头人字体
        tv_gift1.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYZhuZiMuTouRenW.ttf"));
        tv_gift2.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYZhuZiMuTouRenW.ttf"));
        tv_gift3.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/HYZhuZiMuTouRenW.ttf"));
    }

    /**
     * 读取json文件里面的模型参数数据
     */
    public RealMatrix readParams(String param) throws IOException, JSONException {
        InputStreamReader inputStreamReader;
        File modelFile = new File(getExternalFilesDir("OpenGift").toString() + "/params.json");
        if (modelFile.exists()) {
            //优先读取sdcard下的json文件到文件输入流
            inputStreamReader = new InputStreamReader(new FileInputStream(modelFile), StandardCharsets.UTF_8);
        } else {
            inputStreamReader = new InputStreamReader(getAssets().open("params.json"), StandardCharsets.UTF_8);
        }
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String line;
        StringBuilder stringBuilder = new StringBuilder();
        while ((line = bufferedReader.readLine()) != null) {
            stringBuilder.append(line);
        }
        bufferedReader.close();
        inputStreamReader.close();

        JSONArray jsonArray = new JSONObject(stringBuilder.toString()).getJSONArray(param);
        //将JSONArray转数组
        double[][] params = new double[jsonArray.length()][jsonArray.getJSONArray(0).length()];
        for (int i = 0; i < jsonArray.length(); i++) {
            for (int j = 0; j < jsonArray.getJSONArray(i).length(); j++) {
                params[i][j] = jsonArray.getJSONArray(i).getDouble(j);
            }
        }
        //将数组转化为矩阵
        return new Array2DRowRealMatrix(params);
    }


    /**
     * BPM计算结果
     */
    private double[] calculate_RBM(RealMatrix input) {
        RealMatrix w = null;
        RealMatrix a = null;
        RealMatrix b = null;
        try {
            w = readParams("w");
            a = readParams("a");
            b = readParams("b");
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
        //step1
        RealMatrix hidden_activations = input.multiply(w).add(a);
        //step2
        double[][] temp = hidden_activations.getData();//把矩阵转化为数组进行运算
        for (int i = 0; i < temp.length; i++) {
            for (int j = 0; j < temp[i].length; j++) {
                double randNum = Math.random();
                if (sigmoid(temp[i][j]) > randNum) {
                    temp[i][j] = 1;
                } else {
                    temp[i][j] = 0;
                }
            }
        }
        RealMatrix hidden_states = new Array2DRowRealMatrix(temp);
        //step3
        RealMatrix visible_activations = hidden_states.multiply(w.transpose()).add(b);
        //step4
        temp = visible_activations.getData();//把矩阵转化为数组进行运算
        for (int i = 0; i < temp.length; i++) {
            for (int j = 0; j < temp[i].length; j++) {
                double randNum = Math.random();
                if (sigmoid(temp[i][j]) > randNum) {
                    temp[i][j] = 1;
                } else {
                    temp[i][j] = 0;
                }
            }
        }
        System.out.println("input:" + input.getRowDimension() + "," + input.getColumnDimension());
        System.out.println("w1:" + w.getRowDimension() + "," + w.getColumnDimension());
        System.out.println("b1:" + a.getRowDimension() + "," + a.getColumnDimension());
        System.out.println("w2" + b.getRowDimension() + "," + b.getColumnDimension());
        System.out.println("结果为:" + Arrays.toString(temp[0]));
        return temp[0];
    }

    /**
     * BPNN计算结果
     */
    private double[] calculate_BPNN(RealMatrix input) {
        RealMatrix w1 = null;
        RealMatrix b1 = null;
        RealMatrix w2 = null;
        RealMatrix b2 = null;
        try {
            w1 = readParams("w1");
            b1 = readParams("b1");
            w2 = readParams("w2");
            b2 = readParams("b2");
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
        //step1
        RealMatrix z1 = w1.multiply(input).add(b1);
        //step2
        double[][] temp = z1.getData();//把矩阵转化为数组进行运算
        for (int i = 0; i < temp.length; i++) {
            for (int j = 0; j < temp[i].length; j++) {
                temp[i][j] = tanh(temp[i][j]);
            }
        }
        RealMatrix a1 = new Array2DRowRealMatrix(temp);
        //step3
        RealMatrix z2 = w2.multiply(a1);
        //step4
        temp = z2.getData();//把矩阵转化为数组进行运算
        for (int i = 0; i < temp.length; i++) {
            for (int j = 0; j < temp[i].length; j++) {
                temp[i][j] = 1 / (1 + Math.exp(-temp[i][j]));
            }
        }
        RealMatrix a2 = new Array2DRowRealMatrix(temp);
        //step5
        temp = a2.transpose().getData();
        System.out.println("input:" + input.getRowDimension() + "," + input.getColumnDimension());
        System.out.println("w1:" + w1.getRowDimension() + "," + w1.getColumnDimension());
        System.out.println("b1:" + b1.getRowDimension() + "," + b1.getColumnDimension());
        System.out.println("w2" + w2.getRowDimension() + "," + w2.getColumnDimension());
        System.out.println("b2:" + b2.getRowDimension() + "," + b2.getColumnDimension());
        System.out.println("结果为:" + Arrays.toString(temp[0]));
        return temp[0];
    }

    /**
     * 生成礼物清单统一入口
     */
    private void generateGiftList_BPNN_RBM() {
        //BPNN计算
        double[] giftList_BPNN = calculate_BPNN(new Array2DRowRealMatrix(Objects.requireNonNull(getIntent().getDoubleArrayExtra("BPNN"))));
        // 先查找激活值最大的两个礼物类别
        int indexMax1 = 0;
        double numMax1 = -999;
        for (int i = 0; i < giftList_BPNN.length; i++) {
            if (giftList_BPNN[i] > numMax1) {
                numMax1 = giftList_BPNN[i];
                indexMax1 = i;
            }
        }
        giftList_BPNN[indexMax1] = -999;
        int indexMax2 = 0;
        double numMax2 = -999;
        for (int i = 0; i < giftList_BPNN.length; i++) {
            if (giftList_BPNN[i] > numMax2) {
                numMax2 = giftList_BPNN[i];
                indexMax2 = i;
            }
        }
        giftList_BPNN[indexMax1] = numMax1;
        //更新UI
        tv_giftList1.setText(app.indexToGift.get(indexMax1) + "、" + app.indexToGift.get(indexMax2));
        tv_gift1.setText(app.indexToGift.get(indexMax1));
        tv_gift2.setText(app.indexToGift.get(indexMax2));

        //新建线程查询礼物挑选记录并生成计算结果
        Thread dbThread = new Thread() {
            @Override
            public void run() {
                //连接数据库
                try {
                    Class.forName("com.mysql.jdbc.Driver");//动态加载类
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
                Connection connection = null;
                //连接数据库
                try {
                    connection = (Connection) DriverManager.getConnection("jdbc:mysql://cdb-g76irqy0.cd.tencentcdb.com:10186/mysql", "root", "red-fox-yj2020");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    SharedPreferences sp = Objects.requireNonNull(getSharedPreferences("OpenGift", Context.MODE_PRIVATE));
                    String sp_email = sp.getString("email", null);
                    String sql = "SELECT record FROM GIFT_RECORDS WHERE  email =" + "'" + sp_email + "'"; //要执行的sql语句
                    System.out.println(sql);
                    try {
                        ResultSet result = stmt.executeQuery(sql); //使用executeQury方法执行sql语句 返回ResultSet对象 即查询的结果
                        if (result.next()) {
                            result.first();//恢复游标位置
                            //在UI线程中执行
                            statisticsGiftRecord_generateGiftList(result, giftList_BPNN);
                        } else {
                            runOnUiThread(() -> {
                                tv_giftList2.setText("未识别出您的礼物挑选习惯呢，多挑点礼物试试吧！");
                            });
                        }
                        result.close();
                    } catch (SQLException e) {
                        //数据库查询失败
                        runOnUiThread(() -> {
                            tv_giftList2.setText("数据库查询失败," + e.toString());
                            e.printStackTrace();
                        });
                    }
                    try {//释放链接
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                } else {
                    runOnUiThread(() -> {
                        tv_giftList2.setText("数据库连接失败");
                    });
                }
            }
        };
        if (isLogin()) {
            dbThread.start();
        } else {
            tv_giftList2.setText("您还未登录哦！");
        }
    }


    /**
     * 统计礼物挑选记录并计算生成预测的礼物清单
     *
     * @param result
     * @param giftList_BPNN
     * @throws SQLException
     */
    private void statisticsGiftRecord_generateGiftList(ResultSet result, double[] giftList_BPNN) throws SQLException {
        int[] giftHabit = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        //统计礼物挑选记录
        do {
            giftHabit[(int) result.getObject(1)]++;
        } while (result.next());
        //根据送礼习惯生成预测的礼物清单
        double[] giftList_BPM = calculate_RBM(new Array2DRowRealMatrix(new double[][]{generateGiftHabit(giftHabit)}));
        //判断是否有习惯预测礼物类别生成
        int indexMax = -1;
        double numMax = -999;
        for (int i = 0; i < giftList_BPM.length; i++) {
            if (giftList_BPM[i] == 1) {
                if (giftList_BPNN[i] > numMax) {
                    numMax = giftList_BPNN[i];
                    indexMax = i;
                }
            }
        }
        int finalIndexMax = indexMax;
        runOnUiThread(() -> {
            if (finalIndexMax == -1) {
                tv_giftList2.setText("未识别出您的礼物挑选习惯呢，多挑点礼物试试吧！");
            } else {
                tv_giftList2.setText(app.indexToGift.get(finalIndexMax));
                tv_gift3.setVisibility(View.VISIBLE);
                tv_gift3.setText(app.indexToGift.get(finalIndexMax));
                findViewById(R.id.bt_to_gift3).setVisibility(View.VISIBLE);
            }
        });
    }

    /**
     * 根据统计得到的礼物挑选记录生成礼物习惯
     *
     * @param giftHabit
     * @return
     */
    private double[] generateGiftHabit(int[] giftHabit) {
        // 查找礼物挑选次数最多的三个礼物类别
        int indexMax1 = 0;
        int numMax1 = -999;
        for (int i = 0; i < giftHabit.length; i++) {
            if (giftHabit[i] > numMax1) {
                numMax1 = giftHabit[i];
                indexMax1 = i;
            }
        }
        giftHabit[indexMax1] = -999;
        int indexMax2 = 0;
        int numMax2 = -999;
        for (int i = 0; i < giftHabit.length; i++) {
            if (giftHabit[i] > numMax2) {
                numMax2 = giftHabit[i];
                indexMax2 = i;
            }
        }
        giftHabit[indexMax2] = -999;
        int indexMax3 = 0;
        int numMax3 = -999;
        for (int i = 0; i < giftHabit.length; i++) {
            if (giftHabit[i] > numMax3) {
                numMax3 = giftHabit[i];
                indexMax3 = i;
            }
        }
        double[] habitGenerate = new double[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        habitGenerate[indexMax1] = 1;
        habitGenerate[indexMax2] = 1;
        habitGenerate[indexMax3] = 1;
        return habitGenerate;
    }

    /**
     * 保存用户的礼物挑选记录
     *
     * @param tv_gift
     */
    private void saveGiftRecords(TextView tv_gift) {
        int record = app.giftToIndex.get(tv_gift.getText().toString());
        //新建线程插入礼物挑选记录
        new Thread() {
            @Override
            public void run() {
                //连接数据库
                try {
                    Class.forName("com.mysql.jdbc.Driver");//动态加载类
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
                Connection connection = null;
                //连接数据库
                try {
                    connection = (Connection) DriverManager.getConnection("jdbc:mysql://cdb-g76irqy0.cd.tencentcdb.com:10186/mysql", "root", "red-fox-yj2020");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                if (connection != null) {
                    Statement stmt = null; //根据返回的Connection对象创建 Statement对象
                    try {
                        stmt = connection.createStatement();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    SharedPreferences sp = Objects.requireNonNull(getSharedPreferences("OpenGift", Context.MODE_PRIVATE));
                    String sp_email = sp.getString("email", null);
                    Date time = new Date();
                    SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    String sql = "INSERT INTO GIFT_RECORDS (email,record,time) VALUES (" + "'" + sp_email + "'," + "'" + record + "'," + "'" + timeFormat.format(time) + "'" + ")"; //要执行的sql语句
                    System.out.println(sql);
                    try {
                        if (stmt.executeUpdate(sql) == 1) {
                            runOnUiThread(() -> {
                                Toast.makeText(getApplicationContext(), "礼物挑选记录上传成功", Toast.LENGTH_SHORT).show();
                            });
                        } else {
                            runOnUiThread(() -> {
                                Toast.makeText(getApplicationContext(), "未知原因，数据库插入失败", Toast.LENGTH_SHORT).show();
                            });
                        }
                    } catch (SQLException e) {
                        //数据库插入失败
                        runOnUiThread(() -> {
                            Toast.makeText(getApplicationContext(), "数据库插入失败" + e.toString(), Toast.LENGTH_SHORT).show();
                        });
                        e.printStackTrace();
                    }
                    try {//释放链接
                        connection.close();
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                } else {
                    runOnUiThread(() -> {
                        Toast.makeText(getApplicationContext(), "数据库连接失败", Toast.LENGTH_SHORT).show();
                    });
                }
            }
        }.start();
    }

    /**
     * 双曲正切函数
     */
    public double tanh(double value) {
        double ex = Math.pow(Math.E, value);// e^x
        double ey = Math.pow(Math.E, -value);//e^(-x)
        double sinhx = ex - ey;
        double coshx = ex + ey;
        return sinhx / coshx;
    }

    /**
     * sigmoid函数
     */
    public double sigmoid(double value) {
        double e = Math.pow(Math.E, -value);//e^(-x)
        return 1 / (1 + e);
    }

    /**
     * 检查是否安装了淘宝
     *
     * @param packageName
     * @return
     */
    public boolean checkPackage(String packageName) {
        if (packageName == null || "".equals(packageName))
            return false;
        try {
            this.getPackageManager().getApplicationInfo(packageName, PackageManager
                    .GET_UNINSTALLED_PACKAGES);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    /**
     * 跳转淘宝
     */
    void toTaoBao(String giftClass) {
        if (!checkPackage("com.taobao.taobao")) {
            Toast.makeText(GiftListActivity.this, "您还没有安装淘宝哦！", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(GiftListActivity.this, WebTaobaoActivity.class);
            intent.putExtra("url", "https://s.taobao.com/search?q=" + giftClass + "&imgfile=&commend=all&ssid=s5-e&search_type=item&sourceId=tb.index&spm=a21bo.2017.201856-taobao-item.1&ie=utf8&initiative_id=tbindexz_20170306");
            startActivity(intent);
            return;
        }
        String tbPath = "https://s.taobao.com/search?q=" + giftClass + "&imgfile=&commend=all&ssid=s5-e&search_type=item&sourceId=tb.index&spm=a21bo.2017.201856-taobao-item.1&ie=utf8&initiative_id=tbindexz_20170306";
        Intent intent = new Intent();
        intent.setAction("Android.intent.action.VIEW");
        Uri uri = Uri.parse(tbPath); // 商品地址
        intent.setData(uri);//com.taobao.search.sf.MainSearchResultActivity
        intent.setClassName("com.taobao.taobao", "com.taobao.search.sf.MainSearchResultActivity");
        startActivity(intent);
    }

    /**
     * 判断用户是否登录
     */
    private boolean isLogin() {
        SharedPreferences sp = getSharedPreferences("OpenGift", Context.MODE_PRIVATE);
        String sp_name = sp.getString("id", null);
        String sp_password = sp.getString("password", null);
        String sp_email = sp.getString("email", null);
        return sp_name != null && sp_password != null && sp_email != null;
    }

}
