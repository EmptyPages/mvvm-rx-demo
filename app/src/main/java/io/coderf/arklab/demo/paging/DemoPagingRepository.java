package io.coderf.arklab.demo.paging;

import android.content.Context;

import java.util.List;

import io.coderf.arklab.common.api.ApiRetrofit;
import io.coderf.arklab.common.repository.PagingRepositoryImpl;
import io.coderf.arklab.demo.network.DemoApi;
import io.coderf.arklab.demo.network.RepoBean;
import io.coderf.arklab.demo.network.SearchResultBean;
import io.reactivex.rxjava3.core.Observable;

/**
 * 分页演示仓库：实现 {@link #requestPaging}，每页返回 items 列表。
 * <p>
 * 分页错误经 {@link io.coderf.arklab.common.api.ErrorConsumer} 交给
 * 仓库的 requestUi（页面注入 SimpleRequestUi）Toast 展示。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class DemoPagingRepository extends PagingRepositoryImpl<DemoApi, RepoBean, SearchQuery> {

    private static final String BASE_URL = "https://api.github.com";

    private static volatile DemoPagingRepository instance;

    private final DemoApi api;

    private DemoPagingRepository(Context context) {
        ApiRetrofit retrofit = new ApiRetrofit.Builder(context.getApplicationContext())
                .setBaseUrl(BASE_URL)
                .setJumpAutoParse(true)
                .addHeader("User-Agent", "mvvm-rx-demo")
                .builder();
        api = retrofit.getApiService(DemoApi.class);
        setApiService(api);
    }

    /** 全局单例：ViewModel 构造（super 参数）中即可取得，不依赖注入框架 */
    public static DemoPagingRepository getInstance(Context context) {
        if (instance == null) {
            synchronized (DemoPagingRepository.class) {
                if (instance == null) {
                    instance = new DemoPagingRepository(context.getApplicationContext());
                }
            }
        }
        return instance;
    }

    @Override
    public Observable<List<RepoBean>> requestPaging(int currentPage, int pageSize,
                                                    SearchQuery query) {
        return api.searchRepos(query.getKeyword(), currentPage, pageSize)
                .map(SearchResultBean::getItems);
    }
}
