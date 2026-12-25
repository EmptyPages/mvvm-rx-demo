package io.coderf.arklab.demo.network;

import android.content.Context;

import java.util.List;

import io.coderf.arklab.common.api.ApiRetrofit;
import io.coderf.arklab.common.repository.RepositoryImpl;
import io.reactivex.rxjava3.core.Observable;

/**
 * 网络演示仓库：基于 ApiRetrofit 创建 DemoApi。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class NetworkRepository extends RepositoryImpl<DemoApi> {

    private static final String BASE_URL = "https://api.github.com";

    private final DemoApi api;

    public NetworkRepository(Context context) {
        ApiRetrofit retrofit = new ApiRetrofit.Builder(context.getApplicationContext())
                .setBaseUrl(BASE_URL)
                // GitHub 返回体没有框架约定的 code/msg/data 信封，跳过自动拆包
                .setJumpAutoParse(true)
                .addHeader("User-Agent", "mvvm-rx-demo")
                .builder();
        api = retrofit.getApiService(DemoApi.class);
        setApiService(api);
    }

    /** 拉取某用户的仓库列表 */
    public Observable<List<RepoBean>> listRepos(String user) {
        return api.listRepos(user);
    }
}
