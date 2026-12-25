package io.coderf.arklab.demo.network;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import io.coderf.arklab.common.base.SimpleRequestUi;
import io.coderf.arklab.demo.R;

/**
 * 网络演示页。
 * <p>
 * 关键一步：把 {@link SimpleRequestUi} 注入 ViewModel，
 * 由它承接 Loading 弹框（RxLoadingDialog）与错误 Toast。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class NetworkActivity extends AppCompatActivity {

    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_network);

        tvResult = findViewById(R.id.tv_result);

        NetworkViewModel viewModel = new ViewModelProvider(this).get(NetworkViewModel.class);
        // 注入简单请求 UI：Loading 弹框 + Toast
        viewModel.setRequestUi(new SimpleRequestUi(this));
        viewModel.getResultText().observe(this, text -> tvResult.setText(text));

        findViewById(R.id.btn_success).setOnClickListener(v -> viewModel.loadRepos());
        findViewById(R.id.btn_fail).setOnClickListener(v -> viewModel.loadReposFailure());
    }
}
