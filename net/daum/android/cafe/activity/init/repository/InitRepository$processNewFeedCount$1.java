package net.daum.android.cafe.activity.init.repository;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.init.repository.InitRepository", f = "InitRepository.kt", i = {1, 1, 2, 2}, l = {50, 52, 54}, m = "processNewFeedCount", n = {"$this$processNewFeedCount_u24lambda_u243", "$i$a$-runCatching-InitRepository$processNewFeedCount$2", "it", "$i$a$-onSuccess-InitRepository$processNewFeedCount$3"}, s = {"L$0", "I$0", "L$1", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class InitRepository.processNewFeedCount.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public InitRepository.processNewFeedCount.1(InitRepository initRepository0, kotlin.coroutines.d d0) {
        InitRepository.this = initRepository0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return InitRepository.access$processNewFeedCount(InitRepository.this, this);
    }
}

