package net.daum.android.cafe.v5.presentation.screen.composable.common.lazy;

import Fa.U;
import Tc.l;
import Tc.u;
import Tc.v;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import ld.e;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateKt;
import net.daum.android.cafe.v5.presentation.model.OcafeErrorKt;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.d;
import net.daum.android.cafe.v5.presentation.screen.composable.common.I;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public abstract class CafeLazyColumnKt {
    public static final void CafeLazyColumn(w w0, LazyListState lazyListState0, l l0, boolean z, ErrorLayoutType errorLayoutType0, U7.l l1, U7.l l2, q q0, p p0, o o0, int v, int v1) {
        U7.l l5;
        boolean z2;
        q q1;
        ErrorLayoutType errorLayoutType1;
        LazyListState lazyListState1;
        w w1;
        s s1;
        int v5;
        q q2;
        ErrorLayoutType errorLayoutType2;
        LazyListState lazyListState2;
        w w2;
        U7.l l6;
        ErrorLayoutType errorLayoutType3;
        LazyListState lazyListState3;
        U7.l l4;
        U7.l l3;
        boolean z1;
        int v2;
        A.checkNotNullParameter(l0, "lazyListItems");
        A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0xF2E758EE);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(lazyListState0) ? 16 : 0x20);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(l0) ? 0x100 : 0x80);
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
            v2 |= ((v1 & 16) != 0 || !((s)o1).changed((errorLayoutType0 == null ? -1 : errorLayoutType0.ordinal())) ? 0x2000 : 0x4000);
        }
        if((v1 & 0x20) != 0) {
            v2 |= 0x30000;
            l3 = l1;
        }
        else if((0x30000 & v) == 0) {
            l3 = l1;
            v2 |= (((s)o1).changedInstance(l3) ? 0x20000 : 0x10000);
        }
        else {
            l3 = l1;
        }
        if((v1 & 0x40) != 0) {
            v2 |= 0x180000;
            l4 = l2;
        }
        else if((v & 0x180000) == 0) {
            l4 = l2;
            v2 |= (((s)o1).changedInstance(l4) ? 0x100000 : 0x80000);
        }
        else {
            l4 = l2;
        }
        if((v1 & 0x80) != 0) {
            v2 |= 0xC00000;
        }
        else if((v & 0xC00000) == 0) {
            v2 |= (((s)o1).changedInstance(q0) ? 0x800000 : 0x400000);
        }
        if((0x6000000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x4000000 : 0x2000000);
        }
        if((0x2492493 & v2) != 0x2492492 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    lazyListState3 = lazyListState0;
                }
                else {
                    lazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, s0, 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 8) != 0) {
                    z1 = true;
                }
                if((v1 & 16) == 0) {
                    errorLayoutType3 = errorLayoutType0;
                }
                else {
                    errorLayoutType3 = l0.getLoadState().getErrorLayout();
                    v2 &= 0xFFFF1FFF;
                }
                if((v1 & 0x20) == 0) {
                    l6 = l3;
                }
                else {
                    Object object0 = s0.rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = new I(5);
                        s0.updateRememberedValue(object0);
                    }
                    l6 = (U7.l)object0;
                }
                if((v1 & 0x40) != 0) {
                    l4 = null;
                }
                if((v1 & 0x80) == 0) {
                    q2 = q0;
                    lazyListState2 = lazyListState3;
                    errorLayoutType2 = errorLayoutType3;
                    l3 = l6;
                }
                else {
                    lazyListState2 = lazyListState3;
                    errorLayoutType2 = errorLayoutType3;
                    l3 = l6;
                    q2 = null;
                }
                w2 = w3;
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 16) != 0) {
                    v2 &= 0xFFFF1FFF;
                }
                w2 = w0;
                lazyListState2 = lazyListState0;
                errorLayoutType2 = errorLayoutType0;
                q2 = q0;
            }
            s0.endDefaults();
            if(z1) {
                s0.startReplaceGroup(0xF82DC02B);
                CafeLazyColumnKt.scrollToTopOnLoadState(lazyListState2, l0.getLoadState(), s0, v2 >> 3 & 14);
            }
            else {
                s0.startReplaceGroup(0xF8069674);
            }
            s0.endReplaceGroup();
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v3 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v3)) {
                z.w(v3, s0, v3, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            t t0 = w.Companion;
            w w5 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            int v4 = ((0xE000 & v2 ^ 0x6000) <= 0x4000 || !s0.changed(errorLayoutType2.ordinal())) && (v2 & 0x6000) != 0x4000 ? 0 : 1;
            Object object1 = s0.rememberedValue();
            if((((0x1C00000 & v2) == 0x800000 ? 1 : 0) | v4 | ((0xE000000 & v2) == 0x4000000 ? 1 : 0) | ((v2 & 0x380) == 0x100 ? 1 : 0) | ((0x380000 & v2) == 0x100000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                v5 = v2;
                s1 = s0;
                hd.o o2 = new hd.o(q2, errorLayoutType2, p0, l0, l4);
                s1.updateRememberedValue(o2);
                object1 = o2;
            }
            else {
                v5 = v2;
                s1 = s0;
            }
            LazyDslKt.LazyColumn(w5, lazyListState2, null, false, null, null, null, false, ((U7.l)object1), s1, v5 & 0x70 | 6, 0xFC);
            if(OcafeErrorKt.hasLayout(errorLayoutType2)) {
                s1.startReplaceGroup(0x6A39CE0E);
                d.CafeErrorLayout(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), errorLayoutType2, l3, s1, v5 >> 9 & 0x70 | 6 | v5 >> 9 & 0x380, 0);
            }
            else {
                s1.startReplaceGroup(0x6A08B76E);
            }
            s1.endReplaceGroup();
            s1.endNode();
            lazyListState1 = lazyListState2;
            errorLayoutType1 = errorLayoutType2;
            z2 = z1;
            l5 = l3;
            w1 = w2;
            q1 = q2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            lazyListState1 = lazyListState0;
            errorLayoutType1 = errorLayoutType0;
            q1 = q0;
            z2 = z1;
            l5 = l3;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.a(w1, lazyListState1, l0, z2, errorLayoutType1, l5, l4, q1, p0, v, v1));
        }
    }

    public static final void CafeLazyColumn(w w0, LazyListState lazyListState0, CafeAsyncState cafeAsyncState0, U7.l l0, q q0, p p0, o o0, int v, int v1) {
        U7.l l2;
        LazyListState lazyListState1;
        w w1;
        int v6;
        int v3;
        LazyListState lazyListState2;
        U7.l l3;
        w w2;
        LazyListState lazyListState3;
        q q1;
        U7.l l1;
        int v2;
        A.checkNotNullParameter(cafeAsyncState0, "state");
        A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(-291259260);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changed(lazyListState0) ? 16 : 0x20);
        }
        if((v & 0x180) == 0) {
            v2 |= (((v & 0x200) == 0 ? ((s)o1).changed(cafeAsyncState0) : ((s)o1).changedInstance(cafeAsyncState0)) ? 0x100 : 0x80);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
            l1 = l0;
        }
        else if((v & 0xC00) == 0) {
            l1 = l0;
            v2 |= (((s)o1).changedInstance(l1) ? 0x800 : 0x400);
        }
        else {
            l1 = l0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
            q1 = q0;
        }
        else if((v & 0x6000) == 0) {
            q1 = q0;
            v2 |= (((s)o1).changedInstance(q1) ? 0x4000 : 0x2000);
        }
        else {
            q1 = q0;
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x20000 : 0x10000);
        }
        if((74899 & v2) != 74898 || !((s)o1).getSkipping()) {
            s s0 = (s)o1;
            s0.startDefaults();
            if((v & 1) == 0 || s0.getDefaultsInvalid()) {
                w w3 = (v1 & 1) == 0 ? w0 : w.Companion;
                if((v1 & 2) == 0) {
                    lazyListState3 = lazyListState0;
                }
                else {
                    lazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, s0, 0, 3);
                    v2 &= 0xFFFFFF8F;
                }
                if((v1 & 8) != 0) {
                    Object object0 = s0.rememberedValue();
                    if(object0 == o.Companion.getEmpty()) {
                        object0 = new I(4);
                        s0.updateRememberedValue(object0);
                    }
                    l1 = (U7.l)object0;
                }
                if((v1 & 16) == 0) {
                    w2 = w3;
                    v3 = v2;
                    l3 = l1;
                }
                else {
                    w2 = w3;
                    v3 = v2;
                    l3 = l1;
                    q1 = null;
                }
                lazyListState2 = lazyListState3;
            }
            else {
                s0.skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
                w2 = w0;
                l3 = l1;
                lazyListState2 = lazyListState0;
                v3 = v2;
            }
            s0.endDefaults();
            ErrorLayoutType errorLayoutType0 = CafeAsyncStateKt.errorLayoutIfShowing(cafeAsyncState0);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = n.materializeModifier(s0, w2);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a0);
            }
            else {
                s0.useNode();
            }
            p p1 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p1);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            t t0 = w.Companion;
            w w5 = SizeKt.fillMaxSize$default(t0, 0.0f, 1, null);
            boolean z = s0.changed((errorLayoutType0 == null ? -1 : errorLayoutType0.ordinal()));
            int v5 = (v3 & 0x380) == 0x100 || (v3 & 0x200) != 0 && s0.changedInstance(cafeAsyncState0) ? 1 : 0;
            Object object1 = s0.rememberedValue();
            if(((0xE000 & v3) == 0x4000 | z | v5 | ((0x70000 & v3) == 0x20000 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                v6 = v3;
                e e0 = new e(5, q1, errorLayoutType0, cafeAsyncState0, p0);
                s0.updateRememberedValue(e0);
                object1 = e0;
            }
            else {
                v6 = v3;
            }
            LazyDslKt.LazyColumn(w5, lazyListState2, null, false, null, null, null, false, ((U7.l)object1), s0, v6 & 0x70 | 6, 0xFC);
            if(errorLayoutType0 == null) {
                s0.startReplaceGroup(0x1FAA6F64);
            }
            else {
                s0.startReplaceGroup(0x1FC6B9C4);
                d.CafeErrorLayout(SizeKt.fillMaxSize$default(t0, 0.0f, 1, null), errorLayoutType0, l3, s0, v6 >> 3 & 0x380 | 6, 0);
            }
            s0.endReplaceGroup();
            s0.endNode();
            w1 = w2;
            lazyListState1 = lazyListState2;
            l2 = l3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            lazyListState1 = lazyListState0;
            l2 = l1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.a(w1, lazyListState1, cafeAsyncState0, l2, q1, p0, v, v1, 1));
        }
    }

    public static final boolean access$scrollToTopOnLoadState$lambda$16(D0 d00) {
        return ((Boolean)d00.getValue()).booleanValue();
    }

    public static final void access$scrollToTopOnLoadState$lambda$17(D0 d00, boolean z) {
        d00.setValue(Boolean.valueOf(z));
    }

    public static final void scrollToTopOnLoadState(LazyListState lazyListState0, v v0, o o0, int v1) {
        A.checkNotNullParameter(lazyListState0, "<this>");
        A.checkNotNullParameter(v0, "loadState");
        o o1 = ((s)o0).startRestartGroup(-828880825);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(lazyListState0) ? 4 : 2) | v1 : v1;
        if((v1 & 0x30) == 0) {
            v2 |= (((s)o1).changed(v0) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
                ((s)o1).updateRememberedValue(object0);
            }
            Object object1 = ((s)o1).rememberedValue();
            if((((v2 & 0x70) == 0x20 ? 1 : 0) | ((v2 & 14) == 4 ? 1 : 0)) != 0 || object1 == n0.getEmpty()) {
                object1 = new p(v0, lazyListState0, ((D0)object0), null) {
                    final v $loadState;
                    final D0 $shouldScrollToTop$delegate;
                    final LazyListState $this_scrollToTopOnLoadState;
                    int label;

                    {
                        this.$loadState = v0;
                        this.$this_scrollToTopOnLoadState = lazyListState0;
                        this.$shouldScrollToTop$delegate = d00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyColumnKt.scrollToTopOnLoadState.1.1(this.$loadState, this.$this_scrollToTopOnLoadState, this.$shouldScrollToTop$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(V v0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyColumnKt.scrollToTopOnLoadState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                v v0 = this.$loadState;
                                if(v0 instanceof Tc.t) {
                                    CafeLazyColumnKt.access$scrollToTopOnLoadState$lambda$17(this.$shouldScrollToTop$delegate, true);
                                    return L.INSTANCE;
                                }
                                if(v0 instanceof u && CafeLazyColumnKt.access$scrollToTopOnLoadState$lambda$16(this.$shouldScrollToTop$delegate)) {
                                    this.label = 1;
                                    if(LazyListState.scrollToItem$default(this.$this_scrollToTopOnLoadState, 0, 0, this, 2, null) == object1) {
                                        return object1;
                                    }
                                    CafeLazyColumnKt.access$scrollToTopOnLoadState$lambda$17(this.$shouldScrollToTop$delegate, false);
                                    return L.INSTANCE;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                CafeLazyColumnKt.access$scrollToTopOnLoadState$lambda$17(this.$shouldScrollToTop$delegate, false);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(v0, ((p)object1), ((s)o1), v2 >> 3 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(lazyListState0, v0, v1, 2));
        }
    }
}

