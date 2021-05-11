package com.example.OpenGift.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.OpenGift.MyApplication;
import com.example.OpenGift.R;
import com.example.OpenGift.connect.DownloadUtil;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;

import java.util.Objects;

import static com.example.OpenGift.utils.utils.setStatus;

/**
 * author : red-fox-yj
 * date : 2021/5/11 14:17
 * description :模型下载片段
 * filename : DownLoadModelFragment.java
 */
public class DownloadModelFragment extends Fragment {
    MyApplication app;
    CircularProgressBar circularProgressBar;
    View fragmentView;
    TextView status;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentView = inflater.inflate(R.layout.fragment_download_model, container, false);
        initView();
        return fragmentView;
    }

    /**
     * 初始化
     */
    private void initView() {
        app = (MyApplication) Objects.requireNonNull(getActivity()).getApplication();
        status = fragmentView.findViewById(R.id.tv_status);
        circularProgressBar = fragmentView.findViewById(R.id.circle);
        fragmentView.findViewById(R.id.bt_download).setOnClickListener(v -> {
            download();
        });
    }

    /**
     * 文件下载
     */
    private void download() {
        DownloadUtil.get().download("http://" + app.serverPath + "/model_params", getContext().getExternalFilesDir("OpenGift").toString(), "params.json", new DownloadUtil.OnDownloadListener() {
            @Override
            public void onDownloadSuccess() {
                //成功
                setStatus(status, "下载成功");
            }

            @Override
            public void onDownloading(int progress) {
                //进度
                status.setText(progress + "%");
                circularProgressBar.setProgress(progress);
            }

            @Override
            public void onDownloadFailed() {
                //失败
                setStatus(status, "下载失败");
            }
        });
    }
}
