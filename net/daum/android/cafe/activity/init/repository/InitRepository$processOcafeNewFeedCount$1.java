package net.daum.android.cafe.activity.init.repository;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.init.repository.InitRepository", f = "InitRepository.kt", i = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {60, 62, 66, 69}, m = "processOcafeNewFeedCount", n = {"firstToken", "invalidToken", "firstToken", "$this$processOcafeNewFeedCount_u24lambda_u245", "invalidToken", "$i$a$-runCatching-InitRepository$processOcafeNewFeedCount$2", "firstToken", "it", "invalidToken", "$i$a$-onSuccess-InitRepository$processOcafeNewFeedCount$3"}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0", "I$0", "L$0", "L$2", "Z$0", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class InitRepository.processOcafeNewFeedCount.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    Object result;

    public InitRepository.processOcafeNewFeedCount.1(InitRepository initRepository0, kotlin.coroutines.d d0) {
        InitRepository.this = initRepository0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return InitRepository.access$processOcafeNewFeedCount(InitRepository.this, this);
    }
}

