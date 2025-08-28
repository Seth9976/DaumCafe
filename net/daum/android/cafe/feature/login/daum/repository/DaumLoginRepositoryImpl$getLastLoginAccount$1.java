package net.daum.android.cafe.feature.login.daum.repository;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl", f = "DaumLoginRepositoryImpl.kt", i = {}, l = {53}, m = "getLastLoginAccount", n = {}, s = {})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class DaumLoginRepositoryImpl.getLastLoginAccount.1 extends ContinuationImpl {
    int label;
    Object result;

    public DaumLoginRepositoryImpl.getLastLoginAccount.1(DaumLoginRepositoryImpl daumLoginRepositoryImpl0, kotlin.coroutines.d d0) {
        DaumLoginRepositoryImpl.this = daumLoginRepositoryImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return DaumLoginRepositoryImpl.access$getLastLoginAccount(DaumLoginRepositoryImpl.this, this);
    }
}

