package androidx.compose.foundation.text.input.internal.selection;

import O.i;
import O7.d;
import U7.p;
import androidx.compose.runtime.N1;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;

@d(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", f = "AndroidTextFieldMagnifier.android.kt", i = {}, l = {0x86}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 8, 0})
final class TextFieldMagnifierNodeImpl28.restartAnimationJob.1 extends SuspendLambda implements p {
    private Object L$0;
    int label;

    public TextFieldMagnifierNodeImpl28.restartAnimationJob.1(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280, kotlin.coroutines.d d0) {
        TextFieldMagnifierNodeImpl28.this = textFieldMagnifierNodeImpl280;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TextFieldMagnifierNodeImpl28.restartAnimationJob.1(TextFieldMagnifierNodeImpl28.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((TextFieldMagnifierNodeImpl28.restartAnimationJob.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                h h0 = N1.snapshotFlow(new U7.a() {
                    {
                        TextFieldMagnifierNodeImpl28.this = textFieldMagnifierNodeImpl280;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return i.box-impl(this.invoke-F1C5BW0());
                    }

                    public final long invoke-F1C5BW0() {
                        return TextFieldMagnifierNodeImpl28.access$getVisible$p(TextFieldMagnifierNodeImpl28.this) || TextFieldMagnifierNodeImpl28.access$getTextFieldSelectionState$p(TextFieldMagnifierNodeImpl28.this).getDirectDragGestureInitiator() == TextFieldSelectionState.InputType.Touch ? g.calculateSelectionMagnifierCenterAndroid-hUlJWOE(TextFieldMagnifierNodeImpl28.access$getTextFieldState$p(TextFieldMagnifierNodeImpl28.this), TextFieldMagnifierNodeImpl28.access$getTextFieldSelectionState$p(TextFieldMagnifierNodeImpl28.this), TextFieldMagnifierNodeImpl28.access$getTextLayoutState$p(TextFieldMagnifierNodeImpl28.this), TextFieldMagnifierNodeImpl28.access$getMagnifierSize-YbymL2g(TextFieldMagnifierNodeImpl28.this)) : i.Companion.getUnspecified-F1C5BW0();
                    }
                });
                TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2 textFieldMagnifierNodeImpl28$restartAnimationJob$1$20 = new TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2(TextFieldMagnifierNodeImpl28.this, v0);
                this.label = 1;
                return h0.collect(textFieldMagnifierNodeImpl28$restartAnimationJob$1$20, this) == object1 ? object1 : L.INSTANCE;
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

