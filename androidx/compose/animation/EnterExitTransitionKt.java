package androidx.compose.animation;

import U7.a;
import U7.l;
import androidx.compose.animation.core.F0;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionKt;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.core.t0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.e;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.J1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import g0.A;
import g0.B;
import g0.u;
import g0.v;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class EnterExitTransitionKt {
    public static final F0 a;
    public static final l0 b;
    public static final l0 c;
    public static final l0 d;

    static {
        EnterExitTransitionKt.a = H0.TwoWayConverter(EnterExitTransitionKt.TransformOriginVectorConverter.1.INSTANCE, EnterExitTransitionKt.TransformOriginVectorConverter.2.INSTANCE);
        EnterExitTransitionKt.b = f.spring$default(0.0f, 400.0f, null, 5, null);
        EnterExitTransitionKt.c = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        EnterExitTransitionKt.d = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
    }

    public static final g a(e e0) {
        d d0 = g.Companion;
        if(kotlin.jvm.internal.A.areEqual(e0, d0.getStart())) {
            return d0.getCenterStart();
        }
        return kotlin.jvm.internal.A.areEqual(e0, d0.getEnd()) ? d0.getCenterEnd() : d0.getCenter();
    }

    public static final l0 access$getDefaultAlphaAndScaleSpring$p() {
        return EnterExitTransitionKt.b;
    }

    public static final g b(androidx.compose.ui.f f0) {
        d d0 = g.Companion;
        if(kotlin.jvm.internal.A.areEqual(f0, d0.getTop())) {
            return d0.getTopCenter();
        }
        return kotlin.jvm.internal.A.areEqual(f0, d0.getBottom()) ? d0.getBottomCenter() : d0.getCenter();
    }

    public static final w createModifier(Transition transition0, x x0, androidx.compose.animation.A a0, a a1, String s, o o0, int v, int v1) {
        androidx.compose.animation.A a5;
        t0 t011;
        t0 t09;
        t0 t07;
        boolean z6;
        boolean z3;
        t0 t05;
        t0 t03;
        t0 t01;
        androidx.compose.animation.A a4;
        a a2 = (v1 & 4) == 0 ? a1 : androidx.compose.animation.EnterExitTransitionKt.createModifier.1.INSTANCE;
        x x1 = EnterExitTransitionKt.trackActiveEnter(transition0, x0, o0, v & 0x7E);
        androidx.compose.animation.A a3 = EnterExitTransitionKt.trackActiveExit(transition0, a0, o0, v >> 3 & 0x70 | v & 14);
        boolean z = true;
        boolean z1 = x1.getData$animation_release().getSlide() != null || a3.getData$animation_release().getSlide() != null;
        boolean z2 = x1.getData$animation_release().getChangeSize() != null || a3.getData$animation_release().getChangeSize() != null;
        if(z1) {
            ((s)o0).startReplaceGroup(0xCF0ACC25);
            F0 f00 = H0.getVectorConverter(u.Companion);
            Object object0 = ((s)o0).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = s + " slide";
                ((s)o0).updateRememberedValue(object0);
            }
            a4 = a3;
            t0 t00 = TransitionKt.createDeferredAnimation(transition0, f00, ((String)object0), ((s)o0), v & 14 | 0x180, 0);
            ((s)o0).endReplaceGroup();
            t01 = t00;
        }
        else {
            a4 = a3;
            ((s)o0).startReplaceGroup(0xCF0C4A70);
            ((s)o0).endReplaceGroup();
            t01 = null;
        }
        if(z2) {
            ((s)o0).startReplaceGroup(0xCF0D72FF);
            F0 f01 = H0.getVectorConverter(A.Companion);
            Object object1 = ((s)o0).rememberedValue();
            if(object1 == o.Companion.getEmpty()) {
                object1 = s + " shrink/expand";
                ((s)o0).updateRememberedValue(object1);
            }
            t0 t02 = TransitionKt.createDeferredAnimation(transition0, f01, ((String)object1), ((s)o0), v & 14 | 0x180, 0);
            ((s)o0).endReplaceGroup();
            t03 = t02;
        }
        else {
            ((s)o0).startReplaceGroup(0xCF0F05DF);
            ((s)o0).endReplaceGroup();
            t03 = null;
        }
        if(z2) {
            ((s)o0).startReplaceGroup(0xCF1003EE);
            F0 f02 = H0.getVectorConverter(u.Companion);
            Object object2 = ((s)o0).rememberedValue();
            if(object2 == o.Companion.getEmpty()) {
                object2 = s + " InterruptionHandlingOffset";
                ((s)o0).updateRememberedValue(object2);
            }
            t0 t04 = TransitionKt.createDeferredAnimation(transition0, f02, ((String)object2), ((s)o0), v & 14 | 0x180, 0);
            ((s)o0).endReplaceGroup();
            t05 = t04;
        }
        else {
            ((s)o0).startReplaceGroup(0xCF124EBF);
            ((s)o0).endReplaceGroup();
            t05 = null;
        }
        ChangeSize changeSize0 = x1.getData$animation_release().getChangeSize();
        if(changeSize0 != null && !changeSize0.getClip()) {
            z3 = true;
        }
        else {
            ChangeSize changeSize1 = a4.getData$animation_release().getChangeSize();
            z3 = (changeSize1 == null || changeSize1.getClip()) && z2 ? false : true;
        }
        int v2 = v & 14 | v >> 3 & 0x1C00;
        boolean z4 = x1.getData$animation_release().getFade() != null || a4.getData$animation_release().getFade() != null;
        boolean z5 = x1.getData$animation_release().getScale() != null || a4.getData$animation_release().getScale() != null;
        if(z4) {
            ((s)o0).startReplaceGroup(0xD7BE60EC);
            F0 f03 = H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE);
            Object object3 = ((s)o0).rememberedValue();
            if(object3 == o.Companion.getEmpty()) {
                object3 = s + " alpha";
                ((s)o0).updateRememberedValue(object3);
            }
            z6 = z3;
            t0 t06 = TransitionKt.createDeferredAnimation(transition0, f03, ((String)object3), ((s)o0), v2 & 14 | 0x180, 0);
            ((s)o0).endReplaceGroup();
            t07 = t06;
        }
        else {
            z6 = z3;
            ((s)o0).startReplaceGroup(0xD7C0772F);
            ((s)o0).endReplaceGroup();
            t07 = null;
        }
        if(z5) {
            ((s)o0).startReplaceGroup(-675193780);
            F0 f04 = H0.getVectorConverter(kotlin.jvm.internal.u.INSTANCE);
            Object object4 = ((s)o0).rememberedValue();
            if(object4 == o.Companion.getEmpty()) {
                object4 = s + " scale";
                ((s)o0).updateRememberedValue(object4);
            }
            t0 t08 = TransitionKt.createDeferredAnimation(transition0, f04, ((String)object4), ((s)o0), v2 & 14 | 0x180, 0);
            ((s)o0).endReplaceGroup();
            t09 = t08;
        }
        else {
            ((s)o0).startReplaceGroup(-675057009);
            ((s)o0).endReplaceGroup();
            t09 = null;
        }
        if(z5) {
            ((s)o0).startReplaceGroup(0xD7C4805C);
            t0 t010 = TransitionKt.createDeferredAnimation(transition0, EnterExitTransitionKt.a, "TransformOriginInterruptionHandling", ((s)o0), v2 & 14 | 0x180, 0);
            ((s)o0).endReplaceGroup();
            t011 = t010;
        }
        else {
            ((s)o0).startReplaceGroup(0xD7C6D2AF);
            ((s)o0).endReplaceGroup();
            t011 = null;
        }
        boolean z7 = ((s)o0).changedInstance(t07);
        boolean z8 = ((s)o0).changed(x1);
        boolean z9 = ((s)o0).changed(a4);
        boolean z10 = ((s)o0).changedInstance(t09);
        int v3 = ((v2 & 14 ^ 6) <= 4 || !((s)o0).changed(transition0)) && (v2 & 6) != 4 ? 0 : 1;
        boolean z11 = ((s)o0).changedInstance(t011);
        Object object5 = ((s)o0).rememberedValue();
        if((z7 | z8 | z9 | z10 | v3 | z11) != 0 || object5 == o.Companion.getEmpty()) {
            a5 = a4;
            r r0 = new r(t07, t09, transition0, x1, a4, t011);
            ((s)o0).updateRememberedValue(r0);
            object5 = r0;
        }
        else {
            a5 = a4;
        }
        t t0 = w.Companion;
        boolean z12 = ((s)o0).changed(z6);
        if(((v & 0x1C00 ^ 0xC00) <= 0x800 || !((s)o0).changed(a2)) && (v & 0xC00) != 0x800) {
            z = false;
        }
        Object object6 = ((s)o0).rememberedValue();
        if((z12 | z) != 0 || object6 == o.Companion.getEmpty()) {
            object6 = new l(z6, a2) {
                final boolean $disableClip;
                final a $isEnabled;

                {
                    this.$disableClip = z;
                    this.$isEnabled = a0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((x0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(x0 x00) {
                    ((q1)x00).setClip(!this.$disableClip && ((Boolean)this.$isEnabled.invoke()).booleanValue());
                }
            };
            ((s)o0).updateRememberedValue(object6);
        }
        return w0.graphicsLayer(t0, ((l)object6)).then(new EnterExitTransitionElement(transition0, t03, t05, t01, x1, a5, a2, ((G)object5)));

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.createModifier.1 extends Lambda implements a {
            public static final androidx.compose.animation.EnterExitTransitionKt.createModifier.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.createModifier.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.createModifier.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.createModifier.1() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final x expandHorizontally(H h0, e e0, boolean z, l l0) {
        return EnterExitTransitionKt.expandIn(h0, EnterExitTransitionKt.a(e0), z, new l(l0) {
            final l $initialWidth;

            {
                this.$initialWidth = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(((Number)this.$initialWidth.invoke(A.getWidth-impl(v))).intValue(), A.getHeight-impl(v));
            }
        });
    }

    public static x expandHorizontally$default(H h0, e e0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            e0 = g.Companion.getEnd();
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1.INSTANCE;
        }
        return EnterExitTransitionKt.expandHorizontally(h0, e0, z, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.expandHorizontally.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final x expandIn(H h0, g g0, boolean z, l l0) {
        return new y(new n0(null, null, new ChangeSize(g0, l0, h0, z), null, false, null, 59, null));
    }

    public static x expandIn$default(H h0, g g0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            g0 = g.Companion.getBottomEnd();
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.expandIn.1.INSTANCE;
        }
        return EnterExitTransitionKt.expandIn(h0, g0, z, l0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg0/A;", "it", "invoke-mzRDjE0", "(J)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.EnterExitTransitionKt.expandIn.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.expandIn.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.expandIn.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.expandIn.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.expandIn.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(0, 0);
            }
        }

    }

    public static final x expandVertically(H h0, androidx.compose.ui.f f0, boolean z, l l0) {
        return EnterExitTransitionKt.expandIn(h0, EnterExitTransitionKt.b(f0), z, new l(l0) {
            final l $initialHeight;

            {
                this.$initialHeight = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(A.getWidth-impl(v), ((Number)this.$initialHeight.invoke(A.getHeight-impl(v))).intValue());
            }
        });
    }

    public static x expandVertically$default(H h0, androidx.compose.ui.f f0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            f0 = g.Companion.getBottom();
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.expandVertically.1.INSTANCE;
        }
        return EnterExitTransitionKt.expandVertically(h0, f0, z, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.expandVertically.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.expandVertically.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.expandVertically.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.expandVertically.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.expandVertically.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final x fadeIn(H h0, float f) {
        return new y(new n0(new C(f, h0), null, null, null, false, null, 62, null));
    }

    public static x fadeIn$default(H h0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v & 2) != 0) {
            f = 0.0f;
        }
        return EnterExitTransitionKt.fadeIn(h0, f);
    }

    public static final androidx.compose.animation.A fadeOut(H h0, float f) {
        return new androidx.compose.animation.B(new n0(new C(f, h0), null, null, null, false, null, 62, null));
    }

    public static androidx.compose.animation.A fadeOut$default(H h0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v & 2) != 0) {
            f = 0.0f;
        }
        return EnterExitTransitionKt.fadeOut(h0, f);
    }

    public static final o0 get(androidx.compose.animation.A a0, p0 p00) {
        Object object0 = a0.getData$animation_release().getEffectsMap().get(p00);
        return object0 instanceof o0 ? ((o0)object0) : null;
    }

    public static final o0 get(x x0, p0 p00) {
        Object object0 = x0.getData$animation_release().getEffectsMap().get(p00);
        return object0 instanceof o0 ? ((o0)object0) : null;
    }

    public static final x scaleIn-L8ZKh-E(H h0, float f, long v) {
        return new y(new n0(null, null, null, new N(f, v, h0, null), false, null, 55, null));
    }

    public static x scaleIn-L8ZKh-E$default(H h0, float f, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        if((v1 & 4) != 0) {
            v = J1.Companion.getCenter-SzJe1aQ();
        }
        return EnterExitTransitionKt.scaleIn-L8ZKh-E(h0, f, v);
    }

    public static final androidx.compose.animation.A scaleOut-L8ZKh-E(H h0, float f, long v) {
        return new androidx.compose.animation.B(new n0(null, null, null, new N(f, v, h0, null), false, null, 55, null));
    }

    public static androidx.compose.animation.A scaleOut-L8ZKh-E$default(H h0, float f, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        if((v1 & 4) != 0) {
            v = J1.Companion.getCenter-SzJe1aQ();
        }
        return EnterExitTransitionKt.scaleOut-L8ZKh-E(h0, f, v);
    }

    public static final androidx.compose.animation.A shrinkHorizontally(H h0, e e0, boolean z, l l0) {
        return EnterExitTransitionKt.shrinkOut(h0, EnterExitTransitionKt.a(e0), z, new l(l0) {
            final l $targetWidth;

            {
                this.$targetWidth = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(((Number)this.$targetWidth.invoke(A.getWidth-impl(v))).intValue(), A.getHeight-impl(v));
            }
        });
    }

    public static androidx.compose.animation.A shrinkHorizontally$default(H h0, e e0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            e0 = g.Companion.getEnd();
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1.INSTANCE;
        }
        return EnterExitTransitionKt.shrinkHorizontally(h0, e0, z, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final androidx.compose.animation.A shrinkOut(H h0, g g0, boolean z, l l0) {
        return new androidx.compose.animation.B(new n0(null, null, new ChangeSize(g0, l0, h0, z), null, false, null, 59, null));
    }

    public static androidx.compose.animation.A shrinkOut$default(H h0, g g0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            g0 = g.Companion.getBottomEnd();
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1.INSTANCE;
        }
        return EnterExitTransitionKt.shrinkOut(h0, g0, z, l0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg0/A;", "it", "invoke-mzRDjE0", "(J)J", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.shrinkOut.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(0, 0);
            }
        }

    }

    public static final androidx.compose.animation.A shrinkVertically(H h0, androidx.compose.ui.f f0, boolean z, l l0) {
        return EnterExitTransitionKt.shrinkOut(h0, EnterExitTransitionKt.b(f0), z, new l(l0) {
            final l $targetHeight;

            {
                this.$targetHeight = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-mzRDjE0(((A)object0).unbox-impl()));
            }

            public final long invoke-mzRDjE0(long v) {
                return B.IntSize(A.getWidth-impl(v), ((Number)this.$targetHeight.invoke(A.getHeight-impl(v))).intValue());
            }
        });
    }

    public static androidx.compose.animation.A shrinkVertically$default(H h0, androidx.compose.ui.f f0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, A.box-impl(a1.getVisibilityThreshold(A.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            f0 = g.Companion.getBottom();
        }
        if((v & 4) != 0) {
            z = true;
        }
        if((v & 8) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1.INSTANCE;
        }
        return EnterExitTransitionKt.shrinkVertically(h0, f0, z, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.shrinkVertically.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final x slideIn(H h0, l l0) {
        return new y(new n0(null, new i0(l0, h0), null, null, false, null, 61, null));
    }

    public static x slideIn$default(H h0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        return EnterExitTransitionKt.slideIn(h0, l0);
    }

    public static final x slideInHorizontally(H h0, l l0) {
        return EnterExitTransitionKt.slideIn(h0, new l(l0) {
            final l $initialOffsetX;

            {
                this.$initialOffsetX = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return u.box-impl(this.invoke-mHKZG7I(((A)object0).unbox-impl()));
            }

            public final long invoke-mHKZG7I(long v) {
                return v.IntOffset(((Number)this.$initialOffsetX.invoke(A.getWidth-impl(v))).intValue(), 0);
            }
        });
    }

    public static x slideInHorizontally$default(H h0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.1.INSTANCE;
        }
        return EnterExitTransitionKt.slideInHorizontally(h0, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return (int)(-v / 2);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final x slideInVertically(H h0, l l0) {
        return EnterExitTransitionKt.slideIn(h0, new l(l0) {
            final l $initialOffsetY;

            {
                this.$initialOffsetY = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return u.box-impl(this.invoke-mHKZG7I(((A)object0).unbox-impl()));
            }

            public final long invoke-mHKZG7I(long v) {
                return v.IntOffset(0, ((Number)this.$initialOffsetY.invoke(A.getHeight-impl(v))).intValue());
            }
        });
    }

    public static x slideInVertically$default(H h0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1.INSTANCE;
        }
        return EnterExitTransitionKt.slideInVertically(h0, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.slideInVertically.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return (int)(-v / 2);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final androidx.compose.animation.A slideOut(H h0, l l0) {
        return new androidx.compose.animation.B(new n0(null, new i0(l0, h0), null, null, false, null, 61, null));
    }

    public static androidx.compose.animation.A slideOut$default(H h0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        return EnterExitTransitionKt.slideOut(h0, l0);
    }

    public static final androidx.compose.animation.A slideOutHorizontally(H h0, l l0) {
        return EnterExitTransitionKt.slideOut(h0, new l(l0) {
            final l $targetOffsetX;

            {
                this.$targetOffsetX = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return u.box-impl(this.invoke-mHKZG7I(((A)object0).unbox-impl()));
            }

            public final long invoke-mHKZG7I(long v) {
                return v.IntOffset(((Number)this.$targetOffsetX.invoke(A.getWidth-impl(v))).intValue(), 0);
            }
        });
    }

    public static androidx.compose.animation.A slideOutHorizontally$default(H h0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.1.INSTANCE;
        }
        return EnterExitTransitionKt.slideOutHorizontally(h0, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return (int)(-v / 2);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final androidx.compose.animation.A slideOutVertically(H h0, l l0) {
        return EnterExitTransitionKt.slideOut(h0, new l(l0) {
            final l $targetOffsetY;

            {
                this.$targetOffsetY = l0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return u.box-impl(this.invoke-mHKZG7I(((A)object0).unbox-impl()));
            }

            public final long invoke-mHKZG7I(long v) {
                return v.IntOffset(0, ((Number)this.$targetOffsetY.invoke(A.getHeight-impl(v))).intValue());
            }
        });
    }

    public static androidx.compose.animation.A slideOutVertically$default(H h0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = f.spring$default(0.0f, 400.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 1, null);
        }
        if((v & 2) != 0) {
            l0 = androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1.INSTANCE;
        }
        return EnterExitTransitionKt.slideOutVertically(h0, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1();
            }

            public androidx.compose.animation.EnterExitTransitionKt.slideOutVertically.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return (int)(-v / 2);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    public static final x trackActiveEnter(Transition transition0, x x0, o o0, int v) {
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(transition0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = S1.mutableStateOf$default(x0, null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        if(transition0.getCurrentState() == transition0.getTargetState() && transition0.getCurrentState() == EnterExitState.Visible) {
            if(transition0.isSeeking()) {
                ((D0)object0).setValue(x0);
                return (x)((D0)object0).getValue();
            }
            ((D0)object0).setValue(x.Companion.getNone());
            return (x)((D0)object0).getValue();
        }
        if(transition0.getTargetState() == EnterExitState.Visible) {
            ((D0)object0).setValue(((x)((D0)object0).getValue()).plus(x0));
        }
        return (x)((D0)object0).getValue();
    }

    public static final androidx.compose.animation.A trackActiveExit(Transition transition0, androidx.compose.animation.A a0, o o0, int v) {
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(transition0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = S1.mutableStateOf$default(a0, null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        if(transition0.getCurrentState() == transition0.getTargetState() && transition0.getCurrentState() == EnterExitState.Visible) {
            if(transition0.isSeeking()) {
                ((D0)object0).setValue(a0);
                return (androidx.compose.animation.A)((D0)object0).getValue();
            }
            ((D0)object0).setValue(androidx.compose.animation.A.Companion.getNone());
            return (androidx.compose.animation.A)((D0)object0).getValue();
        }
        if(transition0.getTargetState() != EnterExitState.Visible) {
            ((D0)object0).setValue(((androidx.compose.animation.A)((D0)object0).getValue()).plus(a0));
        }
        return (androidx.compose.animation.A)((D0)object0).getValue();
    }

    public static final androidx.compose.animation.A withEffect(androidx.compose.animation.A a0, o0 o00) {
        return new androidx.compose.animation.B(new n0(null, null, null, null, false, kotlin.collections.F0.mapOf(kotlin.t.to(o00.getKey$animation_release(), o00)), 0x1F, null));
    }

    public static final x withEffect(x x0, o0 o00) {
        return new y(new n0(null, null, null, null, false, kotlin.collections.F0.mapOf(kotlin.t.to(o00.getKey$animation_release(), o00)), 0x1F, null));
    }
}

