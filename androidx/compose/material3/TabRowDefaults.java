package androidx.compose.material3;

import G.P;
import G.X;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.N0;
import androidx.compose.ui.w;
import g0.e;
import g0.j;
import g0.u;
import g0.v;
import kotlin.L;
import kotlin.f;

public final class TabRowDefaults {
    public static final int $stable;
    public static final TabRowDefaults INSTANCE;
    public static final float a;

    static {
        TabRowDefaults.INSTANCE = new TabRowDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        TabRowDefaults.a = 52.0f;
    }

    @f
    public final void Indicator-9IZ8Weo(w w0, float f, long v, o o0, int v1, int v2) {
        long v4;
        float f2;
        w w1;
        float f1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(1454716052);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            f1 = f;
        }
        else if((v1 & 0x30) == 0) {
            f1 = f;
            v3 |= (((s)o1).changed(f1) ? 0x20 : 16);
        }
        else {
            f1 = f;
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w1 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    f1 = P.INSTANCE.getActiveIndicatorHeight-D9Ej5fM();
                }
                v4 = (v2 & 4) == 0 ? v : I.fromToken(W0.INSTANCE.getColorScheme(((s)o1), 6), P.INSTANCE.getActiveIndicatorColor());
            }
            else {
                ((s)o1).skipToGroupEnd();
                w1 = w0;
                v4 = v;
            }
            ((s)o1).endDefaults();
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null), f1), v4, null, 2, null), ((s)o1), 0);
            f2 = f1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f2 = f1;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, f2, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final float $height;
                final w $modifier;
                final TabRowDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = tabRowDefaults0;
                    this.$modifier = w0;
                    this.$height = f;
                    this.$color = v;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Indicator-9IZ8Weo(this.$modifier, this.$height, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void PrimaryIndicator-10LGxhE(w w0, float f, float f1, long v, w1 w10, o o0, int v1, int v2) {
        w w1;
        w1 w11;
        int v5;
        long v4;
        float f3;
        float f2;
        int v3;
        o o1 = ((s)o0).startRestartGroup(0x8F037F53);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            f2 = f;
        }
        else if((v1 & 0x30) == 0) {
            f2 = f;
            v3 |= (((s)o1).changed(f2) ? 0x20 : 16);
        }
        else {
            f2 = f;
        }
        if((v2 & 4) != 0) {
            v3 |= 0x180;
            f3 = f1;
        }
        else if((v1 & 0x180) == 0) {
            f3 = f1;
            v3 |= (((s)o1).changed(f3) ? 0x100 : 0x80);
        }
        else {
            f3 = f1;
        }
        if((v1 & 0xC00) == 0) {
            if((v2 & 8) == 0) {
                v4 = v;
                v5 = ((s)o1).changed(v4) ? 0x800 : 0x400;
            }
            else {
                v4 = v;
                v5 = 0x400;
            }
            v3 |= v5;
        }
        else {
            v4 = v;
        }
        if((v2 & 16) != 0) {
            v3 |= 0x6000;
            w11 = w10;
        }
        else if((v1 & 0x6000) == 0) {
            w11 = w10;
            v3 |= (((s)o1).changed(w11) ? 0x4000 : 0x2000);
        }
        else {
            w11 = w10;
        }
        if((v3 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w1 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    f2 = 24.0f;
                }
                if((v2 & 4) != 0) {
                    f3 = P.INSTANCE.getActiveIndicatorHeight-D9Ej5fM();
                }
                if((v2 & 8) != 0) {
                    v4 = I.getValue(P.INSTANCE.getActiveIndicatorColor(), ((s)o1), 6);
                }
                if((v2 & 16) != 0) {
                    w11 = P.INSTANCE.getActiveIndicatorShape();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                w1 = w0;
            }
            ((s)o1).endDefaults();
            i1.Spacer(BackgroundKt.background-bw27NRU(SizeKt.requiredWidth-3ABfNKs(SizeKt.requiredHeight-3ABfNKs(w1, f3), f2), v4, w11), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, f2, f3, v4, w11, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final float $height;
                final w $modifier;
                final w1 $shape;
                final TabRowDefaults $tmp0_rcvr;
                final float $width;

                {
                    this.$tmp0_rcvr = tabRowDefaults0;
                    this.$modifier = w0;
                    this.$width = f;
                    this.$height = f1;
                    this.$color = v;
                    this.$shape = w10;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.PrimaryIndicator-10LGxhE(this.$modifier, this.$width, this.$height, this.$color, this.$shape, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final void SecondaryIndicator-9IZ8Weo(w w0, float f, long v, o o0, int v1, int v2) {
        long v4;
        float f2;
        w w1;
        float f1;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-1498258020);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v2 & 2) != 0) {
            v3 |= 0x30;
            f1 = f;
        }
        else if((v1 & 0x30) == 0) {
            f1 = f;
            v3 |= (((s)o1).changed(f1) ? 0x20 : 16);
        }
        else {
            f1 = f;
        }
        if((v1 & 0x180) == 0) {
            v3 |= ((v2 & 4) != 0 || !((s)o1).changed(v) ? 0x80 : 0x100);
        }
        if((v3 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w1 = (v2 & 1) == 0 ? w0 : w.Companion;
                if((v2 & 2) != 0) {
                    f1 = P.INSTANCE.getActiveIndicatorHeight-D9Ej5fM();
                }
                v4 = (v2 & 4) == 0 ? v : I.getValue(P.INSTANCE.getActiveIndicatorColor(), ((s)o1), 6);
            }
            else {
                ((s)o1).skipToGroupEnd();
                w1 = w0;
                v4 = v;
            }
            ((s)o1).endDefaults();
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w1, 0.0f, 1, null), f1), v4, null, 2, null), ((s)o1), 0);
            f2 = f1;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            f2 = f1;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, f2, v4, v1, v2) {
                final int $$changed;
                final int $$default;
                final long $color;
                final float $height;
                final w $modifier;
                final TabRowDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = tabRowDefaults0;
                    this.$modifier = w0;
                    this.$height = f;
                    this.$color = v;
                    this.$$changed = v1;
                    this.$$default = v2;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.SecondaryIndicator-9IZ8Weo(this.$modifier, this.$height, this.$color, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(P.INSTANCE.getContainerColor(), o0, 6);
    }

    @f
    public static void getContainerColor$annotations() {
    }

    public final long getContentColor(o o0, int v) {
        return I.getValue(P.INSTANCE.getActiveLabelTextColor(), o0, 6);
    }

    @f
    public static void getContentColor$annotations() {
    }

    public final long getPrimaryContainerColor(o o0, int v) {
        return I.getValue(P.INSTANCE.getContainerColor(), o0, 6);
    }

    public final long getPrimaryContentColor(o o0, int v) {
        return I.getValue(P.INSTANCE.getActiveLabelTextColor(), o0, 6);
    }

    public final float getScrollableTabRowEdgeStartPadding-D9Ej5fM() {
        return TabRowDefaults.a;
    }

    public final long getSecondaryContainerColor(o o0, int v) {
        return I.getValue(X.INSTANCE.getContainerColor(), o0, 6);
    }

    public final long getSecondaryContentColor(o o0, int v) {
        return I.getValue(X.INSTANCE.getActiveLabelTextColor(), o0, 6);
    }

    // 去混淆评级： 低(20)
    public final w tabIndicatorOffset(w w0, A2 a20) {
        return InspectableValueKt.isDebugInspectorInfoEnabled() ? n.composed(w0, new l() {
            final A2 $currentTabPosition$inlined;

            {
                this.$currentTabPosition$inlined = a20;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((N0)object0));
                return L.INSTANCE;
            }

            public final void invoke(N0 n00) {
                n00.setName("tabIndicatorOffset");
                n00.setValue(this.$currentTabPosition$inlined);
            }
        }, new q() {
            final A2 $currentTabPosition;

            {
                this.$currentTabPosition = a20;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(-1541271084);
                a2 a20 = AnimateAsStateKt.animateDpAsState-AjpBEmI(this.$currentTabPosition.getWidth-D9Ej5fM(), TabRowKt.access$getTabRowIndicatorSpec$p(), null, null, ((s)o0), 0, 12);
                a2 a21 = AnimateAsStateKt.animateDpAsState-AjpBEmI(this.$currentTabPosition.getLeft-D9Ej5fM(), TabRowKt.access$getTabRowIndicatorSpec$p(), null, null, ((s)o0), 0, 12);
                w w1 = SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null), g.Companion.getBottomStart(), false, 2, null);
                boolean z = ((s)o0).changed(a21);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l() {
                        final a2 $indicatorOffset$delegate;

                        {
                            this.$indicatorOffset$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return u.box-impl(this.invoke-Bjo55l4(((e)object0)));
                        }

                        public final long invoke-Bjo55l4(e e0) {
                            return v.IntOffset(e0.roundToPx-0680j_4(androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.2.invoke$lambda$1(this.$indicatorOffset$delegate)), 0);
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                w w2 = SizeKt.width-3ABfNKs(OffsetKt.offset(w1, ((l)object0)), androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.2.invoke$lambda$0(a20));
                ((s)o0).endReplaceGroup();
                return w2;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final float invoke$lambda$0(a2 a20) {
                return ((j)a20.getValue()).unbox-impl();
            }

            private static final float invoke$lambda$1(a2 a20) {
                return ((j)a20.getValue()).unbox-impl();
            }
        }) : n.composed(w0, InspectableValueKt.getNoInspectorInfo(), new q() {
            final A2 $currentTabPosition;

            {
                this.$currentTabPosition = a20;
                super(3);
            }

            public final w invoke(w w0, o o0, int v) {
                ((s)o0).startReplaceGroup(-1541271084);
                a2 a20 = AnimateAsStateKt.animateDpAsState-AjpBEmI(this.$currentTabPosition.getWidth-D9Ej5fM(), TabRowKt.access$getTabRowIndicatorSpec$p(), null, null, ((s)o0), 0, 12);
                a2 a21 = AnimateAsStateKt.animateDpAsState-AjpBEmI(this.$currentTabPosition.getLeft-D9Ej5fM(), TabRowKt.access$getTabRowIndicatorSpec$p(), null, null, ((s)o0), 0, 12);
                w w1 = SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null), g.Companion.getBottomStart(), false, 2, null);
                boolean z = ((s)o0).changed(a21);
                Object object0 = ((s)o0).rememberedValue();
                if(z || object0 == o.Companion.getEmpty()) {
                    object0 = new l() {
                        final a2 $indicatorOffset$delegate;

                        {
                            this.$indicatorOffset$delegate = a20;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            return u.box-impl(this.invoke-Bjo55l4(((e)object0)));
                        }

                        public final long invoke-Bjo55l4(e e0) {
                            return v.IntOffset(e0.roundToPx-0680j_4(androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.2.invoke$lambda$1(this.$indicatorOffset$delegate)), 0);
                        }
                    };
                    ((s)o0).updateRememberedValue(object0);
                }
                w w2 = SizeKt.width-3ABfNKs(OffsetKt.offset(w1, ((l)object0)), androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.2.invoke$lambda$0(a20));
                ((s)o0).endReplaceGroup();
                return w2;
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((w)object0), ((o)object1), ((Number)object2).intValue());
            }

            private static final float invoke$lambda$0(a2 a20) {
                return ((j)a20.getValue()).unbox-impl();
            }

            private static final float invoke$lambda$1(a2 a20) {
                return ((j)a20.getValue()).unbox-impl();
            }
        });
    }
}

