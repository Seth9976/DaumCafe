package net.daum.android.cafe.v5.data.local;

import O7.d;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

@d(c = "net.daum.android.cafe.v5.data.local.CafeDataStore$getUserDataValueFlow$$inlined$flatMapLatest$1", f = "CafeDataStore.kt", i = {0, 0}, l = {0xBD}, m = "invokeSuspend", n = {"$this$transformLatest", "it"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\u008A@¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "kotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
public final class CafeDataStore.getUserDataValueFlow..inlined.flatMapLatest.1 extends SuspendLambda implements q {
    private Object L$0;
    Object L$1;
    int label;

    public CafeDataStore.getUserDataValueFlow..inlined.flatMapLatest.1(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((i)object0), object1, ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(i i0, Object object0, kotlin.coroutines.d d0) {
        CafeDataStore.getUserDataValueFlow..inlined.flatMapLatest.1 cafeDataStore$getUserDataValueFlow$$inlined$flatMapLatest$10 = new CafeDataStore.getUserDataValueFlow..inlined.flatMapLatest.1(d0);
        cafeDataStore$getUserDataValueFlow$$inlined$flatMapLatest$10.L$0 = i0;
        cafeDataStore$getUserDataValueFlow$$inlined$flatMapLatest$10.L$1 = object0;
        return cafeDataStore$getUserDataValueFlow$$inlined$flatMapLatest$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = (i)this.L$0;
                Object object2 = this.L$1;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                return j.emitAll(i0, ((h)object2), this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                i i1 = (i)this.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

