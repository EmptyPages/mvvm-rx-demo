package io.coderf.arklab.common.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.NonNull;

import io.coderf.arklab.base.R;
import io.coderf.arklab.core.request.LoadingCancelPolicy;

/**
 * 极简 Loading 对话框（教学版）。
 * <p>
 * 能力：文案展示、尾部动态省略号（[Builder.dynamicEllipsis]）、系统返回取消策略：
 * <ul>
 *   <li>[LoadingCancelPolicy.None]：屏蔽返回键，点外侧不关闭</li>
 *   <li>[LoadingCancelPolicy.CancelRequest] / [CancelRequestAndExit]：返回键可取消，
 *       经 [setOnCancelListener] 回调；是否退出页面由外层决定</li>
 * </ul>
 * 点外侧始终不关闭，避免误触。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class RxLoadingDialog extends Dialog {

    private static final long ELLIPSIS_INTERVAL_MS = 500;

    private final String baseMessage;
    private final boolean dynamicEllipsis;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private int dotCount;

    private final Runnable ellipsisTask = new Runnable() {
        @Override
        public void run() {
            dotCount = (dotCount + 1) % 4;
            StringBuilder sb = new StringBuilder(baseMessage);
            for (int i = 0; i < dotCount; i++) {
                sb.append('.');
            }
            TextView tv = findViewById(R.id.tvLoadingMessage);
            if (tv != null) {
                tv.setText(sb.toString());
            }
            handler.postDelayed(this, ELLIPSIS_INTERVAL_MS);
        }
    };

    private RxLoadingDialog(@NonNull Context context,
                            @NonNull String message,
                            boolean dynamicEllipsis,
                            @NonNull LoadingCancelPolicy cancelPolicy) {
        super(context);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_rx_loading);
        setCanceledOnTouchOutside(false);
        this.baseMessage = message;
        this.dynamicEllipsis = dynamicEllipsis;
        TextView tv = findViewById(R.id.tvLoadingMessage);
        if (tv != null) {
            tv.setText(message);
        }
        setCancelable(cancelPolicy.isCancelable());
    }

    @Override
    public void show() {
        super.show();
        if (dynamicEllipsis) {
            handler.postDelayed(ellipsisTask, ELLIPSIS_INTERVAL_MS);
        }
    }

    @Override
    public void dismiss() {
        handler.removeCallbacks(ellipsisTask);
        super.dismiss();
    }

    /** 刷新文案（不重建省略号状态）。 */
    public void setMessage(@NonNull String message) {
        TextView tv = findViewById(R.id.tvLoadingMessage);
        if (tv != null) {
            tv.setText(message);
        }
    }

    /**
     * 构建器。
     */
    public static class Builder {
        private final Context context;
        private final String message;
        private boolean dynamicEllipsis = true;
        private LoadingCancelPolicy cancelPolicy = LoadingCancelPolicy.None;

        public Builder(@NonNull Context context, @NonNull String message) {
            this.context = context;
            this.message = message;
        }

        public Builder dynamicEllipsis(boolean dynamicEllipsis) {
            this.dynamicEllipsis = dynamicEllipsis;
            return this;
        }

        public Builder cancelPolicy(@NonNull LoadingCancelPolicy cancelPolicy) {
            this.cancelPolicy = cancelPolicy;
            return this;
        }

        public RxLoadingDialog build() {
            return new RxLoadingDialog(context, message, dynamicEllipsis, cancelPolicy);
        }
    }
}
