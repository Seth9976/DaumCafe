package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import B.e;
import Tc.n;
import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;
import ud.c;

public abstract class OcafeTableExploreContentsKt {
    public static final void OcafeTableExploreContents(w w0, n n0, boolean z, l l0, a a0, a a1, p p0, o o0, int v, int v1) {
        w w1;
        Boolean boolean1;
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.p p1;
        w w3;
        s s0;
        int v2;
        A.checkNotNullParameter(n0, "pagingItems");
        A.checkNotNullParameter(l0, "onScrolled");
        A.checkNotNullParameter(a0, "onRefresh");
        A.checkNotNullParameter(a1, "onFetchMoreTables");
        A.checkNotNullParameter(p0, "content");
        o o1 = ((s)o0).startRestartGroup(0xB1D4ED8D);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(n0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x4000 : 0x2000);
        }
        if((0x30000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(a1) ? 0x20000 : 0x10000);
        }
        if((0x180000 & v) == 0) {
            v2 |= (((s)o1).changedInstance(p0) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v2) != 0x92492 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            Object object0 = ((s)o1).rememberedValue();
            androidx.compose.runtime.n n1 = o.Companion;
            if(object0 == n1.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.p(l0);
                ((s)o1).updateRememberedValue(object0);
            }
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, ((s)o1), 0, 3);
            Object object1 = ((s)o1).rememberedValue();
            if(object1 == n1.getEmpty()) {
                object1 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v3 = ((I)object1).getCoroutineScope();
            Object object2 = ((s)o1).rememberedValue();
            if(object2 == n1.getEmpty()) {
                object2 = N1.derivedStateOf(new net.daum.android.cafe.activity.cafe.menu.view.a(lazyListState0, 29));
                ((s)o1).updateRememberedValue(object2);
            }
            Boolean boolean0 = Boolean.valueOf(z);
            boolean z1 = ((s)o1).changedInstance(v3);
            boolean z2 = ((s)o1).changed(lazyListState0);
            Object object3 = ((s)o1).rememberedValue();
            if(((v2 & 0x380) == 0x100 | z1 | z2 | ((v2 & 0x1C00) == 0x800 ? 1 : 0)) != 0 || object3 == n1.getEmpty()) {
                p1 = (net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.p)object0;
                s0 = (s)o1;
                w3 = w2;
                boolean1 = boolean0;
                net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt.OcafeTableExploreContents.1.1 ocafeTableExploreContentsKt$OcafeTableExploreContents$1$10 = new p(z, v3, lazyListState0, l0, null) {
                    final LazyListState $listState;
                    final l $onScrolled;
                    final V $scope;
                    final boolean $scrollTop;
                    int label;

                    {
                        this.$scrollTop = z;
                        this.$scope = v0;
                        this.$listState = lazyListState0;
                        this.$onScrolled = l0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt.OcafeTableExploreContents.1.1(this.$scrollTop, this.$scope, this.$listState, this.$onScrolled, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt.OcafeTableExploreContents.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(this.$scrollTop) {
                            net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt.OcafeTableExploreContents.1.1.1 ocafeTableExploreContentsKt$OcafeTableExploreContents$1$1$10 = new p(this.$onScrolled, null) {
                                final LazyListState $listState;
                                final l $onScrolled;
                                int label;

                                {
                                    this.$listState = lazyListState0;
                                    this.$onScrolled = l0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt.OcafeTableExploreContents.1.1.1(this.$listState, this.$onScrolled, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt.OcafeTableExploreContents.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            this.label = 1;
                                            if(LazyListState.animateScrollToItem$default(this.$listState, 0, 0, this, 2, null) == object1) {
                                                return object1;
                                            }
                                            break;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    this.$onScrolled.invoke(O7.a.boxBoolean(false));
                                    return L.INSTANCE;
                                }
                            };
                            kotlinx.coroutines.l.launch$default(this.$scope, null, null, ocafeTableExploreContentsKt$OcafeTableExploreContents$1$1$10, 3, null);
                        }
                        return L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(ocafeTableExploreContentsKt$OcafeTableExploreContents$1$10);
                object3 = ocafeTableExploreContentsKt$OcafeTableExploreContents$1$10;
            }
            else {
                s0 = (s)o1;
                w3 = w2;
                p1 = (net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.p)object0;
                boolean1 = boolean0;
            }
            EffectsKt.LaunchedEffect(boolean1, ((p)object3), s0, v2 >> 6 & 14);
            t t0 = w.Companion;
            androidx.compose.ui.d d0 = g.Companion;
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(d0.getTopStart(), false);
            int v4 = k.getCurrentCompositeKeyHash(s0, 0);
            F f0 = s0.getCurrentCompositionLocalMap();
            w w4 = androidx.compose.ui.n.materializeModifier(s0, t0);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a2 = f1.getConstructor();
            if(s0.getApplier() == null) {
                k.invalidApplier();
            }
            s0.startReusableNode();
            if(s0.getInserting()) {
                s0.createNode(a2);
            }
            else {
                s0.useNode();
            }
            p p2 = z.e(f1, s0, n00, s0, f0);
            if(s0.getInserting() || !A.areEqual(s0.rememberedValue(), v4)) {
                z.w(v4, s0, v4, p2);
            }
            Updater.set-impl(s0, w4, f1.getSetModifier());
            w w5 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(b.nestedScroll$default(w3, p1, null, 2, null), 0.0f, 1, null), c.INSTANCE.getColors(s0, 6).getBgFeed(s0, 0), null, 2, null);
            boolean z3 = n0.isLoading();
            androidx.compose.runtime.internal.a a3 = androidx.compose.runtime.internal.b.rememberComposableLambda(0x73B716BC, true, new net.daum.android.cafe.v5.presentation.screen.home.composable.item.I(lazyListState0, n0, a1, a0, p0, 1), s0, 54);
            BoxScopeInstance boxScopeInstance0 = BoxScopeInstance.INSTANCE;
            CafePullRefreshKt.CafePullRefreshContent(w5, false, z3, a0, net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.b.INSTANCE.getLambda$1493263163$app_prodRelease(), a3, s0, v2 >> 3 & 0x1C00 | 0x36000, 2);
            if(((Boolean)((a2)object2).getValue()).booleanValue()) {
                s0.startReplaceGroup(0x25DF68F7);
                net.daum.android.cafe.v5.presentation.screen.composable.cafe.b.CafeBottomShadow(boxScopeInstance0.align(t0, d0.getTopCenter()), s0, 0, 0);
            }
            else {
                s0.startReplaceGroup(0x25A5DD2F);
            }
            s0.endReplaceGroup();
            s0.endNode();
            w1 = w3;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.c(w1, n0, z, l0, a0, a1, p0, v, v1));
        }
    }
}

