package io.coderf.arklab.demo;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import io.coderf.arklab.demo.db.DbActivity;
import io.coderf.arklab.demo.download.DownloadActivity;
import io.coderf.arklab.demo.network.NetworkActivity;
import io.coderf.arklab.demo.paging.PagingActivity;

/**
 * 入口页：四个按钮分别进入 网络 / 分页 / DB / 下载 演示页。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_network).setOnClickListener(
                v -> startActivity(new Intent(this, NetworkActivity.class)));
        findViewById(R.id.btn_paging).setOnClickListener(
                v -> startActivity(new Intent(this, PagingActivity.class)));
        findViewById(R.id.btn_db).setOnClickListener(
                v -> startActivity(new Intent(this, DbActivity.class)));
        findViewById(R.id.btn_download).setOnClickListener(
                v -> startActivity(new Intent(this, DownloadActivity.class)));
    }
}
