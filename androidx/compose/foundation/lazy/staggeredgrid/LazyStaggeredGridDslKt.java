package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class LazyStaggeredGridDslKt {
    public static final void LazyHorizontalStaggeredGrid-cJHQLPU(D d0, w w0, LazyStaggeredGridState lazyStaggeredGridState0, O0 o00, boolean z, A a0, float f, E e0, boolean z1, l l0, o o0, int v, int v1) {
        boolean z3;
        O0 o01;
        boolean z2;
        E e1;
        float f1;
        A a1;
        LazyStaggeredGridState lazyStaggeredGridState1;
        w w1;
        A a2;
        O0 o02;
        boolean z5;
        E e2;
        float f2;
        boolean z4;
        LazyStaggeredGridState lazyStaggeredGridState2;
        w w2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-8666074);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(d0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changedInstance(lazyStaggeredGridState0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changed(e0) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            int v3 = 1;
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    lazyStaggeredGridState2 = lazyStaggeredGridState0;
                }
                else {
                    lazyStaggeredGridState2 = LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, ((s)o1), 0, 3);
                    v2 &= -897;
                }
                o02 = (v1 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                z4 = (v1 & 16) == 0 ? z : false;
                a2 = (v1 & 0x20) == 0 ? a0 : Arrangement.INSTANCE.spacedBy-0680j_4(0.0f);
                f2 = (v1 & 0x40) == 0 ? f : 0.0f;
                if((v1 & 0x80) == 0) {
                    e2 = e0;
                }
                else {
                    e2 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    v2 &= 0xFE3FFFFF;
                }
                z5 = (v1 & 0x100) == 0 ? z1 : true;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                lazyStaggeredGridState2 = lazyStaggeredGridState0;
                z4 = z;
                f2 = f;
                e2 = e0;
                z5 = z1;
                o02 = o00;
                a2 = a0;
            }
            ((s)o1).endDefaults();
            Orientation orientation0 = Orientation.Horizontal;
            float f3 = a2.getSpacing-D9Ej5fM();
            int v4 = v2 & 14 | v2 >> 12 & 0x70 | v2 >> 3 & 0x380;
            int v5 = ((v4 & 14 ^ 6) <= 4 || !((s)o1).changed(d0)) && (v4 & 6) != 4 ? 0 : 1;
            int v6 = ((v4 & 0x70 ^ 0x30) <= 0x20 || !((s)o1).changed(a2)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            if(((v4 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(o02)) && (v4 & 0x180) != 0x100) {
                v3 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((v5 | v6 | v3) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new x(new LazyStaggeredGridDslKt.rememberRowSlots.1.1(o02, d0, a2));
                ((s)o1).updateRememberedValue(object0);
            }
            LazyStaggeredGridKt.LazyStaggeredGrid-LJWHXA8(lazyStaggeredGridState2, orientation0, ((a)object0), w2, o02, z4, e2, z5, f2, f3, l0, ((s)o1), v2 >> 6 & 14 | 0x30 | v2 << 6 & 0x1C00 | 0xE000 & v2 << 3 | v2 << 3 & 0x70000 | 0x380000 & v2 >> 3 | 0x1C00000 & v2 >> 3 | v2 << 6 & 0xE000000, v2 >> 27 & 14, 0);
            z3 = z5;
            w1 = w2;
            o01 = o02;
            lazyStaggeredGridState1 = lazyStaggeredGridState2;
            z2 = z4;
            a1 = a2;
            e1 = e2;
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            lazyStaggeredGridState1 = lazyStaggeredGridState0;
            a1 = a0;
            f1 = f;
            e1 = e0;
            z2 = z;
            o01 = o00;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, w1, lazyStaggeredGridState1, o01, z2, a1, f1, e1, z3, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final float $horizontalItemSpacing;
                final w $modifier;
                final boolean $reverseLayout;
                final D $rows;
                final LazyStaggeredGridState $state;
                final boolean $userScrollEnabled;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$state = lazyStaggeredGridState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$verticalArrangement = a0;
                    this.$horizontalItemSpacing = f;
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
                    LazyStaggeredGridDslKt.LazyHorizontalStaggeredGrid-cJHQLPU(null, this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$verticalArrangement, this.$horizontalItemSpacing, this.$flingBehavior, this.$userScrollEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LazyVerticalStaggeredGrid-zadm560(D d0, w w0, LazyStaggeredGridState lazyStaggeredGridState0, O0 o00, boolean z, float f, androidx.compose.foundation.layout.s s0, E e0, boolean z1, l l0, o o0, int v, int v1) {
        boolean z3;
        O0 o01;
        boolean z2;
        E e1;
        androidx.compose.foundation.layout.s s1;
        float f1;
        LazyStaggeredGridState lazyStaggeredGridState1;
        w w1;
        float f2;
        O0 o02;
        boolean z5;
        E e2;
        androidx.compose.foundation.layout.s s2;
        boolean z4;
        LazyStaggeredGridState lazyStaggeredGridState2;
        w w2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x650C9692);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(d0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(w0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changedInstance(lazyStaggeredGridState0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x4000 : 0x2000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((v & 0x30000) == 0) {
            v2 |= (((s)o1).changed(f) ? 0x20000 : 0x10000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((s)o1).changed(s0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= ((v1 & 0x80) != 0 || !((s)o1).changed(e0) ? 0x400000 : 0x800000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x4000000 : 0x2000000);
        }
        if((v1 & 0x200) != 0) {
            v2 |= 0x30000000;
        }
        else if((v & 0x30000000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            int v3 = 1;
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 2) == 0 ? w0 : w.Companion;
                if((v1 & 4) == 0) {
                    lazyStaggeredGridState2 = lazyStaggeredGridState0;
                }
                else {
                    lazyStaggeredGridState2 = LazyStaggeredGridStateKt.rememberLazyStaggeredGridState(0, 0, ((s)o1), 0, 3);
                    v2 &= -897;
                }
                o02 = (v1 & 8) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                z4 = (v1 & 16) == 0 ? z : false;
                f2 = (v1 & 0x20) == 0 ? f : 0.0f;
                s2 = (v1 & 0x40) == 0 ? s0 : Arrangement.INSTANCE.spacedBy-0680j_4(0.0f);
                if((v1 & 0x80) == 0) {
                    e2 = e0;
                }
                else {
                    e2 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    v2 &= 0xFE3FFFFF;
                }
                z5 = (v1 & 0x100) == 0 ? z1 : true;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
                if((v1 & 0x80) != 0) {
                    v2 &= 0xFE3FFFFF;
                }
                w2 = w0;
                lazyStaggeredGridState2 = lazyStaggeredGridState0;
                z4 = z;
                s2 = s0;
                e2 = e0;
                z5 = z1;
                o02 = o00;
                f2 = f;
            }
            ((s)o1).endDefaults();
            Orientation orientation0 = Orientation.Vertical;
            float f3 = s2.getSpacing-D9Ej5fM();
            int v4 = v2 & 14 | v2 >> 15 & 0x70 | v2 >> 3 & 0x380;
            int v5 = ((v4 & 14 ^ 6) <= 4 || !((s)o1).changed(d0)) && (v4 & 6) != 4 ? 0 : 1;
            int v6 = ((v4 & 0x70 ^ 0x30) <= 0x20 || !((s)o1).changed(s2)) && (v4 & 0x30) != 0x20 ? 0 : 1;
            if(((v4 & 0x380 ^ 0x180) <= 0x100 || !((s)o1).changed(o02)) && (v4 & 0x180) != 0x100) {
                v3 = 0;
            }
            Object object0 = ((s)o1).rememberedValue();
            if((v5 | v6 | v3) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new x(new LazyStaggeredGridDslKt.rememberColumnSlots.1.1(o02, d0, s2));
                ((s)o1).updateRememberedValue(object0);
            }
            LazyStaggeredGridKt.LazyStaggeredGrid-LJWHXA8(lazyStaggeredGridState2, orientation0, ((a)object0), w2, o02, z4, e2, z5, f2, f3, l0, ((s)o1), v2 >> 6 & 14 | 0x30 | v2 << 6 & 0x1C00 | 0xE000 & v2 << 3 | v2 << 3 & 0x70000 | 0x380000 & v2 >> 3 | 0x1C00000 & v2 >> 3 | v2 << 9 & 0xE000000, v2 >> 27 & 14, 0);
            z3 = z5;
            w1 = w2;
            o01 = o02;
            lazyStaggeredGridState1 = lazyStaggeredGridState2;
            z2 = z4;
            e1 = e2;
            s1 = s2;
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            lazyStaggeredGridState1 = lazyStaggeredGridState0;
            f1 = f;
            s1 = s0;
            e1 = e0;
            z2 = z;
            o01 = o00;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, w1, lazyStaggeredGridState1, o01, z2, f1, s1, e1, z3, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final D $columns;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final androidx.compose.foundation.layout.s $horizontalArrangement;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyStaggeredGridState $state;
                final boolean $userScrollEnabled;
                final float $verticalItemSpacing;

                {
                    this.$modifier = w0;
                    this.$state = lazyStaggeredGridState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$verticalItemSpacing = f;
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
                    LazyStaggeredGridDslKt.LazyVerticalStaggeredGrid-zadm560(null, this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$verticalItemSpacing, this.$horizontalArrangement, this.$flingBehavior, this.$userScrollEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void items(LazyStaggeredGridScope lazyStaggeredGridScope0, List list0, l l0, l l1, l l2, r r0) {
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(list0.size(), (l0 == null ? null : new l(l0, list0) {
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
        }), new l(l1, list0) {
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
        }, (l2 == null ? null : new l(l2, list0) {
            final List $items;
            final l $span;

            {
                this.$span = l0;
                this.$items = list0;
                super(1);
            }

            public final F invoke(int v) {
                Object object0 = this.$items.get(v);
                return (F)this.$span.invoke(object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }), b.composableLambdaInstance(0xCB29BF61, true, new r(r0, list0) {
            final r $itemContent;
            final List $items;

            {
                this.$itemContent = r0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((h)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(h h0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(h0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(h0, object0, o0, ((int)(v2 & 14)));
            }
        }));
    }

    public static final void items(LazyStaggeredGridScope lazyStaggeredGridScope0, Object[] arr_object, l l0, l l1, l l2, r r0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.7.1 lazyStaggeredGridDslKt$items$7$10 = l0 == null ? null : new l(l0, arr_object) {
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
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.8 lazyStaggeredGridDslKt$items$80 = new l(l1, arr_object) {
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
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.9.1 lazyStaggeredGridDslKt$items$9$10 = l2 == null ? null : new l(l2, arr_object) {
            final Object[] $items;
            final l $span;

            {
                this.$span = l0;
                this.$items = arr_object;
                super(1);
            }

            public final F invoke(int v) {
                return (F)this.$span.invoke(this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(2101296000, true, new r(r0, arr_object) {
            final r $itemContent;
            final Object[] $items;

            {
                this.$itemContent = r0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((h)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(h h0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(h0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(h0, this.$items[v], o0, ((int)(v2 & 14)));
            }
        });
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(arr_object.length, lazyStaggeredGridDslKt$items$7$10, lazyStaggeredGridDslKt$items$80, lazyStaggeredGridDslKt$items$9$10, a0);
    }

    public static void items$default(LazyStaggeredGridScope lazyStaggeredGridScope0, List list0, l l0, l l1, l l2, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.4.1 lazyStaggeredGridDslKt$items$4$10 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            l1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1.INSTANCE;
        }
        if((v & 8) != 0) {
            l2 = null;
        }
        int v1 = list0.size();
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.2.1 lazyStaggeredGridDslKt$items$2$10 = l0 == null ? null : new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.2.1(l0, list0);
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.3 lazyStaggeredGridDslKt$items$30 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.3(l1, list0);
        if(l2 != null) {
            lazyStaggeredGridDslKt$items$4$10 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.4.1(l2, list0);
        }
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(v1, lazyStaggeredGridDslKt$items$2$10, lazyStaggeredGridDslKt$items$30, lazyStaggeredGridDslKt$items$4$10, b.composableLambdaInstance(0xCB29BF61, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.5(r0, list0)));

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1.INSTANCE = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1();
            }

            public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }

    }

    public static void items$default(LazyStaggeredGridScope lazyStaggeredGridScope0, Object[] arr_object, l l0, l l1, l l2, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.9.1 lazyStaggeredGridDslKt$items$9$10 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            l1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6.INSTANCE;
        }
        if((v & 8) != 0) {
            l2 = null;
        }
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.7.1 lazyStaggeredGridDslKt$items$7$10 = l0 == null ? null : new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.7.1(l0, arr_object);
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.8 lazyStaggeredGridDslKt$items$80 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.8(l1, arr_object);
        if(l2 != null) {
            lazyStaggeredGridDslKt$items$9$10 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.9.1(l2, arr_object);
        }
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(2101296000, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.10(r0, arr_object));
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(arr_object.length, lazyStaggeredGridDslKt$items$7$10, lazyStaggeredGridDslKt$items$80, lazyStaggeredGridDslKt$items$9$10, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6 INSTANCE;

            static {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6.INSTANCE = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6();
            }

            public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.items.6() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }

    }

    public static final void itemsIndexed(LazyStaggeredGridScope lazyStaggeredGridScope0, List list0, p p0, p p1, p p2, U7.s s0) {
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(list0.size(), (p0 == null ? null : new l(p0, list0) {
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
        }), new l(p1, list0) {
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
        }, (p2 == null ? null : new l(p2, list0) {
            final List $items;
            final p $span;

            {
                this.$span = p0;
                this.$items = list0;
                super(1);
            }

            public final F invoke(int v) {
                Object object0 = this.$items.get(v);
                return (F)this.$span.invoke(v, object0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }), b.composableLambdaInstance(0x10FA3898, true, new r(s0, list0) {
            final U7.s $itemContent;
            final List $items;

            {
                this.$itemContent = s0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((h)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(h h0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(h0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(h0, v, object0, o0, ((int)(v2 & 0x7E)));
            }
        }));
    }

    public static final void itemsIndexed(LazyStaggeredGridScope lazyStaggeredGridScope0, Object[] arr_object, p p0, p p1, p p2, U7.s s0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.7.1 lazyStaggeredGridDslKt$itemsIndexed$7$10 = p0 == null ? null : new l(p0, arr_object) {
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
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.8 lazyStaggeredGridDslKt$itemsIndexed$80 = new l(p1, arr_object) {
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
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.9.1 lazyStaggeredGridDslKt$itemsIndexed$9$10 = p2 == null ? null : new l(p2, arr_object) {
            final Object[] $items;
            final p $span;

            {
                this.$span = p0;
                this.$items = arr_object;
                super(1);
            }

            public final F invoke(int v) {
                return (F)this.$span.invoke(v, this.$items[v]);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(0xD00C7DA1, true, new r(s0, arr_object) {
            final U7.s $itemContent;
            final Object[] $items;

            {
                this.$itemContent = s0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((h)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(h h0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(h0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(h0, v, this.$items[v], o0, ((int)(v2 & 0x7E)));
            }
        });
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(arr_object.length, lazyStaggeredGridDslKt$itemsIndexed$7$10, lazyStaggeredGridDslKt$itemsIndexed$80, lazyStaggeredGridDslKt$itemsIndexed$9$10, a0);
    }

    public static void itemsIndexed$default(LazyStaggeredGridScope lazyStaggeredGridScope0, List list0, p p0, p p1, p p2, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.4.1 lazyStaggeredGridDslKt$itemsIndexed$4$10 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            p1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1.INSTANCE;
        }
        if((v & 8) != 0) {
            p2 = null;
        }
        int v1 = list0.size();
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.2.1 lazyStaggeredGridDslKt$itemsIndexed$2$10 = p0 == null ? null : new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.2.1(p0, list0);
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.3 lazyStaggeredGridDslKt$itemsIndexed$30 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.3(p1, list0);
        if(p2 != null) {
            lazyStaggeredGridDslKt$itemsIndexed$4$10 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.4.1(p2, list0);
        }
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(v1, lazyStaggeredGridDslKt$itemsIndexed$2$10, lazyStaggeredGridDslKt$itemsIndexed$30, lazyStaggeredGridDslKt$itemsIndexed$4$10, b.composableLambdaInstance(0x10FA3898, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.5(s0, list0)));

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1.INSTANCE = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1();
            }

            public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.1() {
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

    public static void itemsIndexed$default(LazyStaggeredGridScope lazyStaggeredGridScope0, Object[] arr_object, p p0, p p1, p p2, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.9.1 lazyStaggeredGridDslKt$itemsIndexed$9$10 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            p1 = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6.INSTANCE;
        }
        if((v & 8) != 0) {
            p2 = null;
        }
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.7.1 lazyStaggeredGridDslKt$itemsIndexed$7$10 = p0 == null ? null : new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.7.1(p0, arr_object);
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.8 lazyStaggeredGridDslKt$itemsIndexed$80 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.8(p1, arr_object);
        if(p2 != null) {
            lazyStaggeredGridDslKt$itemsIndexed$9$10 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.9.1(p2, arr_object);
        }
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(0xD00C7DA1, true, new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.10(s0, arr_object));
        ((LazyStaggeredGridIntervalContent)lazyStaggeredGridScope0).items(arr_object.length, lazyStaggeredGridDslKt$itemsIndexed$7$10, lazyStaggeredGridDslKt$itemsIndexed$80, lazyStaggeredGridDslKt$itemsIndexed$9$10, a0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6 INSTANCE;

            static {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6.INSTANCE = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6();
            }

            public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridDslKt.itemsIndexed.6() {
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

