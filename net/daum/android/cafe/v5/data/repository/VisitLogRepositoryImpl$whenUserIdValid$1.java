package net.daum.android.cafe.v5.data.repository;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl", f = "VisitLogRepository.kt", i = {0, 1, 1, 1, 1, 1}, l = {93, 97}, m = "whenUserIdValid", n = {"doNext", "doNext", "it", "it", "$i$a$-let-VisitLogRepositoryImpl$whenUserIdValid$2", "$i$a$-let-VisitLogRepositoryImpl$whenUserIdValid$2$1"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class VisitLogRepositoryImpl.whenUserIdValid.1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    Object result;

    public VisitLogRepositoryImpl.whenUserIdValid.1(VisitLogRepositoryImpl visitLogRepositoryImpl0, kotlin.coroutines.d d0) {
        VisitLogRepositoryImpl.this = visitLogRepositoryImpl0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return VisitLogRepositoryImpl.access$whenUserIdValid(VisitLogRepositoryImpl.this, null, this);
    }
}

