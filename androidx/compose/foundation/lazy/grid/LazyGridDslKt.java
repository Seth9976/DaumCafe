package androidx.compose.foundation.lazy.grid;

import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.s;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class LazyGridDslKt {
    public static final void LazyHorizontalGrid(d d0, w w0, LazyGridState lazyGridState0, O0 o00, boolean z, s s0, A a0, E e0, boolean z1, l l0, o o0, int v, int v1) {
        boolean z4;
        E e1;
        O0 o01;
        boolean z3;
        w w1;
        A a1;
        s s1;
        LazyGridState lazyGridState1;
        boolean z5;
        A a2;
        O0 o02;
        int v3;
        E e2;
        s s2;
        LazyGridState lazyGridState2;
        w w2;
        boolean z2;
        int v2;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(2123608858);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(d0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((androidx.compose.runtime.s)o1).changed(lazyGridState0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z2 = z;
        }
        else if((v & 0x6000) == 0) {
            z2 = z;
            v2 |= (((androidx.compose.runtime.s)o1).changed(z2) ? 0x4000 : 0x2000);
        }
        else {
            z2 = z;
        }
        if((v & 0x30000) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((androidx.compose.runtime.s)o1).changed(s0) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(a0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((androidx.compose.runtime.s)o1).changed(e0) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(z1) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(l0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startDefaults();
            if((v & 1) == 0 || ((androidx.compose.runtime.s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    lazyGridState2 = lazyGridState0;
                }
                else {
                    lazyGridState2 = LazyGridStateKt.rememberLazyGridState(0, 0, ((androidx.compose.runtime.s)o1), 0, 3);
                    v2 &= -897;
                }
                o02 = (v1 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 16) != 0) {
                    z2 = false;
                }
                if((v1 & 0x20) == 0) {
                    s2 = s0;
                }
                else {
                    s2 = z2 ? Arrangement.INSTANCE.getEnd() : Arrangement.INSTANCE.getStart();
                    v2 &= 0xFFF8FFFF;
                }
                a2 = (v1 & 0x40) == 0 ? a0 : Arrangement.INSTANCE.getTop();
                if((v1 & 0x80) == 0) {
                    e2 = e0;
                }
                else {
                    e2 = M.INSTANCE.flingBehavior(((androidx.compose.runtime.s)o1), 6);
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) == 0) {
                    v3 = v2;
                    z5 = z1;
                }
                else {
                    v3 = v2;
                    z5 = true;
                }
            }
            else {
                ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                lazyGridState2 = lazyGridState0;
                s2 = s0;
                e2 = e0;
                v3 = v2;
                o02 = o00;
                a2 = a0;
                z5 = z1;
            }
            ((androidx.compose.runtime.s)o1).endDefaults();
            int v4 = v3 & 14 | v3 >> 15 & 0x70 | v3 >> 3 & 0x380;
            int v5 = ((v4 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o1).changed(d0)) && (v4 & 6) != 4 ? 0 : 1;
            int v6 = ((v4 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o1).changed(a2)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            int v7 = ((v4 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o1).changed(o02)) && (v4 & 0x180) != 0x100 ? 0 : 1;
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((v5 | v6 | v7) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new f(new LazyGridDslKt.rememberRowHeightSums.1.1(o02, d0, a2));
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            LazyGridKt.LazyGrid(w2, lazyGridState2, ((androidx.compose.foundation.lazy.grid.E)object0), o02, z2, false, e2, z5, a2, s2, l0, ((androidx.compose.runtime.s)o1), v3 >> 3 & 14 | 0x30000 | v3 >> 3 & 0x70 | v3 & 0x1C00 | 0xE000 & v3 | 0x380000 & v3 >> 3 | 0x1C00000 & v3 >> 3 | v3 << 6 & 0xE000000 | v3 << 12 & 0x70000000, v3 >> 27 & 14, 0);
            w1 = w2;
            o01 = o02;
            z3 = z2;
            a1 = a2;
            e1 = e2;
            z4 = z5;
            lazyGridState1 = lazyGridState2;
            s1 = s2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            lazyGridState1 = lazyGridState0;
            s1 = s0;
            a1 = a0;
            w1 = w0;
            z3 = z2;
            o01 = o00;
            e1 = e0;
            z4 = z1;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, w1, lazyGridState1, o01, z3, s1, a1, e1, z4, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final s $horizontalArrangement;
                final w $modifier;
                final boolean $reverseLayout;
                final d $rows;
                final LazyGridState $state;
                final boolean $userScrollEnabled;
                final A $verticalArrangement;

                {
                    this.$rows = d0;
                    this.$modifier = w0;
                    this.$state = lazyGridState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$horizontalArrangement = s0;
                    this.$verticalArrangement = a0;
                    this.$flingBehavior = e0;
                    this.$userScrollEnabled = z1;
                    this.$content = l0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyGridDslKt.LazyHorizontalGrid(this.$rows, this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$horizontalArrangement, this.$verticalArrangement, this.$flingBehavior, this.$userScrollEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LazyVerticalGrid(d d0, w w0, LazyGridState lazyGridState0, O0 o00, boolean z, A a0, s s0, E e0, boolean z1, l l0, o o0, int v, int v1) {
        boolean z4;
        E e1;
        O0 o01;
        boolean z3;
        w w1;
        s s1;
        A a1;
        LazyGridState lazyGridState1;
        boolean z5;
        s s2;
        O0 o02;
        int v3;
        E e2;
        A a2;
        LazyGridState lazyGridState2;
        w w2;
        boolean z2;
        int v2;
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x588990D0);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(d0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((androidx.compose.runtime.s)o1).changed(lazyGridState0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            z2 = z;
        }
        else if((v & 0x6000) == 0) {
            z2 = z;
            v2 |= (((androidx.compose.runtime.s)o1).changed(z2) ? 0x4000 : 0x2000);
        }
        else {
            z2 = z;
        }
        if((v & 0x30000) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((androidx.compose.runtime.s)o1).changed(a0) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(s0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((androidx.compose.runtime.s)o1).changed(e0) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(z1) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(l0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startDefaults();
            if((v & 1) == 0 || ((androidx.compose.runtime.s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    lazyGridState2 = lazyGridState0;
                }
                else {
                    lazyGridState2 = LazyGridStateKt.rememberLazyGridState(0, 0, ((androidx.compose.runtime.s)o1), 0, 3);
                    v2 &= -897;
                }
                o02 = (v1 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 16) != 0) {
                    z2 = false;
                }
                if((v1 & 0x20) == 0) {
                    a2 = a0;
                }
                else {
                    a2 = z2 ? Arrangement.INSTANCE.getBottom() : Arrangement.INSTANCE.getTop();
                    v2 &= 0xFFF8FFFF;
                }
                s2 = (v1 & 0x40) == 0 ? s0 : Arrangement.INSTANCE.getStart();
                if((v1 & 0x80) == 0) {
                    e2 = e0;
                }
                else {
                    e2 = M.INSTANCE.flingBehavior(((androidx.compose.runtime.s)o1), 6);
                    v2 &= 0xFE3FFFFF;
                }
                if((v1 & 0x100) == 0) {
                    v3 = v2;
                    z5 = z1;
                }
                else {
                    v3 = v2;
                    z5 = true;
                }
            }
            else {
                ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                lazyGridState2 = lazyGridState0;
                a2 = a0;
                e2 = e0;
                v3 = v2;
                o02 = o00;
                s2 = s0;
                z5 = z1;
            }
            ((androidx.compose.runtime.s)o1).endDefaults();
            int v4 = v3 & 14 | v3 >> 15 & 0x70 | v3 >> 3 & 0x380;
            int v5 = ((v4 & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o1).changed(d0)) && (v4 & 6) != 4 ? 0 : 1;
            int v6 = ((v4 & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o1).changed(s2)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            int v7 = ((v4 & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o1).changed(o02)) && (v4 & 0x180) != 0x100 ? 0 : 1;
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((v5 | v6 | v7) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new f(new LazyGridDslKt.rememberColumnWidthSums.1.1(o02, d0, s2));
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            LazyGridKt.LazyGrid(w2, lazyGridState2, ((androidx.compose.foundation.lazy.grid.E)object0), o02, z2, true, e2, z5, a2, s2, l0, ((androidx.compose.runtime.s)o1), v3 >> 3 & 14 | 0x30000 | v3 >> 3 & 0x70 | v3 & 0x1C00 | 0xE000 & v3 | 0x380000 & v3 >> 3 | 0x1C00000 & v3 >> 3 | 0xE000000 & v3 << 9 | v3 << 9 & 0x70000000, v3 >> 27 & 14, 0);
            w1 = w2;
            o01 = o02;
            z3 = z2;
            s1 = s2;
            e1 = e2;
            z4 = z5;
            lazyGridState1 = lazyGridState2;
            a1 = a2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            lazyGridState1 = lazyGridState0;
            a1 = a0;
            s1 = s0;
            w1 = w0;
            z3 = z2;
            o01 = o00;
            e1 = e0;
            z4 = z1;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, w1, lazyGridState1, o01, z3, a1, s1, e1, z4, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final d $columns;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final s $horizontalArrangement;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyGridState $state;
                final boolean $userScrollEnabled;
                final A $verticalArrangement;

                {
                    this.$columns = d0;
                    this.$modifier = w0;
                    this.$state = lazyGridState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$verticalArrangement = a0;
                    this.$horizontalArrangement = s0;
                    this.$flingBehavior = e0;
                    this.$userScrollEnabled = z1;
                    this.$content = l0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    LazyGridDslKt.LazyVerticalGrid(this.$columns, this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$verticalArrangement, this.$horizontalArrangement, this.$flingBehavior, this.$userScrollEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final List access$calculateCellsCrossAxisSizeImpl(int v, int v1, int v2) {
        int v3 = v - (v1 - 1) * v2;
        List list0 = new ArrayList(v1);
        for(int v4 = 0; v4 < v1; ++v4) {
            ((ArrayList)list0).add(((int)((v4 >= v3 % v1 ? 0 : 1) + v3 / v1)));
        }
        return list0;
    }

    public static final void items(LazyGridScope lazyGridScope0, List list0, l l0, p p0, l l1, r r0) {
        int v = list0.size();
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.3 lazyGridDslKt$items$30 = null;
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.2 lazyGridDslKt$items$20 = l0 == null ? null : new l(l0, list0) {
            final List $items;
            final l $key;

            {
                this.$key = l0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$key.invoke(object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        if(p0 != null) {
            lazyGridDslKt$items$30 = new p(p0, list0) {
                final List $items;
                final p $span;

                {
                    this.$span = p0;
                    this.$items = list0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return e.box-impl(this.invoke-_-orMbw(((q)object0), ((Number)object1).intValue()));
                }

                public final long invoke-_-orMbw(q q0, int v) {
                    Object object0 = this.$items.get(v);
                    return ((e)this.$span.invoke(q0, object0)).unbox-impl();
                }
            };
        }
        ((LazyGridIntervalContent)lazyGridScope0).items(v, lazyGridDslKt$items$20, lazyGridDslKt$items$30, new l(l1, list0) {
            final l $contentType;
            final List $items;

            {
                this.$contentType = l0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$contentType.invoke(object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(0x29B3C0FE, true, new r(r0, list0) {
            final r $itemContent;
            final List $items;

            {
                this.$itemContent = r0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                int v2 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(o0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o1).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((androidx.compose.runtime.s)o1).getSkipping()) {
                    ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(o0, object0, o1, ((int)(v2 & 14)));
            }
        }));
    }

    public static final void items(LazyGridScope lazyGridScope0, Object[] arr_object, l l0, p p0, l l1, r r0) {
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.8 lazyGridDslKt$items$80 = null;
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.7 lazyGridDslKt$items$70 = l0 == null ? null : new l(l0, arr_object) {
            final Object[] $items;
            final l $key;

            {
                this.$key = l0;
                this.$items = arr_object;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$key.invoke(this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        if(p0 != null) {
            lazyGridDslKt$items$80 = new p(p0, arr_object) {
                final Object[] $items;
                final p $span;

                {
                    this.$span = p0;
                    this.$items = arr_object;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return e.box-impl(this.invoke-_-orMbw(((q)object0), ((Number)object1).intValue()));
                }

                public final long invoke-_-orMbw(q q0, int v) {
                    return ((e)this.$span.invoke(q0, this.$items[v])).unbox-impl();
                }
            };
        }
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.9 lazyGridDslKt$items$90 = new l(l1, arr_object) {
            final l $contentType;
            final Object[] $items;

            {
                this.$contentType = l0;
                this.$items = arr_object;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$contentType.invoke(this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        a a0 = b.composableLambdaInstance(407562193, true, new r(r0, arr_object) {
            final r $itemContent;
            final Object[] $items;

            {
                this.$itemContent = r0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                int v2 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(o0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o1).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((androidx.compose.runtime.s)o1).getSkipping()) {
                    ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(o0, this.$items[v], o1, ((int)(v2 & 14)));
            }
        });
        ((LazyGridIntervalContent)lazyGridScope0).items(arr_object.length, lazyGridDslKt$items$70, lazyGridDslKt$items$80, lazyGridDslKt$items$90, a0);
    }

    public static void items$default(LazyGridScope lazyGridScope0, List list0, l l0, p p0, l l1, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.3 lazyGridDslKt$items$30 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            p0 = null;
        }
        if((v & 8) != 0) {
            l1 = androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.1.INSTANCE;
        }
        int v1 = list0.size();
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.2 lazyGridDslKt$items$20 = l0 == null ? null : new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.2(l0, list0);
        if(p0 != null) {
            lazyGridDslKt$items$30 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.3(p0, list0);
        }
        ((LazyGridIntervalContent)lazyGridScope0).items(v1, lazyGridDslKt$items$20, lazyGridDslKt$items$30, new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.4(l1, list0), b.composableLambdaInstance(0x29B3C0FE, true, new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.5(r0, list0)));

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.1.INSTANCE = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.1();
            }

            public androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }

    }

    public static void items$default(LazyGridScope lazyGridScope0, Object[] arr_object, l l0, p p0, l l1, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.8 lazyGridDslKt$items$80 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            p0 = null;
        }
        if((v & 8) != 0) {
            l1 = androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.6.INSTANCE;
        }
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.7 lazyGridDslKt$items$70 = l0 == null ? null : new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.7(l0, arr_object);
        if(p0 != null) {
            lazyGridDslKt$items$80 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.8(p0, arr_object);
        }
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.9 lazyGridDslKt$items$90 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.9(l1, arr_object);
        a a0 = b.composableLambdaInstance(407562193, true, new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.10(r0, arr_object));
        ((LazyGridIntervalContent)lazyGridScope0).items(arr_object.length, lazyGridDslKt$items$70, lazyGridDslKt$items$80, lazyGridDslKt$items$90, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.6 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.6 INSTANCE;

            static {
                androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.6.INSTANCE = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.6();
            }

            public androidx.compose.foundation.lazy.grid.LazyGridDslKt.items.6() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }

    }

    public static final void itemsIndexed(LazyGridScope lazyGridScope0, List list0, p p0, U7.q q0, p p1, U7.s s0) {
        int v = list0.size();
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.3 lazyGridDslKt$itemsIndexed$30 = null;
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.2 lazyGridDslKt$itemsIndexed$20 = p0 == null ? null : new l(p0, list0) {
            final List $items;
            final p $key;

            {
                this.$key = p0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$key.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        if(q0 != null) {
            lazyGridDslKt$itemsIndexed$30 = new p(q0, list0) {
                final List $items;
                final U7.q $span;

                {
                    this.$span = q0;
                    this.$items = list0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return e.box-impl(this.invoke-_-orMbw(((q)object0), ((Number)object1).intValue()));
                }

                public final long invoke-_-orMbw(q q0, int v) {
                    Object object0 = this.$items.get(v);
                    return ((e)this.$span.invoke(q0, v, object0)).unbox-impl();
                }
            };
        }
        ((LazyGridIntervalContent)lazyGridScope0).items(v, lazyGridDslKt$itemsIndexed$20, lazyGridDslKt$itemsIndexed$30, new l(p1, list0) {
            final p $contentType;
            final List $items;

            {
                this.$contentType = p0;
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items.get(v);
                return this.$contentType.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(0x49456F69, true, new r(s0, list0) {
            final U7.s $itemContent;
            final List $items;

            {
                this.$itemContent = s0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                int v2 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(o0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o1).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((androidx.compose.runtime.s)o1).getSkipping()) {
                    ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(o0, v, object0, o1, ((int)(v2 & 0x7E)));
            }
        }));
    }

    public static final void itemsIndexed(LazyGridScope lazyGridScope0, Object[] arr_object, p p0, U7.q q0, p p1, U7.s s0) {
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.8 lazyGridDslKt$itemsIndexed$80 = null;
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.7 lazyGridDslKt$itemsIndexed$70 = p0 == null ? null : new l(p0, arr_object) {
            final Object[] $items;
            final p $key;

            {
                this.$key = p0;
                this.$items = arr_object;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$key.invoke(v, this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        if(q0 != null) {
            lazyGridDslKt$itemsIndexed$80 = new p(q0, arr_object) {
                final Object[] $items;
                final U7.q $span;

                {
                    this.$span = q0;
                    this.$items = arr_object;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return e.box-impl(this.invoke-_-orMbw(((q)object0), ((Number)object1).intValue()));
                }

                public final long invoke-_-orMbw(q q0, int v) {
                    return ((e)this.$span.invoke(q0, v, this.$items[v])).unbox-impl();
                }
            };
        }
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.9 lazyGridDslKt$itemsIndexed$90 = new l(p1, arr_object) {
            final p $contentType;
            final Object[] $items;

            {
                this.$contentType = p0;
                this.$items = arr_object;
                super(1);
            }

            public final Object invoke(int v) {
                return this.$contentType.invoke(v, this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        a a0 = b.composableLambdaInstance(0xC9AC493E, true, new r(s0, arr_object) {
            final U7.s $itemContent;
            final Object[] $items;

            {
                this.$itemContent = s0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.grid.o)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.grid.o o0, int v, o o1, int v1) {
                int v2 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(o0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o1).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((androidx.compose.runtime.s)o1).getSkipping()) {
                    ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(o0, v, this.$items[v], o1, ((int)(v2 & 0x7E)));
            }
        });
        ((LazyGridIntervalContent)lazyGridScope0).items(arr_object.length, lazyGridDslKt$itemsIndexed$70, lazyGridDslKt$itemsIndexed$80, lazyGridDslKt$itemsIndexed$90, a0);
    }

    public static void itemsIndexed$default(LazyGridScope lazyGridScope0, List list0, p p0, U7.q q0, p p1, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.3 lazyGridDslKt$itemsIndexed$30 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            q0 = null;
        }
        if((v & 8) != 0) {
            p1 = androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.1.INSTANCE;
        }
        int v1 = list0.size();
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.2 lazyGridDslKt$itemsIndexed$20 = p0 == null ? null : new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.2(p0, list0);
        if(q0 != null) {
            lazyGridDslKt$itemsIndexed$30 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.3(q0, list0);
        }
        ((LazyGridIntervalContent)lazyGridScope0).items(v1, lazyGridDslKt$itemsIndexed$20, lazyGridDslKt$itemsIndexed$30, new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.4(p1, list0), b.composableLambdaInstance(0x49456F69, true, new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.5(s0, list0)));

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.1 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.1.INSTANCE = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.1();
            }

            public androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), object1);
            }

            public final Void invoke(int v, Object object0) {
                return null;
            }
        }

    }

    public static void itemsIndexed$default(LazyGridScope lazyGridScope0, Object[] arr_object, p p0, U7.q q0, p p1, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.8 lazyGridDslKt$itemsIndexed$80 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            q0 = null;
        }
        if((v & 8) != 0) {
            p1 = androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.6.INSTANCE;
        }
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.7 lazyGridDslKt$itemsIndexed$70 = p0 == null ? null : new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.7(p0, arr_object);
        if(q0 != null) {
            lazyGridDslKt$itemsIndexed$80 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.8(q0, arr_object);
        }
        androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.9 lazyGridDslKt$itemsIndexed$90 = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.9(p1, arr_object);
        a a0 = b.composableLambdaInstance(0xC9AC493E, true, new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.10(s0, arr_object));
        ((LazyGridIntervalContent)lazyGridScope0).items(arr_object.length, lazyGridDslKt$itemsIndexed$70, lazyGridDslKt$itemsIndexed$80, lazyGridDslKt$itemsIndexed$90, a0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.6 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.6 INSTANCE;

            static {
                androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.6.INSTANCE = new androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.6();
            }

            public androidx.compose.foundation.lazy.grid.LazyGridDslKt.itemsIndexed.6() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), object1);
            }

            public final Void invoke(int v, Object object0) {
                return null;
            }
        }

    }
}

