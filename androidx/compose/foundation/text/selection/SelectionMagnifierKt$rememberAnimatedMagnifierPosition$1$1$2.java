package androidx.compose.foundation.text.selection;

import O.j;
import U7.p;
import androidx.compose.animation.core.Animatable;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.l;

public final class SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2 implements i {
    public final Animatable b;
    public final V c;

    public SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2(Animatable animatable0, V v0) {
        super();
        this.b = animatable0;
        this.c = v0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit-3MmeM6k(((O.i)object0).unbox-impl(), d0);
    }

    public final Object emit-3MmeM6k(long v, d d0) {
        Animatable animatable0 = this.b;
        if(j.isSpecified-k-4lQ0M(((O.i)animatable0.getValue()).unbox-impl()) && j.isSpecified-k-4lQ0M(v) && O.i.getY-impl(((O.i)animatable0.getValue()).unbox-impl()) != O.i.getY-impl(v)) {
            androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2.1 selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$10 = new p(v, null) {
                final Animatable $animatable;
                final long $targetValue;
                int label;

                {
                    this.$animatable = animatable0;
                    this.$targetValue = v;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2.1(this.$animatable, this.$targetValue, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            O.i i0 = O.i.box-impl(this.$targetValue);
                            this.label = 1;
                            return Animatable.animateTo$default(this.$animatable, i0, SelectionMagnifierKt.getMagnifierSpringSpec(), null, null, this, 12, null) == object1 ? object1 : L.INSTANCE;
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
            l.launch$default(this.c, null, null, selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$10, 3, null);
            return L.INSTANCE;
        }
        Object object0 = animatable0.snapTo(O.i.box-impl(v), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

