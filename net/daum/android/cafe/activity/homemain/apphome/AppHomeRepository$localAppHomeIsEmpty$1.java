package net.daum.android.cafe.activity.homemain.apphome;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository", f = "AppHomeRepository.kt", i = {}, l = {130}, m = "localAppHomeIsEmpty", n = {}, s = {})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class AppHomeRepository.localAppHomeIsEmpty.1 extends ContinuationImpl {
    int label;
    Object result;

    public AppHomeRepository.localAppHomeIsEmpty.1(AppHomeRepository appHomeRepository0, kotlin.coroutines.d d0) {
        AppHomeRepository.this = appHomeRepository0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return AppHomeRepository.access$localAppHomeIsEmpty(AppHomeRepository.this, this);
    }
}

