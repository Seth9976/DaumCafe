package androidx.compose.foundation.pager;

import U7.l;
import U7.r;
import W7.d;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.V;
import androidx.compose.foundation.gestures.snapping.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.q;
import androidx.compose.ui.w;
import kotlin.L;

public abstract class PagerKt {
    public static final void HorizontalPager-oI3XNZo(PagerState pagerState0, w w0, O0 o00, j j0, int v, float f, f f1, V v1, boolean z, boolean z1, l l0, a a0, p p0, r r0, o o0, int v2, int v3, int v4) {
        boolean z3;
        f f4;
        float f3;
        w w1;
        p p1;
        a a1;
        l l1;
        boolean z2;
        V v15;
        int v14;
        j j1;
        O0 o01;
        V v18;
        int v17;
        float f6;
        w w2;
        s s0;
        p p2;
        a a2;
        l l2;
        boolean z5;
        boolean z4;
        f f5;
        int v16;
        j j2;
        O0 o02;
        a a3;
        V v24;
        boolean z6;
        s s1;
        int v23;
        int v22;
        int v21;
        int v20;
        int v19;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v7;
        float f2;
        int v5;
        o o1 = ((s)o0).startRestartGroup(0x6F839C82);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o1).changed(pagerState0) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(j0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
            f2 = f;
        }
        else if((v2 & 0x30000) == 0) {
            f2 = f;
            v5 |= (((s)o1).changed(f2) ? 0x20000 : 0x10000);
        }
        else {
            f2 = f;
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(f1) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(v1) ? 0x400000 : 0x800000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
            v7 = v4 & 0x100;
        }
        else if((v2 & 0x6000000) == 0) {
            v7 = v4 & 0x100;
            v5 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        else {
            v7 = v4 & 0x100;
        }
        if((v4 & 0x200) == 0) {
            if((v2 & 0x30000000) == 0) {
                v9 = v4 & 0x200;
                v5 |= (((s)o1).changed(z1) ? 0x20000000 : 0x10000000);
            }
            else {
                v9 = v4 & 0x200;
            }
            v8 = v5;
        }
        else {
            v8 = v5 | 0x30000000;
            v9 = v4 & 0x200;
        }
        if((v4 & 0x400) == 0) {
            v10 = (v3 & 6) == 0 ? v3 | (((s)o1).changedInstance(l0) ? 4 : 2) : v3;
        }
        else {
            v10 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            v11 = v4 & 0x400;
            v10 |= ((v4 & 0x800) != 0 || !((s)o1).changedInstance(a0) ? 16 : 0x20);
        }
        else {
            v11 = v4 & 0x400;
        }
        if((v4 & 0x1000) == 0) {
            v12 = v4 & 0x1000;
            if((v3 & 0x180) == 0) {
                v10 |= (((s)o1).changed(p0) ? 0x100 : 0x80);
            }
        }
        else {
            v10 |= 0x180;
            v12 = v4 & 0x1000;
        }
        if((v4 & 0x2000) != 0) {
            v10 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            if(((s)o1).changedInstance(r0)) {
                v6 = 0x800;
            }
            v10 |= v6;
        }
        int v13 = v10;
        if((v8 & 306783379) != 306783378 || (v13 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 2) == 0 ? w0 : w.Companion;
                O0 o03 = (v4 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                j j3 = (v4 & 8) == 0 ? j0 : h.INSTANCE;
                if((v4 & 0x20) != 0) {
                    f2 = 0.0f;
                }
                f f7 = (v4 & 0x40) == 0 ? f1 : g.Companion.getCenterVertically();
                if((v4 & 0x80) == 0) {
                    s1 = (s)o1;
                    z6 = false;
                    v19 = v9;
                    v20 = v12;
                    v21 = v7;
                    v22 = v11;
                    v23 = v13;
                    v24 = v1;
                }
                else {
                    v19 = v9;
                    v20 = v12;
                    v21 = v7;
                    v22 = v11;
                    v23 = v13;
                    s1 = (s)o1;
                    z6 = false;
                    v24 = PagerDefaults.INSTANCE.flingBehavior(pagerState0, null, null, null, 0.0f, s1, v8 & 14 | 0x30000, 30);
                    v8 &= 0xFE3FFFFF;
                }
                if(v19 == 0) {
                    z6 = z1;
                }
                l l3 = v22 == 0 ? l0 : null;
                if((v4 & 0x800) == 0) {
                    s0 = s1;
                    a3 = a0;
                }
                else {
                    s0 = s1;
                    a3 = PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState0, Orientation.Horizontal, s0, v8 & 14 | 0x1B0);
                    v23 &= 0xFFFFFF8F;
                }
                if(v20 == 0) {
                    p2 = p0;
                    l2 = l3;
                    a2 = a3;
                }
                else {
                    l2 = l3;
                    a2 = a3;
                    p2 = androidx.compose.foundation.gestures.snapping.o.INSTANCE;
                }
                f6 = f2;
                f5 = f7;
                j2 = j3;
                o02 = o03;
                v16 = (v4 & 16) == 0 ? v : 0;
                z5 = z6;
                z4 = v21 == 0 ? z : true;
                w2 = w3;
                v13 = v23;
                v18 = v24;
                v17 = v8;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 0x80) != 0) {
                    v8 &= 0xFE3FFFFF;
                }
                if((v4 & 0x800) != 0) {
                    v13 &= 0xFFFFFF8F;
                }
                o02 = o00;
                j2 = j0;
                v16 = v;
                f5 = f1;
                z4 = z;
                z5 = z1;
                l2 = l0;
                a2 = a0;
                p2 = p0;
                s0 = (s)o1;
                w2 = w0;
                f6 = f2;
                v17 = v8;
                v18 = v1;
            }
            s0.endDefaults();
            LazyLayoutPagerKt.Pager-uYRUAWA(w2, pagerState0, o02, z5, Orientation.Horizontal, v18, z4, v16, f6, j2, a2, l2, g.Companion.getCenterHorizontally(), f5, p2, r0, s0, v17 >> 3 & 14 | 0x6000 | v17 << 3 & 0x70 | v17 & 0x380 | v17 >> 18 & 0x1C00 | 0x70000 & v17 >> 6 | v17 >> 6 & 0x380000 | 0x1C00000 & v17 << 9 | v17 << 9 & 0xE000000 | v17 << 18 & 0x70000000, v17 >> 9 & 0x1C00 | (v13 >> 3 & 14 | 0x180 | v13 << 3 & 0x70) | 0xE000 & v13 << 6 | v13 << 6 & 0x70000, 0);
            w1 = w2;
            o01 = o02;
            j1 = j2;
            v14 = v16;
            f3 = f6;
            f4 = f5;
            v15 = v18;
            z3 = z4;
            z2 = z5;
            l1 = l2;
            a1 = a2;
            p1 = p2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            o01 = o00;
            j1 = j0;
            v14 = v;
            v15 = v1;
            z2 = z1;
            l1 = l0;
            a1 = a0;
            p1 = p0;
            w1 = w0;
            f3 = f2;
            f4 = f1;
            z3 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(pagerState0, w1, o01, j1, v14, f3, f4, v15, z3, z2, l1, a1, p1, r0, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final int $beyondViewportPageCount;
                final O0 $contentPadding;
                final V $flingBehavior;
                final l $key;
                final w $modifier;
                final r $pageContent;
                final a $pageNestedScrollConnection;
                final j $pageSize;
                final float $pageSpacing;
                final boolean $reverseLayout;
                final p $snapPosition;
                final PagerState $state;
                final boolean $userScrollEnabled;
                final f $verticalAlignment;

                {
                    this.$state = pagerState0;
                    this.$modifier = w0;
                    this.$contentPadding = o00;
                    this.$pageSize = j0;
                    this.$beyondViewportPageCount = v;
                    this.$pageSpacing = f;
                    this.$verticalAlignment = f1;
                    this.$flingBehavior = v1;
                    this.$userScrollEnabled = z;
                    this.$reverseLayout = z1;
                    this.$key = l0;
                    this.$pageNestedScrollConnection = a0;
                    this.$snapPosition = p0;
                    this.$pageContent = r0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PagerKt.HorizontalPager-oI3XNZo(this.$state, this.$modifier, this.$contentPadding, this.$pageSize, this.$beyondViewportPageCount, this.$pageSpacing, this.$verticalAlignment, this.$flingBehavior, this.$userScrollEnabled, this.$reverseLayout, this.$key, this.$pageNestedScrollConnection, this.$snapPosition, this.$pageContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final void VerticalPager-oI3XNZo(PagerState pagerState0, w w0, O0 o00, j j0, int v, float f, e e0, V v1, boolean z, boolean z1, l l0, a a0, p p0, r r0, o o0, int v2, int v3, int v4) {
        boolean z3;
        e e1;
        float f2;
        w w1;
        p p1;
        a a1;
        l l1;
        boolean z2;
        V v15;
        int v14;
        j j1;
        O0 o01;
        V v18;
        int v17;
        float f3;
        w w2;
        s s0;
        p p2;
        a a2;
        l l2;
        boolean z5;
        boolean z4;
        e e2;
        int v16;
        j j2;
        O0 o02;
        a a3;
        V v24;
        boolean z6;
        s s1;
        int v23;
        int v22;
        int v21;
        int v20;
        int v19;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v7;
        float f1;
        int v5;
        o o1 = ((s)o0).startRestartGroup(909160706);
        if((v4 & 1) == 0) {
            v5 = (v2 & 6) == 0 ? (((s)o1).changed(pagerState0) ? 4 : 2) | v2 : v2;
        }
        else {
            v5 = v2 | 6;
        }
        if((v4 & 2) != 0) {
            v5 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v5 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v4 & 4) != 0) {
            v5 |= 0x180;
        }
        else if((v2 & 0x180) == 0) {
            v5 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        int v6 = 0x400;
        if((v4 & 8) != 0) {
            v5 |= 0xC00;
        }
        else if((v2 & 0xC00) == 0) {
            v5 |= (((s)o1).changed(j0) ? 0x800 : 0x400);
        }
        if((v4 & 16) != 0) {
            v5 |= 0x6000;
        }
        else if((v2 & 0x6000) == 0) {
            v5 |= (((s)o1).changed(v) ? 0x4000 : 0x2000);
        }
        if((v4 & 0x20) != 0) {
            v5 |= 0x30000;
            f1 = f;
        }
        else if((v2 & 0x30000) == 0) {
            f1 = f;
            v5 |= (((s)o1).changed(f1) ? 0x20000 : 0x10000);
        }
        else {
            f1 = f;
        }
        if((v4 & 0x40) != 0) {
            v5 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v5 |= (((s)o1).changed(e0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v2) == 0) {
            v5 |= ((v4 & 0x80) != 0 || !((s)o1).changed(v1) ? 0x400000 : 0x800000);
        }
        if((v4 & 0x100) != 0) {
            v5 |= 0x6000000;
            v7 = v4 & 0x100;
        }
        else if((v2 & 0x6000000) == 0) {
            v7 = v4 & 0x100;
            v5 |= (((s)o1).changed(z) ? 0x4000000 : 0x2000000);
        }
        else {
            v7 = v4 & 0x100;
        }
        if((v4 & 0x200) == 0) {
            if((v2 & 0x30000000) == 0) {
                v9 = v4 & 0x200;
                v5 |= (((s)o1).changed(z1) ? 0x20000000 : 0x10000000);
            }
            else {
                v9 = v4 & 0x200;
            }
            v8 = v5;
        }
        else {
            v8 = v5 | 0x30000000;
            v9 = v4 & 0x200;
        }
        if((v4 & 0x400) == 0) {
            v10 = (v3 & 6) == 0 ? v3 | (((s)o1).changedInstance(l0) ? 4 : 2) : v3;
        }
        else {
            v10 = v3 | 6;
        }
        if((v3 & 0x30) == 0) {
            v11 = v4 & 0x400;
            v10 |= ((v4 & 0x800) != 0 || !((s)o1).changedInstance(a0) ? 16 : 0x20);
        }
        else {
            v11 = v4 & 0x400;
        }
        if((v4 & 0x1000) == 0) {
            v12 = v4 & 0x1000;
            if((v3 & 0x180) == 0) {
                v10 |= (((s)o1).changed(p0) ? 0x100 : 0x80);
            }
        }
        else {
            v10 |= 0x180;
            v12 = v4 & 0x1000;
        }
        if((v4 & 0x2000) != 0) {
            v10 |= 0xC00;
        }
        else if((v3 & 0xC00) == 0) {
            if(((s)o1).changedInstance(r0)) {
                v6 = 0x800;
            }
            v10 |= v6;
        }
        int v13 = v10;
        if((v8 & 306783379) != 306783378 || (v13 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v4 & 2) == 0 ? w0 : w.Companion;
                O0 o03 = (v4 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                j j3 = (v4 & 8) == 0 ? j0 : h.INSTANCE;
                if((v4 & 0x20) != 0) {
                    f1 = 0.0f;
                }
                e e3 = (v4 & 0x40) == 0 ? e0 : g.Companion.getCenterHorizontally();
                if((v4 & 0x80) == 0) {
                    s1 = (s)o1;
                    z6 = false;
                    v19 = v9;
                    v20 = v12;
                    v21 = v7;
                    v22 = v11;
                    v23 = v13;
                    v24 = v1;
                }
                else {
                    v19 = v9;
                    v20 = v12;
                    v21 = v7;
                    v22 = v11;
                    v23 = v13;
                    s1 = (s)o1;
                    z6 = false;
                    v24 = PagerDefaults.INSTANCE.flingBehavior(pagerState0, null, null, null, 0.0f, s1, v8 & 14 | 0x30000, 30);
                    v8 &= 0xFE3FFFFF;
                }
                if(v19 == 0) {
                    z6 = z1;
                }
                l l3 = v22 == 0 ? l0 : null;
                if((v4 & 0x800) == 0) {
                    s0 = s1;
                    a3 = a0;
                }
                else {
                    s0 = s1;
                    a3 = PagerDefaults.INSTANCE.pageNestedScrollConnection(pagerState0, Orientation.Vertical, s0, v8 & 14 | 0x1B0);
                    v23 &= 0xFFFFFF8F;
                }
                if(v20 == 0) {
                    p2 = p0;
                    l2 = l3;
                    a2 = a3;
                }
                else {
                    l2 = l3;
                    a2 = a3;
                    p2 = androidx.compose.foundation.gestures.snapping.o.INSTANCE;
                }
                f3 = f1;
                e2 = e3;
                j2 = j3;
                o02 = o03;
                v16 = (v4 & 16) == 0 ? v : 0;
                z5 = z6;
                z4 = v21 == 0 ? z : true;
                w2 = w3;
                v13 = v23;
                v18 = v24;
                v17 = v8;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v4 & 0x80) != 0) {
                    v8 &= 0xFE3FFFFF;
                }
                if((v4 & 0x800) != 0) {
                    v13 &= 0xFFFFFF8F;
                }
                o02 = o00;
                j2 = j0;
                v16 = v;
                e2 = e0;
                z4 = z;
                z5 = z1;
                l2 = l0;
                a2 = a0;
                p2 = p0;
                s0 = (s)o1;
                w2 = w0;
                f3 = f1;
                v17 = v8;
                v18 = v1;
            }
            s0.endDefaults();
            LazyLayoutPagerKt.Pager-uYRUAWA(w2, pagerState0, o02, z5, Orientation.Vertical, v18, z4, v16, f3, j2, a2, l2, e2, g.Companion.getCenterVertically(), p2, r0, s0, v17 >> 3 & 14 | 0x6000 | v17 << 3 & 0x70 | v17 & 0x380 | v17 >> 18 & 0x1C00 | 0x70000 & v17 >> 6 | v17 >> 6 & 0x380000 | 0x1C00000 & v17 << 9 | v17 << 9 & 0xE000000 | v17 << 18 & 0x70000000, v17 >> 12 & 0x380 | (v13 >> 3 & 14 | 0xC00 | v13 << 3 & 0x70) | 0xE000 & v13 << 6 | v13 << 6 & 0x70000, 0);
            w1 = w2;
            o01 = o02;
            j1 = j2;
            v14 = v16;
            f2 = f3;
            e1 = e2;
            v15 = v18;
            z3 = z4;
            z2 = z5;
            l1 = l2;
            a1 = a2;
            p1 = p2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            o01 = o00;
            j1 = j0;
            v14 = v;
            v15 = v1;
            z2 = z1;
            l1 = l0;
            a1 = a0;
            p1 = p0;
            w1 = w0;
            f2 = f1;
            e1 = e0;
            z3 = z;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(pagerState0, w1, o01, j1, v14, f2, e1, v15, z3, z2, l1, a1, p1, r0, v2, v3, v4) {
                final int $$changed;
                final int $$changed1;
                final int $$default;
                final int $beyondViewportPageCount;
                final O0 $contentPadding;
                final V $flingBehavior;
                final e $horizontalAlignment;
                final l $key;
                final w $modifier;
                final r $pageContent;
                final a $pageNestedScrollConnection;
                final j $pageSize;
                final float $pageSpacing;
                final boolean $reverseLayout;
                final p $snapPosition;
                final PagerState $state;
                final boolean $userScrollEnabled;

                {
                    this.$state = pagerState0;
                    this.$modifier = w0;
                    this.$contentPadding = o00;
                    this.$pageSize = j0;
                    this.$beyondViewportPageCount = v;
                    this.$pageSpacing = f;
                    this.$horizontalAlignment = e0;
                    this.$flingBehavior = v1;
                    this.$userScrollEnabled = z;
                    this.$reverseLayout = z1;
                    this.$key = l0;
                    this.$pageNestedScrollConnection = a0;
                    this.$snapPosition = p0;
                    this.$pageContent = r0;
                    this.$$changed = v2;
                    this.$$changed1 = v3;
                    this.$$default = v4;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    PagerKt.VerticalPager-oI3XNZo(this.$state, this.$modifier, this.$contentPadding, this.$pageSize, this.$beyondViewportPageCount, this.$pageSpacing, this.$horizontalAlignment, this.$flingBehavior, this.$userScrollEnabled, this.$reverseLayout, this.$key, this.$pageNestedScrollConnection, this.$snapPosition, this.$pageContent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$changed1 & -920350135 | ((0x24924924 & this.$$changed1) >> 1 | 306783378 & this.$$changed1) | (306783378 & this.$$changed1) << 1 & (0x24924924 & this.$$changed1), this.$$default);
                }
            });
        }
    }

    public static final boolean access$pagerSemantics$performBackwardPaging(PagerState pagerState0, kotlinx.coroutines.V v0) {
        if(pagerState0.getCanScrollBackward()) {
            kotlinx.coroutines.l.launch$default(v0, null, null, new PagerKt.pagerSemantics.performBackwardPaging.1(pagerState0, null), 3, null);
            return true;
        }
        return false;
    }

    public static final boolean access$pagerSemantics$performForwardPaging(PagerState pagerState0, kotlinx.coroutines.V v0) {
        if(pagerState0.getCanScrollForward()) {
            kotlinx.coroutines.l.launch$default(v0, null, null, new PagerKt.pagerSemantics.performForwardPaging.1(pagerState0, null), 3, null);
            return true;
        }
        return false;
    }

    public static final int currentPageOffset(p p0, int v, int v1, int v2, int v3, int v4, int v5, float f, int v6) {
        return d.roundToInt(((float)p0.position(v, v1, v3, v4, v5, v6)) - f * ((float)(v1 + v2)));
    }

    public static final w pagerSemantics(w w0, PagerState pagerState0, boolean z, kotlinx.coroutines.V v0, boolean z1) {
        if(z1) {
            androidx.compose.foundation.pager.PagerKt.pagerSemantics.1 pagerKt$pagerSemantics$10 = new l(z, pagerState0, v0) {
                final boolean $isVertical;
                final kotlinx.coroutines.V $scope;
                final PagerState $state;

                {
                    this.$isVertical = z;
                    this.$state = pagerState0;
                    this.$scope = v0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((androidx.compose.ui.semantics.w)object0));
                    return L.INSTANCE;
                }

                public final void invoke(androidx.compose.ui.semantics.w w0) {
                    if(this.$isVertical) {
                        SemanticsPropertiesKt.pageUp$default(w0, null, new U7.a(this.$scope) {
                            final kotlinx.coroutines.V $scope;
                            final PagerState $state;

                            {
                                this.$state = pagerState0;
                                this.$scope = v0;
                                super(0);
                            }

                            public final Boolean invoke() {
                                return Boolean.valueOf(PagerKt.access$pagerSemantics$performBackwardPaging(this.$state, this.$scope));
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        }, 1, null);
                        SemanticsPropertiesKt.pageDown$default(w0, null, new U7.a(this.$scope) {
                            final kotlinx.coroutines.V $scope;
                            final PagerState $state;

                            {
                                this.$state = pagerState0;
                                this.$scope = v0;
                                super(0);
                            }

                            public final Boolean invoke() {
                                return Boolean.valueOf(PagerKt.access$pagerSemantics$performForwardPaging(this.$state, this.$scope));
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        }, 1, null);
                        return;
                    }
                    SemanticsPropertiesKt.pageLeft$default(w0, null, new U7.a(this.$scope) {
                        final kotlinx.coroutines.V $scope;
                        final PagerState $state;

                        {
                            this.$state = pagerState0;
                            this.$scope = v0;
                            super(0);
                        }

                        public final Boolean invoke() {
                            return Boolean.valueOf(PagerKt.access$pagerSemantics$performBackwardPaging(this.$state, this.$scope));
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    }, 1, null);
                    SemanticsPropertiesKt.pageRight$default(w0, null, new U7.a(this.$scope) {
                        final kotlinx.coroutines.V $scope;
                        final PagerState $state;

                        {
                            this.$state = pagerState0;
                            this.$scope = v0;
                            super(0);
                        }

                        public final Boolean invoke() {
                            return Boolean.valueOf(PagerKt.access$pagerSemantics$performForwardPaging(this.$state, this.$scope));
                        }

                        @Override  // U7.a
                        public Object invoke() {
                            return this.invoke();
                        }
                    }, 1, null);
                }
            };
            return w0.then(q.semantics$default(w.Companion, false, pagerKt$pagerSemantics$10, 1, null));
        }
        return w0.then(w.Companion);
    }
}

