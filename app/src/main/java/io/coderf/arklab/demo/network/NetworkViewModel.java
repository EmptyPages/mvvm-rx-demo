package io.coderf.arklab.demo.network;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

import io.coderf.arklab.common.base.BaseRxViewModel;
import kotlin.Unit;
import io.coderf.arklab.core.bean.RequestOptions;

/**
 * 网络演示 ViewModel：subscribeRequest 自动完成
 * io 线程执行、主线程回调、Loading 弹框与错误 Toast。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class NetworkViewModel extends BaseRxViewModel {

    private final MutableLiveData<String> resultText = new MutableLiveData<>();
    private final NetworkRepository repository;

    public NetworkViewModel(@NonNull Application application) {
        super(application);
        repository = new NetworkRepository(application);
    }

    public LiveData<String> getResultText() {
        return resultText;
    }

    /** 成功路径：octocat 用户真实存在 */
    public void loadRepos() {
        resultText.setValue("请求中...");
        // Kotlin 参数 (T) -> Unit：Java lambda 需显式返回 Unit.INSTANCE
        subscribeRequest(repository.listRepos("octocat"),
                RequestOptions.defaults(),
                list -> {
                    onReposLoaded(list);
                    return Unit.INSTANCE;
                });
    }

    /** 失败路径：用户不存在 → HTTP 404 → 框架 Toast，onNext 不会触发 */
    public void loadReposFailure() {
        resultText.setValue("请求中（将返回 404）...");
        subscribeRequest(repository.listRepos("__no_such_user_for_demo__"),
                RequestOptions.defaults(),
                list -> {
                    onReposLoaded(list);
                    return Unit.INSTANCE;
                });
    }

    private void onReposLoaded(List<RepoBean> repos) {
        StringBuilder sb = new StringBuilder();
        sb.append("共 ").append(repos.size()).append(" 个仓库：\n\n");
        int count = 0;
        for (RepoBean repo : repos) {
            if (count >= 15) {
                sb.append("...\n");
                break;
            }
            sb.append("- ").append(repo.getFullName());
            int stars = repo.getStargazersCount();
            if (stars > 0) {
                sb.append("  ★").append(stars);
            }
            sb.append("\n");
            count++;
        }
        resultText.setValue(sb.toString());
    }
}
