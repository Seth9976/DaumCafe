package kotlinx.coroutines.rx2;

import O7.d;
import U7.p;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import v7.C;

@d(c = "kotlinx.coroutines.rx2.RxConvertKt$asObservable$1$job$1", f = "RxConvert.kt", i = {0}, l = {110}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class RxConvertKt.asObservable.1.job.1 extends SuspendLambda implements p {
    final C $emitter;
    final h $this_asObservable;
    private Object L$0;
    int label;

    public RxConvertKt.asObservable.1.job.1(h h0, C c0, kotlin.coroutines.d d0) {
        this.$this_asObservable = h0;
        this.$emitter = c0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new RxConvertKt.asObservable.1.job.1(this.$this_asObservable, this.$emitter, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RxConvertKt.asObservable.1.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Throwable throwable1;
        V v1;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                try {
                    i i0 = new i(this.$emitter);
                    this.L$0 = v0;
                    this.label = 1;
                    if(this.$this_asObservable.collect(i0, this) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    v1 = v0;
                    throwable1 = throwable0;
                    break;
                }
                v1 = v0;
                goto label_19;
            }
            case 1: {
                v1 = (V)this.L$0;
                try {
                    r.throwOnFailure(object0);
                label_19:
                    this.$emitter.onComplete();
                    return L.INSTANCE;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(throwable1 instanceof CancellationException) {
            this.$emitter.onComplete();
        }
        else if(!this.$emitter.tryOnError(throwable1)) {
            g.handleUndeliverableException(throwable1, v1.getCoroutineContext());
            return L.INSTANCE;
        }
        return L.INSTANCE;
    }
}

