package io.coderf.arklab.demo.network;

import java.util.List;

import io.coderf.arklab.common.api.BaseApiService;
import io.reactivex.rxjava3.core.Observable;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

/**
 * 演示 API 接口（GitHub 公共 API，无 code/msg/data 信封）。
 * <p>
 * 通过 {@link io.coderf.arklab.common.api.ApiRetrofit.Builder#setJumpAutoParse(boolean)}
 * 跳过框架默认的信封拆包，直接按返回类型反序列化。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public interface DemoApi extends BaseApiService {

    /** 某用户的仓库列表 */
    @GET("users/{user}/repos")
    Observable<List<RepoBean>> listRepos(@Path("user") String user);

    /** 搜索仓库（分页页使用） */
    @GET("search/repositories")
    Observable<SearchResultBean> searchRepos(@Query("q") String keyword,
                                             @Query("page") int page,
                                             @Query("per_page") int pageSize);
}
