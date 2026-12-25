package io.coderf.arklab.common.base

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import io.coderf.arklab.core.bean.RequestOptions
import io.coderf.arklab.core.request.AppError
import io.coderf.arklab.core.request.LoadingTicket
import io.coderf.arklab.core.request.NoOpRequestUi
import io.coderf.arklab.core.request.RequestErrorMapper
import io.coderf.arklab.core.request.RequestUi
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Flowable
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.core.Single
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.disposables.Disposable
import io.reactivex.rxjava3.schedulers.Schedulers

/**
 * Rx 轨 ViewModel 基类（本项目主线）。
 *
 * 用法：
 * 1. ViewModel 继承本类，构造注入 [Application]；
 * 2. 页面在拿到 ViewModel 后注入 [requestUi]（例如 [SimpleRequestUi]）；
 * 3. 用 [subscribeRequest] 三个重载发起请求：
 *    自动 subscribeOn(io) / observeOn(主线程)，按 [RequestOptions] 弹 Loading，
 *    失败时经 RequestUi 展示错误（Cancelled 静默）。
 *
 * 所有订阅统一登记在内部 CompositeDisposable，[onCleared] 时自动清理。
 *
 * @param application Application
 *
 * @author fz
 * @version 1.0
 * @since 1.2.0
 */
open class BaseRxViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val rxDisposables = CompositeDisposable()

    /**
     * 请求 UI 回调。页面侧注入（例如 [SimpleRequestUi]）；
     * 未注入时为 [NoOpRequestUi]，不弹 Loading / Toast，适合后台任务与无 UI 场景。
     */
    var requestUi: RequestUi = NoOpRequestUi

    override fun onCleared() {
        rxDisposables.clear()
        super.onCleared()
    }

    /**
     * 订阅 [Observable]，自动线程切换 + Loading + 错误交付。
     *
     * @param source  业务 Observable
     * @param options Loading / Toast / 取消策略（见 [RequestOptions] 工厂）
     * @param onNext  成功回调（主线程）
     */
    protected fun <T : Any> subscribeRequest(
        source: Observable<T>,
        options: RequestOptions = RequestOptions.defaults(),
        onNext: (T) -> Unit
    ): Disposable {
        val loadingTicket = openLoadingIfNeeded(options)
        val disposable = source
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doFinally { closeLoadingIfNeeded(loadingTicket) }
            .subscribe(
                { value -> onNext(value) },
                { throwable -> deliverRxError(throwable, options) }
            )
        rxDisposables.add(disposable)
        return disposable
    }

    /**
     * 订阅 [Single]，行为同 [subscribeRequest] Observable 版本。
     */
    protected fun <T : Any> subscribeRequest(
        source: Single<T>,
        options: RequestOptions = RequestOptions.defaults(),
        onSuccess: (T) -> Unit
    ): Disposable {
        val loadingTicket = openLoadingIfNeeded(options)
        val disposable = source
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doFinally { closeLoadingIfNeeded(loadingTicket) }
            .subscribe(
                { value -> onSuccess(value) },
                { throwable -> deliverRxError(throwable, options) }
            )
        rxDisposables.add(disposable)
        return disposable
    }

    /**
     * 订阅 [Flowable]，行为同 [subscribeRequest] Observable 版本。
     */
    protected fun <T : Any> subscribeRequest(
        source: Flowable<T>,
        options: RequestOptions = RequestOptions.defaults(),
        onNext: (T) -> Unit
    ): Disposable {
        val loadingTicket = openLoadingIfNeeded(options)
        val disposable = source
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doFinally { closeLoadingIfNeeded(loadingTicket) }
            .subscribe(
                { value -> onNext(value) },
                { throwable -> deliverRxError(throwable, options) }
            )
        rxDisposables.add(disposable)
        return disposable
    }

    private fun openLoadingIfNeeded(options: RequestOptions): LoadingTicket {
        if (!options.showLoading) {
            return LoadingTicket.NONE
        }
        return requestUi.openLoading(
            options.loadingMessage,
            options.enableDynamicEllipsis,
            options.loadingCancelPolicy
        )
    }

    private fun closeLoadingIfNeeded(ticket: LoadingTicket) {
        if (ticket.isActive) {
            requestUi.closeLoading(ticket)
        }
    }

    private fun deliverRxError(throwable: Throwable, options: RequestOptions) {
        val error = RequestErrorMapper.toAppError(throwable)
        if (options.deliverErrorToUi && error !is AppError.Cancelled) {
            requestUi.showError(
                RequestErrorMapper.applyToastPolicy(error, options)
            )
        }
    }
}
