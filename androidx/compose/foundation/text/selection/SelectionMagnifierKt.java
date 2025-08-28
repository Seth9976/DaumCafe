package androidx.compose.foundation.text.selection;

import O.i;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.j;
import androidx.compose.animation.core.l0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class SelectionMagnifierKt {
    public static final j a;
    public static final F0 b;
    public static final long c;
    public static final l0 d;

    static {
        SelectionMagnifierKt.a = new j(NaNf, NaNf);
        SelectionMagnifierKt.b = H0.TwoWayConverter(SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.1.INSTANCE, SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter.2.INSTANCE);
        long v = O.j.Offset(0.01f, 0.01f);
        SelectionMagnifierKt.c = v;
        SelectionMagnifierKt.d = new l0(0.0f, 0.0f, i.box-impl(v), 3, null);
    }

    public static final j access$getUnspecifiedAnimationVector2D$p() {
        return SelectionMagnifierKt.a;
    }

    public static final a2 access$rememberAnimatedMagnifierPosition(a a0, o o0, int v) {
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = N1.derivedStateOf(a0);
            ((s)o0).updateRememberedValue(object0);
        }
        Object object1 = ((s)o0).rememberedValue();
        if(object1 == n0.getEmpty()) {
            i i0 = i.box-impl(((i)((a2)object0).getValue()).unbox-impl());
            i i1 = i.box-impl(SelectionMagnifierKt.c);
            object1 = new Animatable(i0, SelectionMagnifierKt.b, i1, null, 8, null);
            ((s)o0).updateRememberedValue(object1);
        }
        L l0 = L.INSTANCE;
        boolean z = ((s)o0).changedInstance(((Animatable)object1));
        Object object2 = ((s)o0).rememberedValue();
        if(z || object2 == n0.getEmpty()) {
            object2 = new SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1(((a2)object0), ((Animatable)object1), null);
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(l0, ((p)object2), ((s)o0), 6);
        return ((Animatable)object1).asState();
    }

    public static final long access$rememberAnimatedMagnifierPosition$lambda$1(a2 a20) {
        return ((i)a20.getValue()).unbox-impl();
    }

    public static final w animatedSelectionMagnifier(w w0, a a0, l l0) {
        return androidx.compose.ui.n.composed$default(w0, null, new q(a0, l0) {
            final a $magnifierCenter;
            final l $platformMagnifier;

            {
                this.$magnifierCenter = a0;
                this.$platformMagnifier = l0;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(0x2D4ACC1B);
                a2 a20 = SelectionMagnifierKt.access$rememberAnimatedMagnifierPosition(this.$magnifierCenter, ((s)o0), 0);
                l l0 = this.$platformMagnifier;
                boolean z = ((s)o0).changed(a20);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new a() {
                        final a2 $animatedCenter$delegate;

                        {
                            this.$animatedCenter$delegate = a20;
                            super(0);
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return i.box-impl(this.invoke-F1C5BW0());
                        }

                        public final long invoke-F1C5BW0() {
                            return androidx.compose.foundation.text.selection.SelectionMagnifierKt.animatedSelectionMagnifier.1.invoke$lambda$0(this.$animatedCenter$delegate);
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                w w1 = (w)l0.invoke(((a)object0));
                ((s)o0).endReplaceGroup();
                return w1;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final long invoke$lambda$0(a2 a20) {
                return ((i)a20.getValue()).unbox-impl();
            }
        }, 1, null);
    }

    public static final l0 getMagnifierSpringSpec() {
        return SelectionMagnifierKt.d;
    }

    public static final long getOffsetDisplacementThreshold() {
        return SelectionMagnifierKt.c;
    }

    public static final F0 getUnspecifiedSafeOffsetVectorConverter() {
        return SelectionMagnifierKt.b;
    }
}

