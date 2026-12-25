package io.coderf.arklab.common.utils.log;

import android.util.Log;

/**
 * 极简日志工具（教学版）：委托 {@link android.util.Log}。
 * <p>
 * 保留旧栈常用方法签名（logger / v / d / i / w / e / json / xml），
 * Rx 轨存量代码（如 PagingSource、ApiRetrofit）无需改动 import 即可使用。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public final class LogUtil {

    private static String sTag = "RxDemo";

    private LogUtil() {
    }

    /** 可选初始化：设置全局 TAG。 */
    public static void init() {
        init(false, 0, 0, "RxDemo");
    }

    /** 兼容旧签名；本教学版仅使用 globalTag。 */
    public static void init(boolean showThreadInfo, int methodCount, int methodOffset, String globalTag) {
        sTag = (globalTag == null || globalTag.isEmpty()) ? "RxDemo" : globalTag;
    }

    public static void loggerV(String tag, String str) {
        v(tag, str);
    }

    public static void v(String tag, String str) {
        Log.v(tag, String.valueOf(str));
    }

    public static void loggerD(String tag, String str) {
        d(tag, str);
    }

    public static void d(String tag, String str) {
        Log.d(tag, String.valueOf(str));
    }

    public static void logger(String tag, String str) {
        Log.d(tag, String.valueOf(str));
    }

    public static void show(String tag, String str) {
        Log.d(tag, String.valueOf(str));
    }

    public static void loggerI(String tag, String str) {
        i(tag, str);
    }

    public static void i(String tag, String str) {
        Log.i(tag, String.valueOf(str));
    }

    public static void loggerW(String tag, String msg) {
        w(tag, msg);
    }

    public static void w(String tag, String msg) {
        Log.w(tag, String.valueOf(msg));
    }

    public static void loggerW(String tag, String msg, Throwable throwable) {
        w(tag, msg, throwable);
    }

    public static void w(String tag, String msg, Throwable throwable) {
        Log.w(tag, msg, throwable);
    }

    public static void e(String tag, String error) {
        Log.e(tag, String.valueOf(error));
    }

    public static void loggerE(String tag, String error) {
        e(tag, error);
    }

    public static void e(Throwable exception) {
        Log.e(sTag, "throwable", exception);
    }

    public static void loggerE(String tag, String msg, Throwable throwable) {
        Log.e(tag, msg, throwable);
    }

    public static void e(String tag, String msg, Throwable throwable) {
        Log.e(tag, msg, throwable);
    }

    public static void json(String json) {
        json(sTag, json);
    }

    public static void json(String tag, String json) {
        Log.d(tag, String.valueOf(json));
    }

    public static void xml(String xml) {
        xml(sTag, xml);
    }

    public static void xml(String tag, String xml) {
        Log.d(tag, String.valueOf(xml));
    }
}
