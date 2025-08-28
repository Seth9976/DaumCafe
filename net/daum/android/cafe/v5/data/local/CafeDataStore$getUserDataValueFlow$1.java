package net.daum.android.cafe.v5.data.local;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.extension.SuspendLazyKt.suspendLazy.1;
import net.daum.android.cafe.util.setting.UserDataStoreManager;

@d(c = "net.daum.android.cafe.v5.data.local.CafeDataStore$getUserDataValueFlow$1", f = "CafeDataStore.kt", i = {0, 1}, l = {0x6F, 0x70}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/flow/Flow;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeDataStore.getUserDataValueFlow.1 extends SuspendLambda implements p {
    final Object $defaultValue;
    final String $key;
    private Object L$0;
    int label;

    public CafeDataStore.getUserDataValueFlow.1(CafeDataStore cafeDataStore0, String s, Object object0, kotlin.coroutines.d d0) {
        CafeDataStore.this = cafeDataStore0;
        this.$key = s;
        this.$defaultValue = object0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new CafeDataStore.getUserDataValueFlow.1(CafeDataStore.this, this.$key, this.$defaultValue, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((CafeDataStore.getUserDataValueFlow.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i0 = (i)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.L$0 = i0;
                this.label = 1;
                if(((SuspendLazyKt.suspendLazy.1)CafeDataStore.access$getAwaitUserDataStoreReady$p(CafeDataStore.this)).invoke(this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        h h0 = UserDataStoreManager.INSTANCE.getValueFlow(this.$key, this.$defaultValue);
        this.L$0 = null;
        this.label = 2;
        return i0.emit(h0, this) == object1 ? object1 : L.INSTANCE;
    }
}

