package androidx.compose.foundation.text.input.internal.selection;

import O.j;
import U7.p;
import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.l;

public final class TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2 implements i {
    public final TextFieldMagnifierNodeImpl28 b;
    public final V c;

    public TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2(TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280, V v0) {
        super();
        this.b = textFieldMagnifierNodeImpl280;
        this.c = v0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit-3MmeM6k(((O.i)object0).unbox-impl(), d0);
    }

    public final Object emit-3MmeM6k(long v, d d0) {
        TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl280 = this.b;
        if(j.isSpecified-k-4lQ0M(((O.i)TextFieldMagnifierNodeImpl28.access$getAnimatable$p(textFieldMagnifierNodeImpl280).getValue()).unbox-impl()) && j.isSpecified-k-4lQ0M(v) && O.i.getY-impl(((O.i)TextFieldMagnifierNodeImpl28.access$getAnimatable$p(textFieldMagnifierNodeImpl280).getValue()).unbox-impl()) != O.i.getY-impl(v)) {
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2.1 textFieldMagnifierNodeImpl28$restartAnimationJob$1$2$10 = new p(v, null) {
                final long $targetValue;
                int label;

                {
                    TextFieldMagnifierNodeImpl28.this = textFieldMagnifierNodeImpl280;
                    this.$targetValue = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2.1(TextFieldMagnifierNodeImpl28.this, this.$targetValue, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28.restartAnimationJob.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            O.i i0 = O.i.box-impl(this.$targetValue);
                            this.label = 1;
                            return Animatable.animateTo$default(TextFieldMagnifierNodeImpl28.access$getAnimatable$p(TextFieldMagnifierNodeImpl28.this), i0, SelectionMagnifierKt.getMagnifierSpringSpec(), null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
            };
            l.launch$default(this.c, null, null, textFieldMagnifierNodeImpl28$restartAnimationJob$1$2$10, 3, null);
            return L.INSTANCE;
        }
        Object object0 = TextFieldMagnifierNodeImpl28.access$getAnimatable$p(textFieldMagnifierNodeImpl280).snapTo(O.i.box-impl(v), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

