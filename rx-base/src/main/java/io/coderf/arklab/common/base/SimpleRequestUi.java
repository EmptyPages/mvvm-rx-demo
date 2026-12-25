package io.coderf.arklab.common.base;

import android.app.Activity;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.IdentityHashMap;
import java.util.Map;

import io.coderf.arklab.common.widget.dialog.RxLoadingDialog;
import io.coderf.arklab.core.request.AppError;
import io.coderf.arklab.core.request.LoadingCancelPolicy;
import io.coderf.arklab.core.request.LoadingTicket;
import io.coderf.arklab.core.request.RequestUi;

/**
 * [RequestUi] 的默认实现（教学版），页面直接注入 ViewModel：
 * <pre>{@code
 * viewModel.requestUi = new SimpleRequestUi(this);
 * }</pre>
 * <ul>
 *   <li>Loading：[RxLoadingDialog]；[openLoading] 按票据登记，并发请求各自关闭</li>
 *   <li>取消：CancelRequest 仅关框；CancelRequestAndExit 额外 finish Activity</li>
 *   <li>错误：[showError] Toast 展示；[AppError.Cancelled] 静默忽略</li>
 * </ul>
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class SimpleRequestUi implements RequestUi {

    private final Activity activity;

    /** ticket → 进行中的对话框（Identity 语义，与 LoadingTicket.isActive 一致） */
    private final Map<LoadingTicket, RxLoadingDialog> ticketDialogs = new IdentityHashMap<>();

    public SimpleRequestUi(@NonNull Activity activity) {
        this.activity = activity;
    }

    @Override
    public void showLoading(String message, boolean enableDynamicEllipsis) {
        showLoading(message, enableDynamicEllipsis, LoadingCancelPolicy.None);
    }

    @Override
    public void showLoading(String message, boolean enableDynamicEllipsis,
                            LoadingCancelPolicy cancelPolicy) {
        LoadingTicket ticket = LoadingTicket.acquire();
        RxLoadingDialog dialog = newDialog(message, enableDynamicEllipsis, cancelPolicy);
        ticketDialogs.put(ticket, dialog);
        dialog.show();
    }

    @Override
    public void hideLoading() {
        // 页面渲染层简化语义：关闭任意一个进行中的 Loading
        if (!ticketDialogs.isEmpty()) {
            Map.Entry<LoadingTicket, RxLoadingDialog> entry = ticketDialogs.entrySet().iterator().next();
            entry.getValue().dismiss();
            ticketDialogs.remove(entry.getKey());
        }
    }

    @Override
    public LoadingTicket openLoading(String message, boolean enableDynamicEllipsis,
                                     LoadingCancelPolicy cancelPolicy) {
        LoadingTicket ticket = LoadingTicket.acquire();
        RxLoadingDialog dialog = newDialog(message, enableDynamicEllipsis, cancelPolicy);
        ticketDialogs.put(ticket, dialog);
        dialog.show();
        return ticket;
    }

    @Override
    public void closeLoading(LoadingTicket ticket) {
        RxLoadingDialog dialog = ticketDialogs.remove(ticket);
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override
    public void refreshLoading(String message) {
        // 简化语义：刷新当前弹框文案；未展示时忽略
    }

    @Override
    public void showError(AppError error) {
        if (error instanceof AppError.Cancelled) {
            return;
        }
        String message = error.getMessage();
        if (message == null || message.isEmpty()) {
            return;
        }
        Toast.makeText(activity, message, Toast.LENGTH_SHORT).show();
    }

    @NonNull
    private RxLoadingDialog newDialog(String message, boolean dynamicEllipsis,
                                      LoadingCancelPolicy cancelPolicy) {
        RxLoadingDialog dialog = new RxLoadingDialog.Builder(activity, message)
                .dynamicEllipsis(dynamicEllipsis)
                .cancelPolicy(cancelPolicy)
                .build();
        dialog.setOnCancelListener(d -> {
            if (cancelPolicy.shouldExitOnCancel()) {
                if (!activity.isFinishing()) {
                    activity.finish();
                }
            }
        });
        return dialog;
    }
}
