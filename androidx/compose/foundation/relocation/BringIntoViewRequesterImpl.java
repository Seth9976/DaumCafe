package androidx.compose.foundation.relocation;

import O.l;
import androidx.compose.runtime.collection.e;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public final class BringIntoViewRequesterImpl implements b {
    public final e a;

    public BringIntoViewRequesterImpl() {
        super();
        this.a = new e(new f[16], 0);
    }

    @Override  // androidx.compose.foundation.relocation.b
    public Object bringIntoView(l l0, d d0) {
        Object[] arr_object;
        int v2;
        l l1;
        int v1;
        androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.bringIntoView.1 bringIntoViewRequesterImpl$bringIntoView$10;
        if(d0 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.bringIntoView.1) {
            bringIntoViewRequesterImpl$bringIntoView$10 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl.bringIntoView.1)d0;
            int v = bringIntoViewRequesterImpl$bringIntoView$10.label;
            if((v & 0x80000000) == 0) {
                bringIntoViewRequesterImpl$bringIntoView$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        BringIntoViewRequesterImpl.this = bringIntoViewRequesterImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return BringIntoViewRequesterImpl.this.bringIntoView(null, this);
                    }
                };
            }
            else {
                bringIntoViewRequesterImpl$bringIntoView$10.label = v ^ 0x80000000;
            }
        }
        else {
            bringIntoViewRequesterImpl$bringIntoView$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    BringIntoViewRequesterImpl.this = bringIntoViewRequesterImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return BringIntoViewRequesterImpl.this.bringIntoView(null, this);
                }
            };
        }
        Object object0 = bringIntoViewRequesterImpl$bringIntoView$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(bringIntoViewRequesterImpl$bringIntoView$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                e e0 = this.a;
                v1 = e0.getSize();
                if(v1 <= 0) {
                    return L.INSTANCE;
                }
                l1 = l0;
                v2 = 0;
                arr_object = e0.getContent();
                goto label_30;
            }
            case 1: {
                v2 = bringIntoViewRequesterImpl$bringIntoView$10.I$1;
                v1 = bringIntoViewRequesterImpl$bringIntoView$10.I$0;
                arr_object = (Object[])bringIntoViewRequesterImpl$bringIntoView$10.L$1;
                l l2 = (l)bringIntoViewRequesterImpl$bringIntoView$10.L$0;
                r.throwOnFailure(object0);
                l1 = l2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            ++v2;
            if(v2 >= v1) {
                return L.INSTANCE;
            }
        label_30:
            bringIntoViewRequesterImpl$bringIntoView$10.L$0 = l1;
            bringIntoViewRequesterImpl$bringIntoView$10.L$1 = arr_object;
            bringIntoViewRequesterImpl$bringIntoView$10.I$0 = v1;
            bringIntoViewRequesterImpl$bringIntoView$10.I$1 = v2;
            bringIntoViewRequesterImpl$bringIntoView$10.label = 1;
        }
        while(k.scrollIntoView(((f)arr_object[v2]), l1, bringIntoViewRequesterImpl$bringIntoView$10) != object1);
        return object1;
    }

    public final e getModifiers() {
        return this.a;
    }
}

