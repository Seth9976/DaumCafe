package androidx.compose.material3;

import U7.p;
import U7.q;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import g0.j;
import java.util.List;
import kotlin.L;

public abstract class TabRowKt {
    public static final float a;
    public static final E0 b;
    public static final E0 c;

    static {
        TabRowKt.a = 90.0f;
        TabRowKt.b = f.tween$default(0xFA, 0, G.getFastOutSlowInEasing(), 2, null);
        TabRowKt.c = f.tween$default(0xFA, 0, G.getFastOutSlowInEasing(), 2, null);
    }

    public static final void PrimaryScrollableTabRow-qhFBPw4(int v, w w0, ScrollState scrollState0, long v1, long v2, float f, q q0, p p0, p p1, o o0, int v3, int v4) {
        q q1;
        float f1;
        long v7;
        long v6;
        ScrollState scrollState1;
        p p2;
        w w1;
        long v9;
        long v8;
        ScrollState scrollState2;
        p p3;
        q q2;
        float f2;
        w w2;
        q q3;
        int v12;
        long v11;
        long v10;
        ScrollState scrollState3;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x96E71367);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(scrollState0) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            v5 |= ((v4 & 8) != 0 || !((s)o1).changed(v1) ? 0x400 : 0x800);
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v2) ? 0x2000 : 0x4000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((0x180000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) == 0) {
                    scrollState3 = scrollState0;
                }
                else {
                    scrollState3 = ScrollKt.rememberScrollState(0, ((s)o1), 0, 1);
                    v5 &= -897;
                }
                if((v4 & 8) == 0) {
                    v10 = v1;
                }
                else {
                    v10 = TabRowDefaults.INSTANCE.getPrimaryContainerColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                    v11 = v2;
                }
                else {
                    v11 = TabRowDefaults.INSTANCE.getPrimaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFF1FFF;
                }
                float f3 = (v4 & 0x20) == 0 ? f : TabRowDefaults.INSTANCE.getScrollableTabRowEdgeStartPadding-D9Ej5fM();
                if((v4 & 0x40) == 0) {
                    v12 = v5;
                    q3 = q0;
                }
                else {
                    v12 = v5;
                    q3 = b.rememberComposableLambda(1601820568, true, new q(v) {
                        final int $selectedTabIndex;

                        {
                            this.$selectedTabIndex = v;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((z2)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(z2 z20, o o0, int v) {
                            if((((v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(z20) : ((s)o0).changedInstance(z20)) ? 4 : 2) | v : v) & 19) == 18 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = z20.tabIndicatorOffset(w.Companion, this.$selectedTabIndex, true);
                            float f = j.Companion.getUnspecified-D9Ej5fM();
                            TabRowDefaults.INSTANCE.PrimaryIndicator-10LGxhE(w0, f, 0.0f, 0L, null, o0, 0x30030, 28);
                        }
                    }, ((s)o1), 54);
                }
                if((v4 & 0x80) == 0) {
                    w2 = w3;
                    p3 = p0;
                    q2 = q3;
                    f2 = f3;
                    scrollState2 = scrollState3;
                }
                else {
                    w2 = w3;
                    q2 = q3;
                    f2 = f3;
                    scrollState2 = scrollState3;
                    p3 = X.INSTANCE.getLambda-4$material3_release();
                }
                v8 = v10;
                v9 = v11;
                v5 = v12;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                w2 = w0;
                f2 = f;
                q2 = q0;
                p3 = p0;
                scrollState2 = scrollState0;
                v8 = v1;
                v9 = v2;
            }
            ((s)o1).endDefaults();
            TabRowKt.a(v, w2, v8, v9, f2, scrollState2, q2, p3, p1, ((s)o1), v5 & 0x7E | v5 >> 3 & 0x380 | v5 >> 3 & 0x1C00 | v5 >> 3 & 0xE000 | v5 << 9 & 0x70000 | 0x380000 & v5 | 0x1C00000 & v5 | v5 & 0xE000000);
            w1 = w2;
            scrollState1 = scrollState2;
            v6 = v8;
            v7 = v9;
            f1 = f2;
            q1 = q2;
            p2 = p3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p2 = p0;
            scrollState1 = scrollState0;
            v6 = v1;
            v7 = v2;
            f1 = f;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, scrollState1, v6, v7, f1, q1, p2, p1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final p $divider;
                final float $edgePadding;
                final q $indicator;
                final w $modifier;
                final ScrollState $scrollState;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$selectedTabIndex = v;
                    this.$modifier = w0;
                    this.$scrollState = scrollState0;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$edgePadding = f;
                    this.$indicator = q0;
                    this.$divider = p0;
                    this.$tabs = p1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TabRowKt.PrimaryScrollableTabRow-qhFBPw4(this.$selectedTabIndex, this.$modifier, this.$scrollState, this.$containerColor, this.$contentColor, this.$edgePadding, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void PrimaryTabRow-pAZo6Ak(int v, w w0, long v1, long v2, q q0, p p0, p p1, o o0, int v3, int v4) {
        p p2;
        q q1;
        long v9;
        long v8;
        w w1;
        q q2;
        long v10;
        w w2;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x8FA86DAC);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(v1) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v2;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v2;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v2;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v5) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) == 0) {
                    v10 = v1;
                }
                else {
                    v10 = TabRowDefaults.INSTANCE.getPrimaryContainerColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v6 = TabRowDefaults.INSTANCE.getPrimaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                q2 = (v4 & 16) == 0 ? q0 : b.rememberComposableLambda(-2021049253, true, new q(v) {
                    final int $selectedTabIndex;

                    {
                        this.$selectedTabIndex = v;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((z2)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(z2 z20, o o0, int v) {
                        if((((v & 6) == 0 ? (((v & 8) == 0 ? ((s)o0).changed(z20) : ((s)o0).changedInstance(z20)) ? 4 : 2) | v : v) & 19) == 18 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        w w0 = z20.tabIndicatorOffset(w.Companion, this.$selectedTabIndex, true);
                        float f = j.Companion.getUnspecified-D9Ej5fM();
                        TabRowDefaults.INSTANCE.PrimaryIndicator-10LGxhE(w0, f, 0.0f, 0L, null, o0, 0x30030, 28);
                    }
                }, ((s)o1), 54);
                p2 = (v4 & 0x20) == 0 ? p0 : X.INSTANCE.getLambda-1$material3_release();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                w2 = w0;
                v10 = v1;
                q2 = q0;
                p2 = p0;
            }
            ((s)o1).endDefaults();
            TabRowKt.c(w2, v10, v6, q2, p2, p1, ((s)o1), v5 >> 3 & 0x7FFFE);
            w1 = w2;
            v8 = v10;
            q1 = q2;
            v9 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v8 = v1;
            v9 = v6;
            q1 = q0;
            p2 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, v8, v9, q1, p2, p1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final p $divider;
                final q $indicator;
                final w $modifier;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$selectedTabIndex = v;
                    this.$modifier = w0;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$indicator = q0;
                    this.$divider = p0;
                    this.$tabs = p1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TabRowKt.PrimaryTabRow-pAZo6Ak(this.$selectedTabIndex, this.$modifier, this.$containerColor, this.$contentColor, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void ScrollableTabRow-sKfQg0A(int v, w w0, long v1, long v2, float f, q q0, p p0, p p1, o o0, int v3, int v4) {
        q q1;
        float f2;
        long v7;
        long v6;
        p p2;
        w w1;
        float f3;
        long v9;
        p p3;
        q q2;
        long v8;
        w w2;
        long v11;
        long v10;
        float f1;
        int v5;
        o o1 = ((s)o0).startRestartGroup(-497821003);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(v1) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            v5 |= ((v4 & 8) != 0 || !((s)o1).changed(v2) ? 0x400 : 0x800);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
            f1 = f;
        }
        else if((v3 & 0x6000) == 0) {
            f1 = f;
            v5 |= (((s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        else {
            f1 = f;
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v5) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) == 0) {
                    v10 = v1;
                }
                else {
                    v10 = TabRowDefaults.INSTANCE.getPrimaryContainerColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) == 0) {
                    v11 = v2;
                }
                else {
                    v11 = TabRowDefaults.INSTANCE.getPrimaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    f1 = TabRowDefaults.INSTANCE.getScrollableTabRowEdgeStartPadding-D9Ej5fM();
                }
                q q3 = (v4 & 0x20) == 0 ? q0 : b.rememberComposableLambda(0xC9894D3A, true, new q(v) {
                    final int $selectedTabIndex;

                    {
                        this.$selectedTabIndex = v;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((List)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(List list0, o o0, int v) {
                        A2 a20 = (A2)list0.get(this.$selectedTabIndex);
                        w w0 = TabRowDefaults.INSTANCE.tabIndicatorOffset(w.Companion, a20);
                        TabRowDefaults.INSTANCE.SecondaryIndicator-9IZ8Weo(w0, 0.0f, 0L, o0, 0xC00, 6);
                    }
                }, ((s)o1), 54);
                if((v4 & 0x40) == 0) {
                    p3 = p0;
                    q2 = q3;
                }
                else {
                    q2 = q3;
                    p3 = X.INSTANCE.getLambda-6$material3_release();
                }
                v9 = v11;
                f3 = f1;
                v8 = v10;
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                w2 = w0;
                v8 = v1;
                q2 = q0;
                p3 = p0;
                v9 = v2;
                f3 = f1;
            }
            ((s)o1).endDefaults();
            TabRowKt.b(v, q2, w2, v8, v9, f3, p3, p1, ScrollKt.rememberScrollState(0, ((s)o1), 0, 1), ((s)o1), v5 & 14 | v5 >> 12 & 0x70 | v5 << 3 & 0x380 | v5 << 3 & 0x1C00 | 0xE000 & v5 << 3 | v5 << 3 & 0x70000 | 0x380000 & v5 | v5 & 0x1C00000, 0);
            w1 = w2;
            v6 = v8;
            v7 = v9;
            f2 = f3;
            q1 = q2;
            p2 = p3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p2 = p0;
            v6 = v1;
            v7 = v2;
            f2 = f1;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, v6, v7, f2, q1, p2, p1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final p $divider;
                final float $edgePadding;
                final q $indicator;
                final w $modifier;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$selectedTabIndex = v;
                    this.$modifier = w0;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$edgePadding = f;
                    this.$indicator = q0;
                    this.$divider = p0;
                    this.$tabs = p1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TabRowKt.ScrollableTabRow-sKfQg0A(this.$selectedTabIndex, this.$modifier, this.$containerColor, this.$contentColor, this.$edgePadding, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SecondaryScrollableTabRow-qhFBPw4(int v, w w0, ScrollState scrollState0, long v1, long v2, float f, q q0, p p0, p p1, o o0, int v3, int v4) {
        q q1;
        float f1;
        long v7;
        long v6;
        ScrollState scrollState1;
        p p2;
        w w1;
        long v9;
        long v8;
        ScrollState scrollState2;
        p p3;
        q q2;
        float f2;
        w w2;
        q q3;
        int v12;
        long v11;
        long v10;
        ScrollState scrollState3;
        int v5;
        o o1 = ((s)o0).startRestartGroup(1821940917);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(scrollState0) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            v5 |= ((v4 & 8) != 0 || !((s)o1).changed(v1) ? 0x400 : 0x800);
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v2) ? 0x2000 : 0x4000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((0x180000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) == 0) {
                    scrollState3 = scrollState0;
                }
                else {
                    scrollState3 = ScrollKt.rememberScrollState(0, ((s)o1), 0, 1);
                    v5 &= -897;
                }
                if((v4 & 8) == 0) {
                    v10 = v1;
                }
                else {
                    v10 = TabRowDefaults.INSTANCE.getSecondaryContainerColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                    v11 = v2;
                }
                else {
                    v11 = TabRowDefaults.INSTANCE.getSecondaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFF1FFF;
                }
                float f3 = (v4 & 0x20) == 0 ? f : TabRowDefaults.INSTANCE.getScrollableTabRowEdgeStartPadding-D9Ej5fM();
                if((v4 & 0x40) == 0) {
                    v12 = v5;
                    q3 = q0;
                }
                else {
                    v12 = v5;
                    q3 = b.rememberComposableLambda(1535842470, true, new q(v) {
                        final int $selectedTabIndex;

                        {
                            this.$selectedTabIndex = v;
                            super(3);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            this.invoke(((z2)object0), ((o)object1), ((Number)object2).intValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(z2 z20, o o0, int v) {
                            if((v & 6) == 0) {
                                v |= (((v & 8) == 0 ? ((s)o0).changed(z20) : ((s)o0).changedInstance(z20)) ? 4 : 2);
                            }
                            if((v & 19) == 18 && ((s)o0).getSkipping()) {
                                ((s)o0).skipToGroupEnd();
                                return;
                            }
                            w w0 = z20.tabIndicatorOffset(w.Companion, this.$selectedTabIndex, false);
                            TabRowDefaults.INSTANCE.SecondaryIndicator-9IZ8Weo(w0, 0.0f, 0L, o0, 0xC00, 6);
                        }
                    }, ((s)o1), 54);
                }
                if((v4 & 0x80) == 0) {
                    w2 = w3;
                    p3 = p0;
                    q2 = q3;
                    f2 = f3;
                    scrollState2 = scrollState3;
                }
                else {
                    w2 = w3;
                    q2 = q3;
                    f2 = f3;
                    scrollState2 = scrollState3;
                    p3 = X.INSTANCE.getLambda-5$material3_release();
                }
                v8 = v10;
                v9 = v11;
                v5 = v12;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                w2 = w0;
                f2 = f;
                q2 = q0;
                p3 = p0;
                scrollState2 = scrollState0;
                v8 = v1;
                v9 = v2;
            }
            ((s)o1).endDefaults();
            TabRowKt.a(v, w2, v8, v9, f2, scrollState2, q2, p3, p1, ((s)o1), v5 & 0x7E | v5 >> 3 & 0x380 | v5 >> 3 & 0x1C00 | v5 >> 3 & 0xE000 | v5 << 9 & 0x70000 | 0x380000 & v5 | 0x1C00000 & v5 | v5 & 0xE000000);
            w1 = w2;
            scrollState1 = scrollState2;
            v6 = v8;
            v7 = v9;
            f1 = f2;
            q1 = q2;
            p2 = p3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            p2 = p0;
            scrollState1 = scrollState0;
            v6 = v1;
            v7 = v2;
            f1 = f;
            q1 = q0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, scrollState1, v6, v7, f1, q1, p2, p1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final p $divider;
                final float $edgePadding;
                final q $indicator;
                final w $modifier;
                final ScrollState $scrollState;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$selectedTabIndex = v;
                    this.$modifier = w0;
                    this.$scrollState = scrollState0;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$edgePadding = f;
                    this.$indicator = q0;
                    this.$divider = p0;
                    this.$tabs = p1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TabRowKt.SecondaryScrollableTabRow-qhFBPw4(this.$selectedTabIndex, this.$modifier, this.$scrollState, this.$containerColor, this.$contentColor, this.$edgePadding, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void SecondaryTabRow-pAZo6Ak(int v, w w0, long v1, long v2, q q0, p p0, p p1, o o0, int v3, int v4) {
        p p2;
        q q1;
        long v9;
        long v8;
        w w1;
        q q2;
        long v10;
        w w2;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(-1909540706);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(v1) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v2;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v2;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v2;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v5) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) == 0) {
                    v10 = v1;
                }
                else {
                    v10 = TabRowDefaults.INSTANCE.getSecondaryContainerColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v6 = TabRowDefaults.INSTANCE.getSecondaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                q2 = (v4 & 16) == 0 ? q0 : b.rememberComposableLambda(0x1116978D, true, new q(v) {
                    final int $selectedTabIndex;

                    {
                        this.$selectedTabIndex = v;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((z2)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(z2 z20, o o0, int v) {
                        if((v & 6) == 0) {
                            v |= (((v & 8) == 0 ? ((s)o0).changed(z20) : ((s)o0).changedInstance(z20)) ? 4 : 2);
                        }
                        if((v & 19) == 18 && ((s)o0).getSkipping()) {
                            ((s)o0).skipToGroupEnd();
                            return;
                        }
                        w w0 = z20.tabIndicatorOffset(w.Companion, this.$selectedTabIndex, false);
                        TabRowDefaults.INSTANCE.SecondaryIndicator-9IZ8Weo(w0, 0.0f, 0L, o0, 0xC00, 6);
                    }
                }, ((s)o1), 54);
                p2 = (v4 & 0x20) == 0 ? p0 : X.INSTANCE.getLambda-2$material3_release();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                w2 = w0;
                v10 = v1;
                q2 = q0;
                p2 = p0;
            }
            ((s)o1).endDefaults();
            TabRowKt.c(w2, v10, v6, q2, p2, p1, ((s)o1), v5 >> 3 & 0x7FFFE);
            w1 = w2;
            v8 = v10;
            q1 = q2;
            v9 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v8 = v1;
            v9 = v6;
            q1 = q0;
            p2 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, v8, v9, q1, p2, p1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final p $divider;
                final q $indicator;
                final w $modifier;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$selectedTabIndex = v;
                    this.$modifier = w0;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$indicator = q0;
                    this.$divider = p0;
                    this.$tabs = p1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TabRowKt.SecondaryTabRow-pAZo6Ak(this.$selectedTabIndex, this.$modifier, this.$containerColor, this.$contentColor, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void TabRow-pAZo6Ak(int v, w w0, long v1, long v2, q q0, p p0, p p1, o o0, int v3, int v4) {
        p p2;
        q q1;
        long v9;
        long v8;
        w w1;
        q q2;
        long v10;
        w w2;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xB885FCA6);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v5 |= ((v4 & 4) != 0 || !((s)o1).changed(v1) ? 0x80 : 0x100);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v2;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v2;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v2;
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v3 & 0x6000) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v5) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v4 & 2) == 0 ? w0 : w.Companion;
                if((v4 & 4) == 0) {
                    v10 = v1;
                }
                else {
                    v10 = TabRowDefaults.INSTANCE.getPrimaryContainerColor(((s)o1), 6);
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v6 = TabRowDefaults.INSTANCE.getPrimaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                q2 = (v4 & 16) == 0 ? q0 : b.rememberComposableLambda(0x85AFD601, true, new q(v) {
                    final int $selectedTabIndex;

                    {
                        this.$selectedTabIndex = v;
                        super(3);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        this.invoke(((List)object0), ((o)object1), ((Number)object2).intValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(List list0, o o0, int v) {
                        if(this.$selectedTabIndex < list0.size()) {
                            A2 a20 = (A2)list0.get(this.$selectedTabIndex);
                            w w0 = TabRowDefaults.INSTANCE.tabIndicatorOffset(w.Companion, a20);
                            TabRowDefaults.INSTANCE.SecondaryIndicator-9IZ8Weo(w0, 0.0f, 0L, o0, 0xC00, 6);
                        }
                    }
                }, ((s)o1), 54);
                p2 = (v4 & 0x20) == 0 ? p0 : X.INSTANCE.getLambda-3$material3_release();
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 4) != 0) {
                    v5 &= -897;
                }
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                w2 = w0;
                v10 = v1;
                q2 = q0;
                p2 = p0;
            }
            ((s)o1).endDefaults();
            TabRowKt.d(w2, v10, v6, q2, p2, p1, ((s)o1), v5 >> 3 & 0x7FFFE);
            w1 = w2;
            v8 = v10;
            q1 = q2;
            v9 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v8 = v1;
            v9 = v6;
            q1 = q0;
            p2 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(v, w1, v8, v9, q1, p2, p1, v3, v4) {
                final int $$changed;
                final int $$default;
                final long $containerColor;
                final long $contentColor;
                final p $divider;
                final q $indicator;
                final w $modifier;
                final int $selectedTabIndex;
                final p $tabs;

                {
                    this.$selectedTabIndex = v;
                    this.$modifier = w0;
                    this.$containerColor = v1;
                    this.$contentColor = v2;
                    this.$indicator = q0;
                    this.$divider = p0;
                    this.$tabs = p1;
                    this.$$changed = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    TabRowKt.TabRow-pAZo6Ak(this.$selectedTabIndex, this.$modifier, this.$containerColor, this.$contentColor, this.$indicator, this.$divider, this.$tabs, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(int v, w w0, long v1, long v2, float f, ScrollState scrollState0, q q0, p p0, p p1, o o0, int v3) {
        o o1 = ((s)o0).startRestartGroup(0xA0FB5A7D);
        int v4 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        if((v3 & 0x30) == 0) {
            v4 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v3 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(v2) ? 0x800 : 0x400);
        }
        if((v3 & 0x6000) == 0) {
            v4 |= (((s)o1).changed(f) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v3) == 0) {
            v4 |= (((s)o1).changed(scrollState0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v3) == 0) {
            v4 |= (((s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((v3 & 0xC00000) == 0) {
            v4 |= (((s)o1).changedInstance(p0) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v3) == 0) {
            v4 |= (((s)o1).changedInstance(p1) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v4) != 0x2492492 || !((s)o1).getSkipping()) {
            SurfaceKt.Surface-T9BRK9s(androidx.compose.ui.draw.f.clipToBounds(SelectableGroupKt.selectableGroup(ScrollKt.horizontalScroll$default(SizeKt.wrapContentSize$default(SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null), g.Companion.getCenterStart(), false, 2, null), scrollState0, false, null, false, 14, null))), null, v1, v2, 0.0f, 0.0f, null, b.rememberComposableLambda(1556158104, true, new TabRowKt.ScrollableTabRowImpl.1(scrollState0, p1, p0, f, v, q0), o1, 54), o1, v4 & 0x380 | 0xC00000 | v4 & 0x1C00, 0x72);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TabRowKt.ScrollableTabRowImpl.2(v, w0, v1, v2, f, scrollState0, q0, p0, p1, v3));
        }
    }

    public static final void access$ScrollableTabRowImpl-sKfQg0A(int v, w w0, long v1, long v2, float f, ScrollState scrollState0, q q0, p p0, p p1, o o0, int v3) {
        TabRowKt.a(v, w0, v1, v2, f, scrollState0, q0, p0, p1, o0, v3);
    }

    public static final void access$ScrollableTabRowWithSubcomposeImpl-qhFBPw4(int v, q q0, w w0, long v1, long v2, float f, p p0, p p1, ScrollState scrollState0, o o0, int v3, int v4) {
        TabRowKt.b(v, q0, w0, v1, v2, f, p0, p1, scrollState0, o0, v3, v4);
    }

    public static final void access$TabRowImpl-DTcfvLk(w w0, long v, long v1, q q0, p p0, p p1, o o0, int v2) {
        TabRowKt.c(w0, v, v1, q0, p0, p1, o0, v2);
    }

    public static final void access$TabRowWithSubcomposeImpl-DTcfvLk(w w0, long v, long v1, q q0, p p0, p p1, o o0, int v2) {
        TabRowKt.d(w0, v, v1, q0, p0, p1, o0, v2);
    }

    public static final float access$getScrollableTabRowMinimumTabWidth$p() {
        return TabRowKt.a;
    }

    public static final e access$getScrollableTabRowScrollSpec$p() {
        return TabRowKt.b;
    }

    public static final e access$getTabRowIndicatorSpec$p() {
        return TabRowKt.c;
    }

    public static final void b(int v, q q0, w w0, long v1, long v2, float f, p p0, p p1, ScrollState scrollState0, o o0, int v3, int v4) {
        p p2;
        long v9;
        float f1;
        long v8;
        w w1;
        p p3;
        float f2;
        int v10;
        long v11;
        int v7;
        long v6;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0xC70D99E5);
        if((v4 & 1) == 0) {
            v5 = (v3 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v3 : v3;
        }
        else {
            v5 = v3 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v3 & 0x30) == 0) {
            v5 |= (((s)o1).changedInstance(q0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v3 & 0x180) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x100 : 0x80);
        }
        if((v3 & 0xC00) == 0) {
            if((v4 & 8) == 0) {
                v6 = v1;
                v7 = ((s)o1).changed(v6) ? 0x800 : 0x400;
            }
            else {
                v6 = v1;
                v7 = 0x400;
            }
            v5 |= v7;
        }
        else {
            v6 = v1;
        }
        if((v3 & 0x6000) == 0) {
            v5 |= ((v4 & 16) != 0 || !((s)o1).changed(v2) ? 0x2000 : 0x4000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
        }
        else if((0x30000 & v3) == 0) {
            v5 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v3 & 0x180000) == 0) {
            v5 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((v4 & 0x80) != 0) {
            v5 |= 0xC00000;
        }
        else if((v3 & 0xC00000) == 0) {
            v5 |= (((s)o1).changedInstance(p1) ? 0x800000 : 0x400000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
        }
        else if((v3 & 0x6000000) == 0) {
            v5 |= (((s)o1).changed(scrollState0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v5) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v3 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w1 = (v4 & 4) == 0 ? w0 : w.Companion;
                if((v4 & 8) != 0) {
                    v6 = TabRowDefaults.INSTANCE.getPrimaryContainerColor(((s)o1), 6);
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) == 0) {
                    v11 = v2;
                }
                else {
                    v11 = TabRowDefaults.INSTANCE.getPrimaryContentColor(((s)o1), 6);
                    v5 &= 0xFFFF1FFF;
                }
                f2 = (v4 & 0x20) == 0 ? f : TabRowDefaults.INSTANCE.getScrollableTabRowEdgeStartPadding-D9Ej5fM();
                if((v4 & 0x40) == 0) {
                    v10 = v5;
                    v9 = v11;
                    p3 = p0;
                }
                else {
                    v10 = v5;
                    p3 = X.INSTANCE.getLambda-7$material3_release();
                    v9 = v11;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 8) != 0) {
                    v5 &= 0xFFFFE3FF;
                }
                if((v4 & 16) != 0) {
                    v5 &= 0xFFFF1FFF;
                }
                v10 = v5;
                w1 = w0;
                f2 = f;
                v9 = v2;
                p3 = p0;
            }
            ((s)o1).endDefaults();
            SurfaceKt.Surface-T9BRK9s(w1, null, v6, v9, 0.0f, 0.0f, null, b.rememberComposableLambda(0xA23E8AC0, true, new TabRowKt.ScrollableTabRowWithSubcomposeImpl.1(scrollState0, f2, p1, p3, q0, v), ((s)o1), 54), ((s)o1), v10 >> 6 & 14 | 0xC00000 | v10 >> 3 & 0x380 | v10 >> 3 & 0x1C00, 0x72);
            p2 = p3;
            f1 = f2;
            v8 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            v8 = v6;
            f1 = f;
            v9 = v2;
            p2 = p0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TabRowKt.ScrollableTabRowWithSubcomposeImpl.2(v, q0, w1, v8, v9, f1, p2, p1, scrollState0, v3, v4));
        }
    }

    public static final void c(w w0, long v, long v1, q q0, p p0, p p1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0x68C02F03);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            SurfaceKt.Surface-T9BRK9s(SelectableGroupKt.selectableGroup(w0), null, v, v1, 0.0f, 0.0f, null, b.rememberComposableLambda(-65106680, true, new TabRowKt.TabRowImpl.1(p1, p0, q0), o1, 54), o1, v3 << 3 & 0x380 | 0xC00000 | v3 << 3 & 0x1C00, 0x72);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TabRowKt.TabRowImpl.2(w0, v, v1, q0, p0, p1, v2));
        }
    }

    public static final void d(w w0, long v, long v1, q q0, p p0, p p1, o o0, int v2) {
        o o1 = ((s)o0).startRestartGroup(0xF668E09B);
        int v3 = (v2 & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v2 : v2;
        if((v2 & 0x30) == 0) {
            v3 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v3 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v3 |= (((s)o1).changedInstance(q0) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v3 |= (((s)o1).changedInstance(p0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v2) == 0) {
            v3 |= (((s)o1).changedInstance(p1) ? 0x20000 : 0x10000);
        }
        if((74899 & v3) != 74898 || !((s)o1).getSkipping()) {
            SurfaceKt.Surface-T9BRK9s(SelectableGroupKt.selectableGroup(w0), null, v, v1, 0.0f, 0.0f, null, b.rememberComposableLambda(0x9F93D1E0, true, new TabRowKt.TabRowWithSubcomposeImpl.1(p1, p0, q0), o1, 54), o1, v3 << 3 & 0x380 | 0xC00000 | v3 << 3 & 0x1C00, 0x72);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new TabRowKt.TabRowWithSubcomposeImpl.2(w0, v, v1, q0, p0, p1, v2));
        }
    }
}

