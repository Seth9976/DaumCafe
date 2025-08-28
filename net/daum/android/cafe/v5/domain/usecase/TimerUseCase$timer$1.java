package net.daum.android.cafe.v5.domain.usecase;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.DelayKt;

@d(c = "net.daum.android.cafe.v5.domain.usecase.TimerUseCase$timer$1", f = "TimerUseCase.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class TimerUseCase.timer.1 extends SuspendLambda implements p {
    int label;

    public TimerUseCase.timer.1(TimerUseCase timerUseCase0, kotlin.coroutines.d d0) {
        TimerUseCase.this = timerUseCase0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new TimerUseCase.timer.1(TimerUseCase.this, d0);
    }

    public final Object invoke(long v, kotlin.coroutines.d d0) {
        return ((TimerUseCase.timer.1)this.create(v, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).longValue(), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                long v = TimerUseCase.access$getDelayTimeMillis(TimerUseCase.this);
                this.label = 1;
                return DelayKt.delay(v, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

