package net.daum.android.cafe.v5.presentation.screen.composable.util;

import Fa.J;
import Tc.t;
import Tc.v;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.image.u;

public abstract class LazyListPagingStateKt {
    public static final boolean access$onPageEnded$lambda$2(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    public static final void onPageEnded(LazyListState lazyListState0, int v, v v1, a a0, o o0, int v2, int v3) {
        A.checkNotNullParameter(lazyListState0, "<this>");
        A.checkNotNullParameter(v1, "loadState");
        A.checkNotNullParameter(a0, "onLoadMore");
        o o1 = ((s)o0).startRestartGroup(1096635034);
        int v4 = (v2 & 6) == 0 ? (((s)o1).changed(lazyListState0) ? 4 : 2) | v2 : v2;
        if((v3 & 1) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v1) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changedInstance(a0) ? 0x800 : 0x400);
        }
        int v5 = 1;
        if((v4 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            if((v3 & 1) != 0) {
                v = 1;
            }
            Object object0 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.derivedStateOf(new u(lazyListState0, v, 2));
                ((s)o1).updateRememberedValue(object0);
            }
            if(A.areEqual(v1, t.INSTANCE)) {
                ((s)o1).startReplaceGroup(0x8B09A308);
            }
            else {
                ((s)o1).startReplaceGroup(0x8B164B80);
                if((v4 & 0x1C00) != 0x800) {
                    v5 = 0;
                }
                Object object1 = ((s)o1).rememberedValue();
                if((v5 | ((v4 & 0x380) == 0x100 ? 1 : 0)) != 0 || object1 == n0.getEmpty()) {
                    object1 = new p(((a2)object0), v1, a0, null) {
                        final v $loadState;
                        final a $onLoadMore;
                        final a2 $shouldLoadMore$delegate;
                        int label;

                        {
                            this.$shouldLoadMore$delegate = a20;
                            this.$loadState = v0;
                            this.$onLoadMore = a0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1(this.$shouldLoadMore$delegate, this.$loadState, this.$onLoadMore, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    h h0 = j.distinctUntilChanged(j.scan(N1.snapshotFlow(new net.daum.android.cafe.v5.presentation.screen.composable.util.s(this.$shouldLoadMore$delegate, 0)), new Pair(O7.a.boxBoolean(LazyListPagingStateKt.access$onPageEnded$lambda$2(this.$shouldLoadMore$delegate)), O7.a.boxBoolean(LazyListPagingStateKt.access$onPageEnded$lambda$2(this.$shouldLoadMore$delegate))), new q() {
                                        Object L$0;
                                        boolean Z$0;
                                        int label;

                                        {
                                            super(3, d0);
                                        }

                                        @Override  // U7.q
                                        public Object invoke(Object object0, Object object1, Object object2) {
                                            return this.invoke(((Pair)object0), ((Boolean)object1).booleanValue(), ((d)object2));
                                        }

                                        public final Object invoke(Pair pair0, boolean z, d d0) {
                                            net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1.2 lazyListPagingStateKt$onPageEnded$1$1$20 = new net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1.2(d0);
                                            lazyListPagingStateKt$onPageEnded$1$1$20.L$0 = pair0;
                                            lazyListPagingStateKt$onPageEnded$1$1$20.Z$0 = z;
                                            return lazyListPagingStateKt$onPageEnded$1$1$20.invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Pair pair0 = (Pair)this.L$0;
                                            boolean z = this.Z$0;
                                            if(this.label != 0) {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                            r.throwOnFailure(object0);
                                            return new Pair(pair0.getSecond(), O7.a.boxBoolean(z));
                                        }
                                    }));
                                    net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1.3 lazyListPagingStateKt$onPageEnded$1$1$30 = new p(this.$onLoadMore, null) {
                                        final v $loadState;
                                        final a $onLoadMore;
                                        Object L$0;
                                        int label;

                                        {
                                            this.$loadState = v0;
                                            this.$onLoadMore = a0;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            d d1 = new net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1.3(this.$loadState, this.$onLoadMore, d0);
                                            d1.L$0 = object0;
                                            return d1;
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((Pair)object0), ((d)object1));
                                        }

                                        public final Object invoke(Pair pair0, d d0) {
                                            return ((net.daum.android.cafe.v5.presentation.screen.composable.util.LazyListPagingStateKt.onPageEnded.1.1.3)this.create(pair0, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            Pair pair0 = (Pair)this.L$0;
                                            if(this.label != 0) {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                            r.throwOnFailure(object0);
                                            if(((Boolean)pair0.component2()).booleanValue() && (!(this.$loadState instanceof Tc.r) || !((Boolean)pair0.component1()).booleanValue())) {
                                                this.$onLoadMore.invoke();
                                            }
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.label = 1;
                                    return j.collectLatest(h0, lazyListPagingStateKt$onPageEnded$1$1$30, this) == object1 ? object1 : L.INSTANCE;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return L.INSTANCE;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }

                        private static final boolean invokeSuspend$lambda$0(a2 a20) {
                            return LazyListPagingStateKt.access$onPageEnded$lambda$2(a20);
                        }
                    };
                    ((s)o1).updateRememberedValue(object1);
                }
                EffectsKt.LaunchedEffect(v1, ((p)object1), ((s)o1), v4 >> 6 & 14);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new J(lazyListState0, v, v1, a0, v2, v3, 4));
        }
    }
}

