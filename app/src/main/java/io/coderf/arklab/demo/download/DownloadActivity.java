package io.coderf.arklab.demo.download;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;

import io.coderf.arklab.common.utils.download.DownloadManager;
import io.coderf.arklab.common.utils.download.listener.DownloadListener;
import io.coderf.arklab.demo.R;
import io.reactivex.rxjava3.disposables.Disposable;

/**
 * 下载演示页。
 * <p>
 * {@link DownloadManager#download(android.app.Activity, String, String, DownloadListener)}
 * 返回惰性 Observable，必须 subscribe 才会真正开始下载；
 * dispose 即取消（触发 {@link DownloadListener#onCancel()}）。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class DownloadActivity extends AppCompatActivity {

    /** 稳定的小文件（W3C 示例 PDF） */
    private static final String FILE_URL =
            "https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf";

    private ProgressBar pbDownload;
    private TextView tvStatus;
    private Disposable downloadDisposable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_download);

        pbDownload = findViewById(R.id.pb_download);
        tvStatus = findViewById(R.id.tv_status);
        Button btnDownload = findViewById(R.id.btn_download);

        btnDownload.setOnClickListener(v -> startDownload());
    }

    private void startDownload() {
        btnDownloadEnabled(false);
        tvStatus.setText("准备下载...");
        pbDownload.setProgress(0);

        downloadDisposable = DownloadManager.getInstance()
                .download(this, FILE_URL, "demo_dummy.pdf", new DownloadListener() {
                    @Override
                    public void onStart() {
                        tvStatus.setText("下载开始");
                    }

                    @Override
                    public void onProgress(int progress) {
                        pbDownload.setProgress(progress);
                        tvStatus.setText("下载进度 " + progress + "%");
                    }

                    @Override
                    public void onFinish(File file) {
                        pbDownload.setProgress(100);
                        tvStatus.setText("下载完成：" + file.getAbsolutePath());
                        btnDownloadEnabled(true);
                    }

                    @Override
                    public void onError(Exception e) {
                        tvStatus.setText("下载失败：" + e.getMessage());
                        btnDownloadEnabled(true);
                    }

                    @Override
                    public void onCancel() {
                        tvStatus.setText("已取消下载");
                        btnDownloadEnabled(true);
                    }
                })
                .subscribe(file -> {
                    // 结果已在 onFinish 回调处理
                }, throwable -> {
                    tvStatus.setText("下载异常：" + throwable.getMessage());
                    btnDownloadEnabled(true);
                });
    }

    private void btnDownloadEnabled(boolean enabled) {
        Button btn = findViewById(R.id.btn_download);
        btn.setEnabled(enabled);
    }

    @Override
    protected void onDestroy() {
        if (downloadDisposable != null && !downloadDisposable.isDisposed()) {
            downloadDisposable.dispose();
        }
        super.onDestroy();
    }
}
