package androidx.compose.foundation;

import O.i;
import O7.d;
import U7.q;
import androidx.compose.foundation.gestures.H;
import androidx.compose.foundation.interaction.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.W;

@d(c = "androidx.compose.foundation.ClickableNode$clickPointerInput$2", f = "Clickable.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/H;", "LO/i;", "offset", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/foundation/gestures/H;LO/i;)V"}, k = 3, mv = {1, 8, 0})
final class ClickableNode.clickPointerInput.2 extends SuspendLambda implements q {
    long J$0;
    private Object L$0;
    int label;

    public ClickableNode.clickPointerInput.2(u u0, kotlin.coroutines.d d0) {
        u.this = u0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke-d-4ec7I(((H)object0), ((i)object1).unbox-impl(), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke-d-4ec7I(H h0, long v, kotlin.coroutines.d d0) {
        ClickableNode.clickPointerInput.2 clickableNode$clickPointerInput$20 = new ClickableNode.clickPointerInput.2(u.this, d0);
        clickableNode$clickPointerInput$20.L$0 = h0;
        clickableNode$clickPointerInput$20.J$0 = v;
        return clickableNode$clickPointerInput$20.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                H h0 = (H)this.L$0;
                long v = this.J$0;
                u u0 = u.this;
                if(u0.u) {
                    this.label = 1;
                    o o0 = u0.q;
                    if(o0 == null) {
                        object2 = L.INSTANCE;
                    }
                    else {
                        object2 = W.coroutineScope(new AbstractClickableNode.handlePressInteraction.2.1(h0, v, o0, u0, null), this);
                        if(object2 != a.getCOROUTINE_SUSPENDED()) {
                            object2 = L.INSTANCE;
                        }
                    }
                    if(object2 == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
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

