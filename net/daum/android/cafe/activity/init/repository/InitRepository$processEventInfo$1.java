package net.daum.android.cafe.activity.init.repository;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.init.repository.InitRepository", f = "InitRepository.kt", i = {0, 0, 1, 1, 2, 2}, l = {42, 43, 45}, m = "processEventInfo", n = {"it", "$i$a$-onSuccess-InitRepository$processEventInfo$3", "it", "$i$a$-onSuccess-InitRepository$processEventInfo$3", "it", "$i$a$-onFailure-InitRepository$processEventInfo$4"}, s = {"L$1", "I$0", "L$1", "I$0", "L$1", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class InitRepository.processEventInfo.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public InitRepository.processEventInfo.1(InitRepository initRepository0, kotlin.coroutines.d d0) {
        InitRepository.this = initRepository0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return InitRepository.access$processEventInfo(InitRepository.this, this);
    }
}

