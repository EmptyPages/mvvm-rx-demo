package io.coderf.arklab.demo.paging;

import android.app.Application;

import androidx.annotation.NonNull;

import io.coderf.arklab.common.viewmodel.PagingViewModel;
import io.coderf.arklab.demo.network.RepoBean;

/**
 * 分页演示 ViewModel。
 * <p>
 * 只需实现 {@link #createPagingQuery()}；Pager 创建与首次刷新由基类完成，
 * 页面 observe {@link #getItems()} 提交给 PagingDataAdapter 即可。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class DemoPagingViewModel extends PagingViewModel<RepoBean, SearchQuery> {

    public DemoPagingViewModel(@NonNull Application application) {
        super(application, DemoPagingRepository.getInstance(application));
    }

    @Override
    protected SearchQuery createPagingQuery() {
        return new SearchQuery("android");
    }
}
