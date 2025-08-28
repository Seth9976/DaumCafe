package androidx.compose.foundation.lazy;

import U7.l;
import U7.p;
import U7.r;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.layout.A;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.e;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.Lambda;

public abstract class LazyDslKt {
    @f
    public static final void LazyColumn(w w0, LazyListState lazyListState0, O0 o00, boolean z, A a0, e e0, E e1, l l0, o o0, int v, int v1) {
        w w1;
        E e3;
        O0 o01;
        E e4;
        int v5;
        O0 o02;
        w w2;
        e e2;
        int v4;
        A a1;
        boolean z1;
        int v3;
        LazyListState lazyListState1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xDE6BE73B);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                lazyListState1 = lazyListState0;
                v3 = ((s)o1).changed(lazyListState1) ? 0x20 : 16;
            }
            else {
                lazyListState1 = lazyListState0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            lazyListState1 = lazyListState0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z1 = z;
        }
        else if((v & 0xC00) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                a1 = a0;
                v4 = ((s)o1).changed(a1) ? 0x4000 : 0x2000;
            }
            else {
                a1 = a0;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            a1 = a0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            e2 = e0;
        }
        else if((0x30000 & v) == 0) {
            e2 = e0;
            v2 |= (((s)o1).changed(e2) ? 0x20000 : 0x10000);
        }
        else {
            e2 = e0;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(e1) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) != 0) {
                    lazyListState1 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                o02 = (v1 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 8) != 0) {
                    z1 = false;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    a1 = z1 ? Arrangement.INSTANCE.getBottom() : Arrangement.INSTANCE.getTop();
                }
                if((v1 & 0x20) != 0) {
                    e2 = g.Companion.getStart();
                }
                if((v1 & 0x40) == 0) {
                    w2 = w3;
                    v5 = v2;
                    e4 = e1;
                }
                else {
                    v5 = v2 & 0xFFC7FFFF;
                    e4 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    w2 = w3;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                o02 = o00;
                v5 = v2;
                e4 = e1;
            }
            ((s)o1).endDefaults();
            LazyDslKt.LazyColumn(w2, lazyListState1, o02, z1, a1, e2, e4, true, l0, ((s)o1), v5 & 14 | 0xC00000 | v5 & 0x70 | v5 & 0x380 | v5 & 0x1C00 | 0xE000 & v5 | 0x70000 & v5 | 0x380000 & v5 | v5 << 3 & 0xE000000, 0);
            w1 = w2;
            e3 = e4;
            o01 = o02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            o01 = o00;
            e3 = e1;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, lazyListState1, o01, z1, a1, e2, e3, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final e $horizontalAlignment;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyListState $state;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$state = lazyListState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$verticalArrangement = a0;
                    this.$horizontalAlignment = e0;
                    this.$flingBehavior = e1;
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
                    LazyDslKt.LazyColumn(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$verticalArrangement, this.$horizontalAlignment, this.$flingBehavior, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LazyColumn(w w0, LazyListState lazyListState0, O0 o00, boolean z, A a0, e e0, E e1, boolean z1, l l0, o o0, int v, int v1) {
        boolean z3;
        e e3;
        A a1;
        O0 o01;
        LazyListState lazyListState1;
        E e2;
        boolean z2;
        w w1;
        boolean z5;
        int v3;
        E e5;
        e e4;
        A a2;
        O0 o02;
        LazyListState lazyListState2;
        boolean z4;
        w w2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(-740714857);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(lazyListState0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(a0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(e0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(e1) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                boolean z6 = false;
                if((v1 & 2) == 0) {
                    lazyListState2 = lazyListState0;
                }
                else {
                    lazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                o02 = (v1 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 8) == 0) {
                    z6 = z;
                }
                if((v1 & 16) == 0) {
                    a2 = a0;
                }
                else {
                    a2 = z6 ? Arrangement.INSTANCE.getBottom() : Arrangement.INSTANCE.getTop();
                    v2 &= 0xFFFF1FFF;
                }
                e4 = (v1 & 0x20) == 0 ? e0 : g.Companion.getStart();
                if((v1 & 0x40) == 0) {
                    e5 = e1;
                }
                else {
                    e5 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                z4 = (v1 & 0x80) == 0 ? z1 : true;
                v3 = v2;
                z5 = z6;
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                z4 = z1;
                lazyListState2 = lazyListState0;
                o02 = o00;
                a2 = a0;
                e4 = e0;
                e5 = e1;
                v3 = v2;
                z5 = z;
            }
            ((s)o1).endDefaults();
            LazyListKt.LazyList(w2, lazyListState2, o02, z5, true, e5, z4, 0, e4, a2, null, null, l0, ((s)o1), v3 & 14 | 0x6000 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0x70000 & v3 >> 3 | v3 >> 3 & 0x380000 | v3 << 9 & 0xE000000 | v3 << 15 & 0x70000000, v3 >> 18 & 0x380, 3200);
            w1 = w2;
            lazyListState1 = lazyListState2;
            z2 = z5;
            o01 = o02;
            a1 = a2;
            e3 = e4;
            e2 = e5;
            z3 = z4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            e2 = e1;
            lazyListState1 = lazyListState0;
            o01 = o00;
            a1 = a0;
            e3 = e0;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, lazyListState1, o01, z2, a1, e3, e2, z3, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final e $horizontalAlignment;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyListState $state;
                final boolean $userScrollEnabled;
                final A $verticalArrangement;

                {
                    this.$modifier = w0;
                    this.$state = lazyListState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$verticalArrangement = a0;
                    this.$horizontalAlignment = e0;
                    this.$flingBehavior = e1;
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
                    LazyDslKt.LazyColumn(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$verticalArrangement, this.$horizontalAlignment, this.$flingBehavior, this.$userScrollEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LazyRow(w w0, LazyListState lazyListState0, O0 o00, boolean z, androidx.compose.foundation.layout.s s0, androidx.compose.ui.f f0, E e0, l l0, o o0, int v, int v1) {
        w w1;
        E e1;
        O0 o01;
        E e2;
        int v5;
        O0 o02;
        w w2;
        androidx.compose.ui.f f1;
        int v4;
        androidx.compose.foundation.layout.s s1;
        boolean z1;
        int v3;
        LazyListState lazyListState1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x185083DF);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            if((v1 & 2) == 0) {
                lazyListState1 = lazyListState0;
                v3 = ((s)o1).changed(lazyListState1) ? 0x20 : 16;
            }
            else {
                lazyListState1 = lazyListState0;
                v3 = 16;
            }
            v2 |= v3;
        }
        else {
            lazyListState1 = lazyListState0;
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            z1 = z;
        }
        else if((v & 0xC00) == 0) {
            z1 = z;
            v2 |= (((s)o1).changed(z1) ? 0x800 : 0x400);
        }
        else {
            z1 = z;
        }
        if((v & 0x6000) == 0) {
            if((v1 & 16) == 0) {
                s1 = s0;
                v4 = ((s)o1).changed(s1) ? 0x4000 : 0x2000;
            }
            else {
                s1 = s0;
                v4 = 0x2000;
            }
            v2 |= v4;
        }
        else {
            s1 = s0;
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            f1 = f0;
        }
        else if((0x30000 & v) == 0) {
            f1 = f0;
            v2 |= (((s)o1).changed(f1) ? 0x20000 : 0x10000);
        }
        else {
            f1 = f0;
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(e0) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) != 0) {
                    lazyListState1 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                o02 = (v1 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 8) != 0) {
                    z1 = false;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                    s1 = z1 ? Arrangement.INSTANCE.getEnd() : Arrangement.INSTANCE.getStart();
                }
                if((v1 & 0x20) != 0) {
                    f1 = g.Companion.getTop();
                }
                if((v1 & 0x40) == 0) {
                    w2 = w3;
                    v5 = v2;
                    e2 = e0;
                }
                else {
                    v5 = v2 & 0xFFC7FFFF;
                    e2 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    w2 = w3;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                o02 = o00;
                v5 = v2;
                e2 = e0;
            }
            ((s)o1).endDefaults();
            LazyDslKt.LazyRow(w2, lazyListState1, o02, z1, s1, f1, e2, true, l0, ((s)o1), v5 & 14 | 0xC00000 | v5 & 0x70 | v5 & 0x380 | v5 & 0x1C00 | 0xE000 & v5 | 0x70000 & v5 | 0x380000 & v5 | v5 << 3 & 0xE000000, 0);
            w1 = w2;
            e1 = e2;
            o01 = o02;
        }
        else {
            ((s)o1).skipToGroupEnd();
            o01 = o00;
            e1 = e0;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, lazyListState1, o01, z1, s1, f1, e1, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final androidx.compose.foundation.layout.s $horizontalArrangement;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyListState $state;
                final androidx.compose.ui.f $verticalAlignment;

                {
                    this.$modifier = w0;
                    this.$state = lazyListState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$horizontalArrangement = s0;
                    this.$verticalAlignment = f0;
                    this.$flingBehavior = e0;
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
                    LazyDslKt.LazyRow(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$horizontalArrangement, this.$verticalAlignment, this.$flingBehavior, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LazyRow(w w0, LazyListState lazyListState0, O0 o00, boolean z, androidx.compose.foundation.layout.s s0, androidx.compose.ui.f f0, E e0, boolean z1, l l0, o o0, int v, int v1) {
        boolean z3;
        androidx.compose.ui.f f1;
        androidx.compose.foundation.layout.s s1;
        O0 o01;
        LazyListState lazyListState1;
        E e1;
        boolean z2;
        w w1;
        boolean z5;
        int v3;
        E e2;
        androidx.compose.ui.f f2;
        androidx.compose.foundation.layout.s s2;
        O0 o02;
        LazyListState lazyListState2;
        boolean z4;
        w w2;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x99394F3B);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(lazyListState0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed(s0) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
        }
        else if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changed(f0) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= ((v1 & 0x40) != 0 || !((s)o1).changed(e0) ? 0x80000 : 0x100000);
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changed(z1) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                boolean z6 = false;
                if((v1 & 2) == 0) {
                    lazyListState2 = lazyListState0;
                }
                else {
                    lazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                o02 = (v1 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                if((v1 & 8) == 0) {
                    z6 = z;
                }
                if((v1 & 16) == 0) {
                    s2 = s0;
                }
                else {
                    s2 = z6 ? Arrangement.INSTANCE.getEnd() : Arrangement.INSTANCE.getStart();
                    v2 &= 0xFFFF1FFF;
                }
                f2 = (v1 & 0x20) == 0 ? f0 : g.Companion.getTop();
                if((v1 & 0x40) == 0) {
                    e2 = e0;
                }
                else {
                    e2 = M.INSTANCE.flingBehavior(((s)o1), 6);
                    v2 &= 0xFFC7FFFF;
                }
                z4 = (v1 & 0x80) == 0 ? z1 : true;
                v3 = v2;
                z5 = z6;
                w2 = w3;
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x40) != 0) {
                    v2 &= 0xFFC7FFFF;
                }
                w2 = w0;
                z4 = z1;
                lazyListState2 = lazyListState0;
                o02 = o00;
                s2 = s0;
                f2 = f0;
                e2 = e0;
                v3 = v2;
                z5 = z;
            }
            ((s)o1).endDefaults();
            LazyListKt.LazyList(w2, lazyListState2, o02, z5, false, e2, z4, 0, null, null, f2, s2, l0, ((s)o1), v3 & 14 | 0x6000 | v3 & 0x70 | v3 & 0x380 | v3 & 0x1C00 | 0x70000 & v3 >> 3 | v3 >> 3 & 0x380000, v3 >> 15 & 14 | v3 >> 9 & 0x70 | v3 >> 18 & 0x380, 0x380);
            w1 = w2;
            lazyListState1 = lazyListState2;
            z2 = z5;
            o01 = o02;
            s1 = s2;
            f1 = f2;
            e1 = e2;
            z3 = z4;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            z2 = z;
            e1 = e0;
            lazyListState1 = lazyListState0;
            o01 = o00;
            s1 = s0;
            f1 = f0;
            z3 = z1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, lazyListState1, o01, z2, s1, f1, e1, z3, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $content;
                final O0 $contentPadding;
                final E $flingBehavior;
                final androidx.compose.foundation.layout.s $horizontalArrangement;
                final w $modifier;
                final boolean $reverseLayout;
                final LazyListState $state;
                final boolean $userScrollEnabled;
                final androidx.compose.ui.f $verticalAlignment;

                {
                    this.$modifier = w0;
                    this.$state = lazyListState0;
                    this.$contentPadding = o00;
                    this.$reverseLayout = z;
                    this.$horizontalArrangement = s0;
                    this.$verticalAlignment = f0;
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
                    LazyDslKt.LazyRow(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$horizontalArrangement, this.$verticalAlignment, this.$flingBehavior, this.$userScrollEnabled, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void items(LazyListScope lazyListScope0, List list0, l l0, l l1, r r0) {
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), (l0 == null ? null : new l(l0, list0) {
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
        }, b.composableLambdaInstance(0xDA480CDF, true, new r(r0, list0) {
            final r $itemContent;
            final List $items;

            {
                this.$itemContent = r0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(b0, object0, o0, ((int)(v2 & 14)));
            }
        }));
    }

    @f
    public static final void items(LazyListScope lazyListScope0, List list0, l l0, r r0) {
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), (l0 == null ? null : new androidx.compose.foundation.lazy.LazyDslKt.items.2(l0, list0)), new androidx.compose.foundation.lazy.LazyDslKt.items.3(androidx.compose.foundation.lazy.LazyDslKt.items.1.INSTANCE, list0), b.composableLambdaInstance(0xDA480CDF, true, new androidx.compose.foundation.lazy.LazyDslKt.items.4(r0, list0)));
    }

    public static final void items(LazyListScope lazyListScope0, Object[] arr_object, l l0, l l1, r r0) {
        androidx.compose.foundation.lazy.LazyDslKt.items.6 lazyDslKt$items$60 = l0 == null ? null : new l(l0, arr_object) {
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
        androidx.compose.foundation.lazy.LazyDslKt.items.7 lazyDslKt$items$70 = new l(l1, arr_object) {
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
        a a0 = b.composableLambdaInstance(-1043393750, true, new r(r0, arr_object) {
            final r $itemContent;
            final Object[] $items;

            {
                this.$itemContent = r0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(b0, this.$items[v], o0, ((int)(v2 & 14)));
            }
        });
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$items$60, lazyDslKt$items$70, a0);
    }

    @f
    public static final void items(LazyListScope lazyListScope0, Object[] arr_object, l l0, r r0) {
        androidx.compose.foundation.lazy.LazyDslKt.items.6 lazyDslKt$items$60 = l0 == null ? null : new androidx.compose.foundation.lazy.LazyDslKt.items.6(l0, arr_object);
        androidx.compose.foundation.lazy.LazyDslKt.items.7 lazyDslKt$items$70 = new androidx.compose.foundation.lazy.LazyDslKt.items.7(androidx.compose.foundation.lazy.LazyDslKt.items.5.INSTANCE, arr_object);
        a a0 = b.composableLambdaInstance(-1043393750, true, new androidx.compose.foundation.lazy.LazyDslKt.items.8(r0, arr_object));
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$items$60, lazyDslKt$items$70, a0);
    }

    public static void items$default(LazyListScope lazyListScope0, List list0, l l0, l l1, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.items.2 lazyDslKt$items$20 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            l1 = androidx.compose.foundation.lazy.LazyDslKt.items.1.INSTANCE;
        }
        int v1 = list0.size();
        if(l0 != null) {
            lazyDslKt$items$20 = new androidx.compose.foundation.lazy.LazyDslKt.items.2(l0, list0);
        }
        ((LazyListIntervalContent)lazyListScope0).items(v1, lazyDslKt$items$20, new androidx.compose.foundation.lazy.LazyDslKt.items.3(l1, list0), b.composableLambdaInstance(0xDA480CDF, true, new androidx.compose.foundation.lazy.LazyDslKt.items.4(r0, list0)));

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.LazyDslKt.items.1 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.LazyDslKt.items.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyDslKt.items.1.INSTANCE = new androidx.compose.foundation.lazy.LazyDslKt.items.1();
            }

            public androidx.compose.foundation.lazy.LazyDslKt.items.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }

    }

    public static void items$default(LazyListScope lazyListScope0, List list0, l l0, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.items.2 lazyDslKt$items$20 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        androidx.compose.foundation.lazy.LazyDslKt.items.1 lazyDslKt$items$10 = androidx.compose.foundation.lazy.LazyDslKt.items.1.INSTANCE;
        int v1 = list0.size();
        if(l0 != null) {
            lazyDslKt$items$20 = new androidx.compose.foundation.lazy.LazyDslKt.items.2(l0, list0);
        }
        ((LazyListIntervalContent)lazyListScope0).items(v1, lazyDslKt$items$20, new androidx.compose.foundation.lazy.LazyDslKt.items.3(lazyDslKt$items$10, list0), b.composableLambdaInstance(0xDA480CDF, true, new androidx.compose.foundation.lazy.LazyDslKt.items.4(r0, list0)));
    }

    public static void items$default(LazyListScope lazyListScope0, Object[] arr_object, l l0, l l1, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.items.6 lazyDslKt$items$60 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            l1 = androidx.compose.foundation.lazy.LazyDslKt.items.5.INSTANCE;
        }
        if(l0 != null) {
            lazyDslKt$items$60 = new androidx.compose.foundation.lazy.LazyDslKt.items.6(l0, arr_object);
        }
        androidx.compose.foundation.lazy.LazyDslKt.items.7 lazyDslKt$items$70 = new androidx.compose.foundation.lazy.LazyDslKt.items.7(l1, arr_object);
        a a0 = b.composableLambdaInstance(-1043393750, true, new androidx.compose.foundation.lazy.LazyDslKt.items.8(r0, arr_object));
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$items$60, lazyDslKt$items$70, a0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.LazyDslKt.items.5 extends Lambda implements l {
            public static final androidx.compose.foundation.lazy.LazyDslKt.items.5 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyDslKt.items.5.INSTANCE = new androidx.compose.foundation.lazy.LazyDslKt.items.5();
            }

            public androidx.compose.foundation.lazy.LazyDslKt.items.5() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }

    }

    public static void items$default(LazyListScope lazyListScope0, Object[] arr_object, l l0, r r0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.items.6 lazyDslKt$items$60 = null;
        if((v & 2) != 0) {
            l0 = null;
        }
        androidx.compose.foundation.lazy.LazyDslKt.items.5 lazyDslKt$items$50 = androidx.compose.foundation.lazy.LazyDslKt.items.5.INSTANCE;
        if(l0 != null) {
            lazyDslKt$items$60 = new androidx.compose.foundation.lazy.LazyDslKt.items.6(l0, arr_object);
        }
        androidx.compose.foundation.lazy.LazyDslKt.items.7 lazyDslKt$items$70 = new androidx.compose.foundation.lazy.LazyDslKt.items.7(lazyDslKt$items$50, arr_object);
        a a0 = b.composableLambdaInstance(-1043393750, true, new androidx.compose.foundation.lazy.LazyDslKt.items.8(r0, arr_object));
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$items$60, lazyDslKt$items$70, a0);
    }

    public static final void itemsIndexed(LazyListScope lazyListScope0, List list0, p p0, p p1, U7.s s0) {
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), (p0 == null ? null : new l(p0, list0) {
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
        }, b.composableLambdaInstance(0xBEF78951, true, new r(s0, list0) {
            final U7.s $itemContent;
            final List $items;

            {
                this.$itemContent = s0;
                this.$items = list0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                this.$itemContent.invoke(b0, v, object0, o0, ((int)(v2 & 0x7E)));
            }
        }));
    }

    @f
    public static final void itemsIndexed(LazyListScope lazyListScope0, List list0, p p0, U7.s s0) {
        ((LazyListIntervalContent)lazyListScope0).items(list0.size(), (p0 == null ? null : new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.2(p0, list0)), new l(list0) {
            final List $items;

            {
                this.$items = list0;
                super(1);
            }

            public final Object invoke(int v) {
                this.$items.get(v);
                return null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }, b.composableLambdaInstance(0xBEF78951, true, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.4(s0, list0)));
    }

    public static final void itemsIndexed(LazyListScope lazyListScope0, Object[] arr_object, p p0, p p1, U7.s s0) {
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6 lazyDslKt$itemsIndexed$60 = p0 == null ? null : new l(p0, arr_object) {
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
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.7 lazyDslKt$itemsIndexed$70 = new l(p1, arr_object) {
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
        a a0 = b.composableLambdaInstance(1600639390, true, new r(s0, arr_object) {
            final U7.s $itemContent;
            final Object[] $items;

            {
                this.$itemContent = s0;
                this.$items = arr_object;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((s)o0).getSkipping()) {
                    ((s)o0).skipToGroupEnd();
                    return;
                }
                this.$itemContent.invoke(b0, v, this.$items[v], o0, ((int)(v2 & 0x7E)));
            }
        });
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$itemsIndexed$60, lazyDslKt$itemsIndexed$70, a0);
    }

    @f
    public static final void itemsIndexed(LazyListScope lazyListScope0, Object[] arr_object, p p0, U7.s s0) {
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6 lazyDslKt$itemsIndexed$60 = p0 == null ? null : new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6(p0, arr_object);
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed..inlined.itemsIndexed.default.2 lazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$20 = new l(arr_object) {
            final Object[] $items;

            {
                this.$items = arr_object;
                super(1);
            }

            public final Object invoke(int v) {
                Object object0 = this.$items[v];
                return null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        };
        a a0 = b.composableLambdaInstance(1600639390, true, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.8(s0, arr_object));
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$itemsIndexed$60, lazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$20, a0);
    }

    public static void itemsIndexed$default(LazyListScope lazyListScope0, List list0, p p0, p p1, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.2 lazyDslKt$itemsIndexed$20 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            p1 = androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.1.INSTANCE;
        }
        int v1 = list0.size();
        if(p0 != null) {
            lazyDslKt$itemsIndexed$20 = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.2(p0, list0);
        }
        ((LazyListIntervalContent)lazyListScope0).items(v1, lazyDslKt$itemsIndexed$20, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.3(p1, list0), b.composableLambdaInstance(0xBEF78951, true, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.4(s0, list0)));

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.1 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.1 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.1.INSTANCE = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.1();
            }

            public androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.1() {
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

    public static void itemsIndexed$default(LazyListScope lazyListScope0, List list0, p p0, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.2 lazyDslKt$itemsIndexed$20 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        int v1 = list0.size();
        if(p0 != null) {
            lazyDslKt$itemsIndexed$20 = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.2(p0, list0);
        }
        ((LazyListIntervalContent)lazyListScope0).items(v1, lazyDslKt$itemsIndexed$20, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed..inlined.itemsIndexed.default.1(list0), b.composableLambdaInstance(0xBEF78951, true, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.4(s0, list0)));
    }

    public static void itemsIndexed$default(LazyListScope lazyListScope0, Object[] arr_object, p p0, p p1, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6 lazyDslKt$itemsIndexed$60 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if((v & 4) != 0) {
            p1 = androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.5.INSTANCE;
        }
        if(p0 != null) {
            lazyDslKt$itemsIndexed$60 = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6(p0, arr_object);
        }
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.7 lazyDslKt$itemsIndexed$70 = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.7(p1, arr_object);
        a a0 = b.composableLambdaInstance(1600639390, true, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.8(s0, arr_object));
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$itemsIndexed$60, lazyDslKt$itemsIndexed$70, a0);

        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "invoke", "(ILjava/lang/Object;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0}, xi = 0xB0)
        public final class androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.5 extends Lambda implements p {
            public static final androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.5 INSTANCE;

            static {
                androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.5.INSTANCE = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.5();
            }

            public androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.5() {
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

    public static void itemsIndexed$default(LazyListScope lazyListScope0, Object[] arr_object, p p0, U7.s s0, int v, Object object0) {
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6 lazyDslKt$itemsIndexed$60 = null;
        if((v & 2) != 0) {
            p0 = null;
        }
        if(p0 != null) {
            lazyDslKt$itemsIndexed$60 = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.6(p0, arr_object);
        }
        androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed..inlined.itemsIndexed.default.2 lazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$20 = new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed..inlined.itemsIndexed.default.2(arr_object);
        a a0 = b.composableLambdaInstance(1600639390, true, new androidx.compose.foundation.lazy.LazyDslKt.itemsIndexed.8(s0, arr_object));
        ((LazyListIntervalContent)lazyListScope0).items(arr_object.length, lazyDslKt$itemsIndexed$60, lazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$20, a0);
    }
}

