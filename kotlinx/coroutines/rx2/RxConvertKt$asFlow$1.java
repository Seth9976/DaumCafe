package kotlinx.coroutines.rx2;

import O7.d;
import U7.p;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import v7.F;

@d(c = "kotlinx.coroutines.rx2.RxConvertKt$asFlow$1", f = "RxConvert.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/channels/y;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/channels/y;)V"}, k = 3, mv = {1, 9, 0})
final class RxConvertKt.asFlow.1 extends SuspendLambda implements p {
    final F $this_asFlow;
    private Object L$0;
    int label;

    public RxConvertKt.asFlow.1(F f0, kotlin.coroutines.d d0) {
        this.$this_asFlow = f0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new RxConvertKt.asFlow.1(this.$this_asFlow, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((y)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(y y0, kotlin.coroutines.d d0) {
        return ((RxConvertKt.asFlow.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                y y0 = (y)this.L$0;
                AtomicReference atomicReference0 = new AtomicReference();
                h h0 = new h(atomicReference0, y0);
                this.$this_asFlow.subscribe(h0);
                kotlinx.coroutines.rx2.RxConvertKt.asFlow.1.1 rxConvertKt$asFlow$1$10 = new U7.a() {
                    final AtomicReference $disposableRef;

                    {
                        this.$disposableRef = atomicReference0;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        b b0 = (b)this.$disposableRef.getAndSet(c.disposed());
                        if(b0 != null) {
                            b0.dispose();
                        }
                    }
                };
                this.label = 1;
                return ProduceKt.awaitClose(y0, rxConvertKt$asFlow$1$10, this) == object1 ? object1 : L.INSTANCE;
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

