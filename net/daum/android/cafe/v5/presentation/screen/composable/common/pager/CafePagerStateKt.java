package net.daum.android.cafe.v5.presentation.screen.composable.common.pager;

import U7.a;
import U7.p;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;

public abstract class CafePagerStateKt {
    public static final PagerState rememberInfiniteLoopPagerState(int v, long v1, e e0, o o0, int v2, int v3) {
        long v4 = (v3 & 2) == 0 ? v1 : 2000L;
        e e1 = (v3 & 4) == 0 ? e0 : f.spring$default(0.0f, 0.0f, null, 7, null);
        boolean z = ((s)o0).changed(0x7FFF);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new net.daum.android.cafe.v5.presentation.screen.composable.ad.e(8);
            ((s)o0).updateRememberedValue(object0);
        }
        PagerState pagerState0 = PagerStateKt.rememberPagerState(0, 0.0f, ((a)object0), ((s)o0), 0, 3);
        L l0 = L.INSTANCE;
        boolean z1 = ((s)o0).changed(0x7FFF);
        boolean z2 = true;
        boolean z3 = (v2 & 14 ^ 6) > 4 && ((s)o0).changed(v) || (v2 & 6) == 4;
        boolean z4 = ((s)o0).changed(pagerState0);
        Object object1 = ((s)o0).rememberedValue();
        if((z3 | z1 | z4) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new p(0x7FFF, v, pagerState0, null) {
                final int $itemCount;
                final int $itemMaxCount;
                final PagerState $pagerState;
                int I$0;
                int label;

                {
                    this.$itemMaxCount = v;
                    this.$itemCount = v1;
                    this.$pagerState = pagerState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.1.1(this.$itemMaxCount, this.$itemCount, this.$pagerState, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            int v;
                            for(v = this.$itemMaxCount / 2; v % this.$itemCount != 0; ++v) {
                            }
                            this.I$0 = v;
                            this.label = 1;
                            return PagerState.scrollToPage$default(this.$pagerState, v, 0.0f, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
            };
            ((s)o0).updateRememberedValue(object1);
        }
        EffectsKt.LaunchedEffect(l0, ((p)object1), ((s)o0), 6);
        Integer integer0 = pagerState0.getCurrentPage();
        if(((v2 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(v4)) && (v2 & 0x30) != 0x20) {
            z2 = false;
        }
        boolean z5 = ((s)o0).changed(0x7FFF);
        boolean z6 = ((s)o0).changed(pagerState0);
        boolean z7 = ((s)o0).changedInstance(e1);
        Object object2 = ((s)o0).rememberedValue();
        if((z5 | z2 | z6 | z7) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new p(v4, pagerState0, 0x7FFF, e1, null) {
                final e $animationSpec;
                final long $autoScrollTime;
                final int $itemMaxCount;
                final PagerState $pagerState;
                private Object L$0;
                int label;

                {
                    this.$autoScrollTime = v;
                    this.$pagerState = pagerState0;
                    this.$itemMaxCount = v1;
                    this.$animationSpec = e0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1(this.$autoScrollTime, this.$pagerState, this.$itemMaxCount, this.$animationSpec, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    V v0 = (V)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    l.launch$default(v0, null, null, new p(this.$pagerState, this.$itemMaxCount, this.$animationSpec, null) {
                        final e $animationSpec;
                        final long $autoScrollTime;
                        final int $itemMaxCount;
                        final PagerState $pagerState;
                        int label;

                        {
                            this.$autoScrollTime = v;
                            this.$pagerState = pagerState0;
                            this.$itemMaxCount = v1;
                            this.$animationSpec = e0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1.1(this.$autoScrollTime, this.$pagerState, this.$itemMaxCount, this.$animationSpec, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 1: {
                                    r.throwOnFailure(object0);
                                    break;
                                }
                                case 0: 
                                case 2: {
                                    r.throwOnFailure(object0);
                                    goto label_10;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            do {
                                net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1.1.1 cafePagerStateKt$rememberInfiniteLoopPagerState$2$1$1$10 = new p(this.$itemMaxCount, this.$animationSpec, null) {
                                    final e $animationSpec;
                                    final int $itemMaxCount;
                                    final PagerState $pagerState;
                                    int label;

                                    {
                                        this.$pagerState = pagerState0;
                                        this.$itemMaxCount = v;
                                        this.$animationSpec = e0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1.1.1(this.$pagerState, this.$itemMaxCount, this.$animationSpec, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.composable.common.pager.CafePagerStateKt.rememberInfiniteLoopPagerState.2.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                int v = this.$pagerState.getCurrentPage();
                                                if(v + 1 >= 0 && v + 1 <= this.$itemMaxCount) {
                                                    int v1 = this.$pagerState.getCurrentPage();
                                                    this.label = 1;
                                                    if(PagerState.animateScrollToPage$default(this.$pagerState, v1 + 1, 0.0f, this.$animationSpec, this, 2, null) == object1) {
                                                        return object1;
                                                    }
                                                }
                                                return L.INSTANCE;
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
                                };
                                this.label = 2;
                                if(j.withContext(e1.INSTANCE, cafePagerStateKt$rememberInfiniteLoopPagerState$2$1$1$10, this) == object1) {
                                    return object1;
                                }
                            label_10:
                                this.label = 1;
                            }
                            while(DelayKt.delay(this.$autoScrollTime, this) != object1);
                            return object1;
                        }
                    }, 3, null);
                    return L.INSTANCE;
                }
            };
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(integer0, ((p)object2), ((s)o0), 0);
        return pagerState0;
    }
}

