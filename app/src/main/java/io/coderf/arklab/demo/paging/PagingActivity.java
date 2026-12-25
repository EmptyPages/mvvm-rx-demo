package io.coderf.arklab.demo.paging;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import io.coderf.arklab.common.base.SimpleRequestUi;
import io.coderf.arklab.demo.R;

/**
 * 分页演示页。
 * <p>
 * 注意：分页链路不经 BaseRxViewModel.subscribeRequest，
 * 错误 UI 依赖仓库上的 requestUi，这里同样注入 SimpleRequestUi。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class PagingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paging);

        // 分页错误 Toast：注入仓库级 RequestUi
        DemoPagingRepository.getInstance(this).setRequestUi(new SimpleRequestUi(this));

        DemoPagingViewModel viewModel = new ViewModelProvider(this)
                .get(DemoPagingViewModel.class);

        RepoPagingAdapter adapter = new RepoPagingAdapter();
        RecyclerView recyclerView = findViewById(R.id.rv_repos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        viewModel.getItems().observe(this,
                pagingData -> adapter.submitData(getLifecycle(), pagingData));
    }

    @Override
    protected void onDestroy() {
        DemoPagingRepository.getInstance(this).setRequestUi(null);
        super.onDestroy();
    }
}
