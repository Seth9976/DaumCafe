package net.daum.android.cafe.v5.data.repository;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl", f = "VisitLogRepository.kt", i = {0}, l = {106}, m = "rescoreQuickIcon", n = {"param"}, s = {"L$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class VisitLogRepositoryImpl.rescoreQuickIcon.1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;

    public VisitLogRepositoryImpl.rescoreQuickIcon.1(VisitLogRepositoryImpl visitLogRepositoryImpl0, kotlin.coroutines.d d0) {
        VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return VisitLogRepositoryImpl.access$rescoreQuickIcon(VisitLogRepositoryImpl.this, null, this);
    }
}

