package kotlinx.coroutines.rx2;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.y;

@d(c = "kotlinx.coroutines.rx2.RxConvertKt$asObservable$2", f = "RxConvert.kt", i = {0, 1}, l = {0x90, 0x91}, m = "invokeSuspend", n = {"$this$rxObservable", "$this$rxObservable"}, s = {"L$0", "L$0"})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/channels/y;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/channels/y;)V"}, k = 3, mv = {1, 9, 0})
final class RxConvertKt.asObservable.2 extends SuspendLambda implements p {
    final A $this_asObservable;
    private Object L$0;
    Object L$1;
    int label;

    public RxConvertKt.asObservable.2(A a0, kotlin.coroutines.d d0) {
        this.$this_asObservable = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new RxConvertKt.asObservable.2(this.$this_asObservable, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((y)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(y y0, kotlin.coroutines.d d0) {
        return ((RxConvertKt.asObservable.2)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        y y1;
        m m1;
        m m0;
        y y0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                y0 = (y)this.L$0;
                m0 = this.$this_asObservable.iterator();
                goto label_15;
            }
            case 1: {
                m1 = (m)this.L$1;
                y1 = (y)this.L$0;
                r.throwOnFailure(object0);
                goto label_24;
            }
            case 2: {
                m0 = (m)this.L$1;
                y1 = (y)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            y0 = y1;
        label_15:
            this.L$0 = y0;
            this.L$1 = m0;
            this.label = 1;
            m1 = (g)m0;
            Object object2 = ((g)m1).hasNext(this);
            if(object2 == object1) {
                return object1;
            }
            y1 = y0;
            object0 = object2;
        label_24:
            if(!((Boolean)object0).booleanValue()) {
                break;
            }
            m0 = (g)m1;
            Object object3 = ((g)m0).next();
            this.L$0 = y1;
            this.L$1 = m0;
            this.label = 2;
            if(y1.send(object3, this) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }
}

