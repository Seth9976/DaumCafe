package androidx.compose.foundation.text.input.internal;

import O.l;
import O7.d;
import U7.p;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.relocation.BringIntoViewRequesterImpl;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", f = "TextFieldCoreModifier.kt", i = {}, l = {0x1C0, 451}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class TextFieldCoreModifierNode.updateScrollState.1 extends SuspendLambda implements p {
    final float $offsetDifference;
    final l $rawCursorRect;
    int label;

    public TextFieldCoreModifierNode.updateScrollState.1(n0 n00, float f, l l0, kotlin.coroutines.d d0) {
        n0.this = n00;
        this.$offsetDifference = f;
        this.$rawCursorRect = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new TextFieldCoreModifierNode.updateScrollState.1(n0.this, this.$offsetDifference, this.$rawCursorRect, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((TextFieldCoreModifierNode.updateScrollState.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                if(ScrollExtensionsKt.scrollBy(n0.access$getScrollState$p(n0.this), m0.access$roundToNext(this.$offsetDifference), this) == object1) {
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
        this.label = 2;
        return ((BringIntoViewRequesterImpl)n0.access$getTextLayoutState$p(n0.this).getBringIntoViewRequester()).bringIntoView(this.$rawCursorRect, this) == object1 ? object1 : L.INSTANCE;
    }
}

