package androidx.compose.foundation.text.input.internal;

import O7.d;
import U7.p;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.runtime.N1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

@d(c = "androidx.compose.foundation.text.input.internal.CursorAnchorInfoController$startOrStopMonitoring$1", f = "CursorAnchorInfoController.android.kt", i = {}, l = {0x9B}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class CursorAnchorInfoController.startOrStopMonitoring.1 extends SuspendLambda implements p {
    int label;

    public CursorAnchorInfoController.startOrStopMonitoring.1(C c0, kotlin.coroutines.d d0) {
        C.this = c0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new CursorAnchorInfoController.startOrStopMonitoring.1(C.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((CursorAnchorInfoController.startOrStopMonitoring.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                h h0 = j.filterNotNull(j.drop(N1.snapshotFlow(new U7.a() {
                    {
                        C.this = c0;
                        super(0);
                    }

                    public final CursorAnchorInfo invoke() {
                        return C.this.a();
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                }), 1));
                B b0 = new B(C.this);
                this.label = 1;
                return h0.collect(b0, this) == object1 ? object1 : L.INSTANCE;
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

