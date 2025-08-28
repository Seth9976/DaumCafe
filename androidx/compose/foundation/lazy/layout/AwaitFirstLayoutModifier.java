package androidx.compose.foundation.lazy.layout;

import O7.f;
import U7.l;
import U7.p;
import androidx.compose.ui.layout.A0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.o;
import kotlin.r;

public final class AwaitFirstLayoutModifier implements A0 {
    public static final int $stable;
    public boolean b;
    public o c;

    public AwaitFirstLayoutModifier() {
        super();
    }

    @Override  // androidx.compose.ui.layout.A0
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.A0
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.ui.layout.A0
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.A0
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.A0
    public void onGloballyPositioned(N n0) {
        if(!this.b) {
            this.b = true;
            o o0 = this.c;
            if(o0 != null) {
                o0.resumeWith(L.INSTANCE);
            }
            this.c = null;
        }
    }

    @Override  // androidx.compose.ui.layout.A0
    public w then(w w0) {
        return super.then(w0);
    }

    public final Object waitForFirstLayout(d d0) {
        d d1;
        androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier.waitForFirstLayout.1 awaitFirstLayoutModifier$waitForFirstLayout$10;
        if(d0 instanceof androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier.waitForFirstLayout.1) {
            awaitFirstLayoutModifier$waitForFirstLayout$10 = (androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier.waitForFirstLayout.1)d0;
            int v = awaitFirstLayoutModifier$waitForFirstLayout$10.label;
            if((v & 0x80000000) == 0) {
                awaitFirstLayoutModifier$waitForFirstLayout$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        AwaitFirstLayoutModifier.this = awaitFirstLayoutModifier0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AwaitFirstLayoutModifier.this.waitForFirstLayout(this);
                    }
                };
            }
            else {
                awaitFirstLayoutModifier$waitForFirstLayout$10.label = v ^ 0x80000000;
            }
        }
        else {
            awaitFirstLayoutModifier$waitForFirstLayout$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    AwaitFirstLayoutModifier.this = awaitFirstLayoutModifier0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AwaitFirstLayoutModifier.this.waitForFirstLayout(this);
                }
            };
        }
        Object object0 = awaitFirstLayoutModifier$waitForFirstLayout$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(awaitFirstLayoutModifier$waitForFirstLayout$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(!this.b) {
                    o o0 = this.c;
                    awaitFirstLayoutModifier$waitForFirstLayout$10.L$0 = this;
                    awaitFirstLayoutModifier$waitForFirstLayout$10.L$1 = o0;
                    awaitFirstLayoutModifier$waitForFirstLayout$10.label = 1;
                    o o1 = new o(IntrinsicsKt__IntrinsicsJvmKt.intercepted(awaitFirstLayoutModifier$waitForFirstLayout$10));
                    this.c = o1;
                    Object object2 = o1.getOrThrow();
                    if(object2 == a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(awaitFirstLayoutModifier$waitForFirstLayout$10);
                    }
                    if(object2 == object1) {
                        return object1;
                    }
                    d1 = o0;
                    goto label_31;
                }
                break;
            }
            case 1: {
                d1 = (d)awaitFirstLayoutModifier$waitForFirstLayout$10.L$1;
                AwaitFirstLayoutModifier awaitFirstLayoutModifier0 = (AwaitFirstLayoutModifier)awaitFirstLayoutModifier$waitForFirstLayout$10.L$0;
                r.throwOnFailure(object0);
            label_31:
                if(d1 != null) {
                    d1.resumeWith(L.INSTANCE);
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

