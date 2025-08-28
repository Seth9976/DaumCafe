package net.daum.android.cafe.v5.presentation.screen.composable.common.lazy;

import U7.l;
import U7.q;
import U7.r;
import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.M;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.w;
import hd.p;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.activity.setting.keyword.j;

public abstract class CafeLazyRowKt {
    public static final void CafeLazyRow(w w0, LazyListState lazyListState0, O0 o00, s s0, f f0, E e0, l l0, List list0, q q0, r r0, o o0, int v, int v1) {
        q q1;
        s s1;
        O0 o01;
        l l1;
        E e1;
        f f1;
        LazyListState lazyListState1;
        w w1;
        q q2;
        s s2;
        l l2;
        E e2;
        f f2;
        O0 o02;
        LazyListState lazyListState2;
        w w2;
        int v2;
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(r0, "itemContent");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xD1B747CA);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((androidx.compose.runtime.s)o1).changed(lazyListState0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(o00) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(s0) ? 0x800 : 0x400);
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changed(f0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= ((v1 & 0x20) != 0 || !((androidx.compose.runtime.s)o1).changed(e0) ? 0x10000 : 0x20000);
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(l0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(list0) ? 0x800000 : 0x400000);
        }
        if((v1 & 0x100) != 0) {
            v2 |= 0x6000000;
        }
        else if((v & 0x6000000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 0x4000000 : 0x2000000);
        }
        if((0x30000000 & v) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(r0) ? 0x20000000 : 0x10000000);
        }
        if((306783379 & v2) != 306783378 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startDefaults();
            if((v & 1) == 0 || ((androidx.compose.runtime.s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    lazyListState2 = lazyListState0;
                }
                else {
                    lazyListState2 = LazyListStateKt.rememberLazyListState(0, 0, ((androidx.compose.runtime.s)o1), 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                o02 = (v1 & 4) == 0 ? o00 : PaddingKt.PaddingValues-0680j_4(0.0f);
                s2 = (v1 & 8) == 0 ? s0 : Arrangement.INSTANCE.getStart();
                f2 = (v1 & 16) == 0 ? f0 : g.Companion.getCenterVertically();
                if((v1 & 0x20) == 0) {
                    e2 = e0;
                }
                else {
                    e2 = M.INSTANCE.flingBehavior(((androidx.compose.runtime.s)o1), M.$stable);
                    v2 &= 0xFFF8FFFF;
                }
                q2 = null;
                l2 = (v1 & 0x40) == 0 ? l0 : null;
                if((v1 & 0x100) == 0) {
                    q2 = q0;
                }
            }
            else {
                ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                w2 = w0;
                lazyListState2 = lazyListState0;
                o02 = o00;
                f2 = f0;
                e2 = e0;
                l2 = l0;
                s2 = s0;
                q2 = q0;
            }
            ((androidx.compose.runtime.s)o1).endDefaults();
            boolean z = ((androidx.compose.runtime.s)o1).changedInstance(list0);
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((z | (v2 & 0x380000) == 0x100000 | ((0x70000000 & v2) == 0x20000000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new Nb.f(list0, 18, l2, r0);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            CafeLazyRowKt.CafeLazyRow(w2, lazyListState2, o02, s2, f2, e2, q2, ((l)object0), ((androidx.compose.runtime.s)o1), 0x7FFFE & v2 | v2 >> 6 & 0x380000, 0);
            w1 = w2;
            o01 = o02;
            lazyListState1 = lazyListState2;
            s1 = s2;
            e1 = e2;
            f1 = f2;
            q1 = q2;
            l1 = l2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            lazyListState1 = lazyListState0;
            f1 = f0;
            e1 = e0;
            l1 = l0;
            o01 = o00;
            s1 = s0;
            q1 = q0;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new b(w1, lazyListState1, o01, s1, f1, e1, l1, list0, q1, r0, v, v1));
        }

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0005\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "androidx/compose/foundation/lazy/LazyDslKt$items$1"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1 extends Lambda implements l {
            public static final net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1 INSTANCE;

            static {
                net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1.INSTANCE = new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1();
            }

            public net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return null;
            }

            public final Void invoke(Object object0) [...] // Inlined contents
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/LazyDslKt$items$2"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.2 extends Lambda implements l {
            final List $items;
            final l $key;

            public net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.2(l l0, List list0) {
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
        }


        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "index", "", "invoke", "androidx/compose/foundation/lazy/LazyDslKt$items$3"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.3 extends Lambda implements l {
            final l $contentType;
            final List $items;

            public net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.3(l l0, List list0) {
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
        }


        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u0005H\u000B¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "Landroidx/compose/foundation/lazy/LazyItemScope;", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/LazyItemScope;ILandroidx/compose/runtime/Composer;I)V", "androidx/compose/foundation/lazy/LazyDslKt$items$4"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.4 extends Lambda implements r {
            final r $itemContent$inlined;
            final List $items;

            public net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyRowKt.CafeLazyRow.lambda.2.lambda.1..inlined.items.default.4(List list0, r r0) {
                this.$items = list0;
                this.$itemContent$inlined = r0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke(((androidx.compose.foundation.lazy.b)object0), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
                return L.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.b b0, int v, o o0, int v1) {
                int v2 = (v1 & 6) == 0 ? (((androidx.compose.runtime.s)o0).changed(b0) ? 4 : 2) | v1 : v1;
                if((v1 & 0x30) == 0) {
                    v2 |= (((androidx.compose.runtime.s)o0).changed(v) ? 0x20 : 16);
                }
                if((v2 & 0x93) == 0x92 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                    ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                    return;
                }
                Object object0 = this.$items.get(v);
                ((androidx.compose.runtime.s)o0).startReplaceGroup(1203612382);
                this.$itemContent$inlined.invoke(b0, object0, ((androidx.compose.runtime.s)o0), ((int)(v2 & 14)));
                ((androidx.compose.runtime.s)o0).endReplaceGroup();
            }
        }

    }

    public static final void CafeLazyRow(w w0, LazyListState lazyListState0, O0 o00, s s0, f f0, E e0, q q0, l l0, o o0, int v, int v1) {
        LazyListState lazyListState1;
        q q1;
        w w1;
        LazyListState lazyListState2;
        int v4;
        q q2;
        w w2;
        LazyListState lazyListState3;
        int v3;
        E e1;
        f f1;
        s s1;
        O0 o01;
        int v2;
        A.checkNotNullParameter(l0, "content");
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0xBF6F7937);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((androidx.compose.runtime.s)o1).changed(lazyListState0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
            o01 = o00;
        }
        else if((v & 0x180) == 0) {
            o01 = o00;
            v2 |= (((androidx.compose.runtime.s)o1).changed(o01) ? 0x100 : 0x80);
        }
        else {
            o01 = o00;
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            s1 = s0;
        }
        else if((v & 0xC00) == 0) {
            s1 = s0;
            v2 |= (((androidx.compose.runtime.s)o1).changed(s1) ? 0x800 : 0x400);
        }
        else {
            s1 = s0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            f1 = f0;
        }
        else if((v & 0x6000) == 0) {
            f1 = f0;
            v2 |= (((androidx.compose.runtime.s)o1).changed(f1) ? 0x4000 : 0x2000);
        }
        else {
            f1 = f0;
        }
        if((0x30000 & v) == 0) {
            if((v1 & 0x20) == 0) {
                e1 = e0;
                v3 = ((androidx.compose.runtime.s)o1).changed(e1) ? 0x20000 : 0x10000;
            }
            else {
                e1 = e0;
                v3 = 0x10000;
            }
            v2 |= v3;
        }
        else {
            e1 = e0;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
        }
        else if((v & 0x180000) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(q0) ? 0x100000 : 0x80000);
        }
        if((0xC00000 & v) == 0) {
            v2 |= (((androidx.compose.runtime.s)o1).changedInstance(l0) ? 0x800000 : 0x400000);
        }
        if((0x492493 & v2) != 4793490 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).startDefaults();
            if((v & 1) == 0 || ((androidx.compose.runtime.s)o1).getDefaultsInvalid()) {
                w2 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    lazyListState3 = lazyListState0;
                }
                else {
                    lazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, ((androidx.compose.runtime.s)o1), 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 4) != 0) {
                    o01 = PaddingKt.PaddingValues-0680j_4(0.0f);
                }
                if((v1 & 8) != 0) {
                    s1 = Arrangement.INSTANCE.getStart();
                }
                if((v1 & 16) != 0) {
                    f1 = g.Companion.getCenterVertically();
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                    e1 = M.INSTANCE.flingBehavior(((androidx.compose.runtime.s)o1), M.$stable);
                }
                q2 = (v1 & 0x40) == 0 ? q0 : null;
                v4 = v2;
                lazyListState2 = lazyListState3;
            }
            else {
                ((androidx.compose.runtime.s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 0x20) != 0) {
                    v2 &= 0xFFF8FFFF;
                }
                w2 = w0;
                q2 = q0;
                v4 = v2;
                lazyListState2 = lazyListState0;
            }
            ((androidx.compose.runtime.s)o1).endDefaults();
            Object object0 = ((androidx.compose.runtime.s)o1).rememberedValue();
            if((((v4 & 0x380000) == 0x100000 ? 1 : 0) | ((0x1C00000 & v4) == 0x800000 ? 1 : 0)) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new j(7, q2, l0);
                ((androidx.compose.runtime.s)o1).updateRememberedValue(object0);
            }
            LazyDslKt.LazyRow(w2, lazyListState2, o01, false, s1, f1, e1, false, ((l)object0), ((androidx.compose.runtime.s)o1), v4 & 0x3FE | 0xE000 & v4 << 3 | 0x70000 & v4 << 3 | v4 << 3 & 0x380000, 0x88);
            w1 = w2;
            lazyListState1 = lazyListState2;
            q1 = q2;
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
            w1 = w0;
            q1 = q0;
            lazyListState1 = lazyListState0;
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(w1, lazyListState1, o01, s1, f1, e1, q1, l0, v, v1));
        }
    }
}

