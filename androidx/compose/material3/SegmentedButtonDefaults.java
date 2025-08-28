package androidx.compose.material3;

import B.a;
import F.b;
import G.L;
import U7.p;
import U7.q;
import androidx.compose.animation.A;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.r;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.w;
import com.google.common.base.z;

public final class SegmentedButtonDefaults {
    public static final int $stable;
    public static final SegmentedButtonDefaults INSTANCE;
    public static final float a;
    public static final float b;

    static {
        SegmentedButtonDefaults.INSTANCE = new SegmentedButtonDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        SegmentedButtonDefaults.a = L.INSTANCE.getOutlineWidth-D9Ej5fM();
        SegmentedButtonDefaults.b = L.INSTANCE.getIconSize-D9Ej5fM();
    }

    public final void ActiveIcon(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1273041460);
        if((((v & 6) == 0 ? (((s)o1).changed(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            IconKt.Icon-ww6aTOc(b.getCheck(D.b.INSTANCE), null, SizeKt.size-3ABfNKs(w.Companion, SegmentedButtonDefaults.b), 0L, o1, 0x30, 8);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v) {
                final int $$changed;
                final SegmentedButtonDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = segmentedButtonDefaults0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.ActiveIcon(o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public final void Icon(boolean z, p p0, p p1, o o0, int v, int v1) {
        p p3;
        p p2;
        p p6;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x28BDA570);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(p1) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            p p4 = (v1 & 2) == 0 ? p0 : U.INSTANCE.getLambda-1$material3_release();
            p p5 = (v1 & 4) == 0 ? p1 : null;
            if(p5 == null) {
                ((s)o1).startReplaceGroup(1631306250);
                A a0 = A.Companion.getNone();
                p6 = null;
                AnimatedVisibilityKt.AnimatedVisibility(z, null, EnterExitTransitionKt.fadeIn$default(f.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E(f.tween$default(350, 0, null, 6, null), 0.0f, K1.TransformOrigin(0.0f, 1.0f))), a0, null, androidx.compose.runtime.internal.b.rememberComposableLambda(-750750819, true, new q() {
                    final p $activeContent;

                    {
                        this.$activeContent = p0;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((AnimatedVisibilityScope)object0), ((o)object1), ((Number)object2).intValue());
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope animatedVisibilityScope0, o o0, int v) {
                        boolean z = !z.A(this.$activeContent, o0, 0);
                    }
                }, ((s)o1), 54), ((s)o1), 0x30000 | v2 & 14, 18);
            }
            else {
                p6 = p5;
                ((s)o1).startReplaceGroup(0x6143EF44);
                CrossfadeKt.Crossfade(Boolean.valueOf(z), null, null, null, androidx.compose.runtime.internal.b.rememberComposableLambda(0xAEA5AE6D, true, new q(p6) {
                    final p $activeContent;
                    final p $inactiveContent;

                    {
                        this.$activeContent = p0;
                        this.$inactiveContent = p1;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((Boolean)object0).booleanValue(), ((o)object1), ((Number)object2).intValue());
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(boolean z, o o0, int v) {
                        p p0;
                        if((v & 6) == 0) {
                            v |= (((s)o0).changed(z) ? 4 : 2);
                        }
                        if((v & 19) == 18 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        if(z) {
                            ((s)o0).startReplaceGroup(94251810);
                            p0 = this.$activeContent;
                        }
                        else {
                            ((s)o0).startReplaceGroup(0x59E2DC4);
                            p0 = this.$inactiveContent;
                        }
                        p0.invoke(((s)o0), 0);
                        ((s)o0).endReplaceGroup();
                    }
                }, ((s)o1), 54), ((s)o1), v2 & 14 | 0x6000, 14);
            }
            ((s)o1).endReplaceGroup();
            p3 = p6;
            p2 = p4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            p2 = p0;
            p3 = p1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, p2, p3, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $active;
                final p $activeContent;
                final p $inactiveContent;
                final SegmentedButtonDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = segmentedButtonDefaults0;
                    this.$active = z;
                    this.$activeContent = p0;
                    this.$inactiveContent = p1;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return kotlin.L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Icon(this.$active, this.$activeContent, this.$inactiveContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final r borderStroke-l07J4OM(long v, float f) {
        return androidx.compose.foundation.s.BorderStroke-cXLIe8U(f, v);
    }

    public static r borderStroke-l07J4OM$default(SegmentedButtonDefaults segmentedButtonDefaults0, long v, float f, int v1, Object object0) {
        if((v1 & 2) != 0) {
            f = SegmentedButtonDefaults.a;
        }
        return segmentedButtonDefaults0.borderStroke-l07J4OM(v, f);
    }

    public final U1 colors(o o0, int v) {
        return this.getDefaultSegmentedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final U1 colors-XqyqHi0(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, o o0, int v12, int v13, int v14) {
        long v15 = (v14 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v16 = (v14 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v17 = (v14 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v18 = (v14 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        long v19 = (v14 & 16) == 0 ? v4 : b0.Companion.getUnspecified-0d7_KjU();
        long v20 = (v14 & 0x20) == 0 ? v5 : b0.Companion.getUnspecified-0d7_KjU();
        long v21 = (v14 & 0x40) == 0 ? v6 : b0.Companion.getUnspecified-0d7_KjU();
        long v22 = (v14 & 0x80) == 0 ? v7 : b0.Companion.getUnspecified-0d7_KjU();
        long v23 = (v14 & 0x100) == 0 ? v8 : b0.Companion.getUnspecified-0d7_KjU();
        long v24 = (v14 & 0x200) == 0 ? v9 : b0.Companion.getUnspecified-0d7_KjU();
        long v25 = (v14 & 0x400) == 0 ? v10 : b0.Companion.getUnspecified-0d7_KjU();
        if((v14 & 0x800) != 0) {
            long v26 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultSegmentedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-2qZNXz8(v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26);
        }
        return this.getDefaultSegmentedButtonColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-2qZNXz8(v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v11);
    }

    public final a getBaseShape(o o0, int v) {
        w1 w10 = f2.getValue(L.INSTANCE.getShape(), o0, 6);
        kotlin.jvm.internal.A.checkNotNull(w10, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
        return (a)w10;
    }

    public final float getBorderWidth-D9Ej5fM() {
        return SegmentedButtonDefaults.a;
    }

    public final U1 getDefaultSegmentedButtonColors$material3_release(G g0) {
        U1 u10 = g0.getDefaultSegmentedButtonColorsCached$material3_release();
        if(u10 == null) {
            u10 = new U1(I.fromToken(g0, L.INSTANCE.getSelectedContainerColor()), I.fromToken(g0, L.INSTANCE.getSelectedLabelTextColor()), I.fromToken(g0, L.INSTANCE.getOutlineColor()), g0.getSurface-0d7_KjU(), I.fromToken(g0, L.INSTANCE.getUnselectedLabelTextColor()), I.fromToken(g0, L.INSTANCE.getOutlineColor()), I.fromToken(g0, L.INSTANCE.getSelectedContainerColor()), b0.copy-wmQWz5c$default(I.fromToken(g0, L.INSTANCE.getDisabledLabelTextColor()), L.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), b0.copy-wmQWz5c$default(I.fromToken(g0, L.INSTANCE.getOutlineColor()), L.INSTANCE.getDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null), g0.getSurface-0d7_KjU(), I.fromToken(g0, L.INSTANCE.getDisabledLabelTextColor()), I.fromToken(g0, L.INSTANCE.getOutlineColor()), null);
            g0.setDefaultSegmentedButtonColorsCached$material3_release(u10);
        }
        return u10;
    }

    public final float getIconSize-D9Ej5fM() {
        return SegmentedButtonDefaults.b;
    }

    public final w1 itemShape(int v, int v1, a a0, o o0, int v2, int v3) {
        if((v3 & 4) != 0) {
            a0 = this.getBaseShape(o0, v2 >> 9 & 14);
        }
        if(v1 == 1) {
            return a0;
        }
        if(v == 0) {
            return f2.start(a0);
        }
        return v == v1 - 1 ? f2.end(a0) : m1.getRectangleShape();
    }
}

