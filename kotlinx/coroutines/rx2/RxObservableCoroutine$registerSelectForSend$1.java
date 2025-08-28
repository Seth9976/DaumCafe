package kotlinx.coroutines.rx2;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.selects.n;

@d(c = "kotlinx.coroutines.rx2.RxObservableCoroutine$registerSelectForSend$1", f = "RxObservable.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class RxObservableCoroutine.registerSelectForSend.1 extends SuspendLambda implements p {
    final n $select;
    int label;

    public RxObservableCoroutine.registerSelectForSend.1(RxObservableCoroutine rxObservableCoroutine0, n n0, kotlin.coroutines.d d0) {
        RxObservableCoroutine.this = rxObservableCoroutine0;
        this.$select = n0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new RxObservableCoroutine.registerSelectForSend.1(RxObservableCoroutine.this, this.$select, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((RxObservableCoroutine.registerSelectForSend.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                if(kotlinx.coroutines.sync.a.lock$default(RxObservableCoroutine.access$getMutex$p(RxObservableCoroutine.this), null, this, 1, null) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = L.INSTANCE;
        if(!this.$select.trySelect(RxObservableCoroutine.this, object2)) {
            kotlinx.coroutines.sync.a.unlock$default(RxObservableCoroutine.access$getMutex$p(RxObservableCoroutine.this), null, 1, null);
        }
        return object2;
    }
}

