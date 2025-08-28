package net.daum.android.cafe.v5.presentation.screen.composable.common.lazy;

import U7.a;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.f;
import androidx.compose.foundation.gestures.ScrollExtensionsKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.compose.p;
import androidx.lifecycle.y;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;

public abstract class CafeLazyListStateKt {
    public static final int access$rememberCafeAutoScrollLazyListState$lambda$2(A0 a00) {
        return a00.getIntValue();
    }

    public static final void access$rememberCafeAutoScrollLazyListState$lambda$3(A0 a00, int v) {
        a00.setIntValue(v);
    }

    public static final LazyListState rememberCafeAutoScrollLazyListState(int v, int v1, boolean z, long v2, float f, int v3, o o0, int v4, int v5) {
        long v6 = (v5 & 8) == 0 ? v2 : 2000L;
        int v7 = (v5 & 0x20) == 0 ? v3 : 500;
        s s0 = (s)o0;
        y y0 = ((F)s0.consume(p.getLocalLifecycleOwner())).getLifecycle();
        LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, s0, 0, 3);
        Object object0 = s0.rememberedValue();
        n n0 = o.Companion;
        if(object0 == n0.getEmpty()) {
            object0 = new e(6);
            s0.updateRememberedValue(object0);
        }
        Object object1 = RememberSaveableKt.rememberSaveable(new Object[0], null, null, ((a)object0), s0, 0, 6);
        int v8 = v - v1 + 1;
        Boolean boolean0 = Boolean.valueOf(z);
        boolean z1 = s0.changedInstance(y0);
        boolean z2 = s0.changed(lazyListState0);
        boolean z3 = s0.changed(((A0)object1));
        int v9 = ((v4 & 0x380 ^ 0x180) <= 0x100 || !s0.changed(z)) && (v4 & 0x180) != 0x100 ? 0 : 1;
        int v10 = ((v4 & 0x1C00 ^ 0xC00) <= 0x800 || !s0.changed(v6)) && (v4 & 0xC00) != 0x800 ? 0 : 1;
        boolean z4 = s0.changed(v8);
        Object object2 = s0.rememberedValue();
        if((z1 | z2 | z3 | v9 | v10 | z4) != 0 || object2 == n0.getEmpty()) {
            net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.1.1 cafeLazyListStateKt$rememberCafeAutoScrollLazyListState$1$10 = new U7.p(y0, lazyListState0, z, v6, v8, ((A0)object1), null) {
                final boolean $autoScrollEnabled;
                final long $autoScrollInterval;
                final int $lastStartIndex;
                final y $lifecycle;
                final LazyListState $listState;
                final A0 $scrollIndex$delegate;
                int label;

                {
                    this.$lifecycle = y0;
                    this.$listState = lazyListState0;
                    this.$autoScrollEnabled = z;
                    this.$autoScrollInterval = v;
                    this.$lastStartIndex = v1;
                    this.$scrollIndex$delegate = a00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.1.1(this.$lifecycle, this.$listState, this.$autoScrollEnabled, this.$autoScrollInterval, this.$lastStartIndex, this.$scrollIndex$delegate, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.1.1.1 cafeLazyListStateKt$rememberCafeAutoScrollLazyListState$1$1$10 = new U7.p(this.$autoScrollEnabled, this.$autoScrollInterval, this.$lastStartIndex, this.$scrollIndex$delegate, null) {
                                final boolean $autoScrollEnabled;
                                final long $autoScrollInterval;
                                final int $lastStartIndex;
                                final LazyListState $listState;
                                final A0 $scrollIndex$delegate;
                                int label;

                                {
                                    this.$listState = lazyListState0;
                                    this.$autoScrollEnabled = z;
                                    this.$autoScrollInterval = v;
                                    this.$lastStartIndex = v1;
                                    this.$scrollIndex$delegate = a00;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.1.1.1(this.$listState, this.$autoScrollEnabled, this.$autoScrollInterval, this.$lastStartIndex, this.$scrollIndex$delegate, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            int v = CafeLazyListStateKt.access$rememberCafeAutoScrollLazyListState$lambda$2(this.$scrollIndex$delegate);
                                            this.label = 1;
                                            if(LazyListState.scrollToItem$default(this.$listState, v, 0, this, 2, null) != object1) {
                                                goto label_13;
                                            }
                                            return object1;
                                        }
                                        case 1: {
                                            r.throwOnFailure(object0);
                                            goto label_13;
                                        }
                                        case 2: {
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    while(true) {
                                        int v1 = CafeLazyListStateKt.access$rememberCafeAutoScrollLazyListState$lambda$2(this.$scrollIndex$delegate);
                                        CafeLazyListStateKt.access$rememberCafeAutoScrollLazyListState$lambda$3(this.$scrollIndex$delegate, (v1 + 1) % this.$lastStartIndex);
                                    label_13:
                                        if(!this.$autoScrollEnabled) {
                                            break;
                                        }
                                        this.label = 2;
                                        if(DelayKt.delay(this.$autoScrollInterval, this) != object1) {
                                            continue;
                                        }
                                        return object1;
                                    }
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycle, Lifecycle.State.RESUMED, cafeLazyListStateKt$rememberCafeAutoScrollLazyListState$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
            s0.updateRememberedValue(cafeLazyListStateKt$rememberCafeAutoScrollLazyListState$1$10);
            object2 = cafeLazyListStateKt$rememberCafeAutoScrollLazyListState$1$10;
        }
        EffectsKt.LaunchedEffect(y0, boolean0, ((U7.p)object2), s0, v4 >> 3 & 0x70);
        Integer integer0 = ((A0)object1).getIntValue();
        boolean z5 = s0.changed(((A0)object1));
        boolean z6 = s0.changed(lazyListState0);
        int v11 = ((0xE000 & v4 ^ 0x6000) <= 0x4000 || !s0.changed(f)) && (v4 & 0x6000) != 0x4000 ? 0 : 1;
        int v12 = ((0x70000 & v4 ^ 0x30000) <= 0x20000 || !s0.changed(v7)) && (v4 & 0x30000) != 0x20000 ? 0 : 1;
        Object object3 = s0.rememberedValue();
        if((z5 | z6 | v11 | v12) != 0 || object3 == n0.getEmpty()) {
            object3 = new U7.p(lazyListState0, f, v7, ((A0)object1), null) {
                final LazyListState $listState;
                final int $scrollDuration;
                final A0 $scrollIndex$delegate;
                final float $scrollValue;
                int label;

                {
                    this.$listState = lazyListState0;
                    this.$scrollValue = f;
                    this.$scrollDuration = v;
                    this.$scrollIndex$delegate = a00;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.2.1(this.$listState, this.$scrollValue, this.$scrollDuration, this.$scrollIndex$delegate, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyListStateKt.rememberCafeAutoScrollLazyListState.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            if(CafeLazyListStateKt.access$rememberCafeAutoScrollLazyListState$lambda$2(this.$scrollIndex$delegate) == 0) {
                                int v = CafeLazyListStateKt.access$rememberCafeAutoScrollLazyListState$lambda$2(this.$scrollIndex$delegate);
                                this.label = 1;
                                if(LazyListState.scrollToItem$default(this.$listState, v, 0, this, 2, null) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                E0 e00 = f.tween$default(this.$scrollDuration, 0, null, 6, null);
                                this.label = 2;
                                if(ScrollExtensionsKt.animateScrollBy(this.$listState, this.$scrollValue, e00, this) == object1) {
                                    return object1;
                                }
                            }
                            return L.INSTANCE;
                        }
                        case 1: 
                        case 2: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            };
            s0.updateRememberedValue(object3);
        }
        EffectsKt.LaunchedEffect(integer0, ((U7.p)object3), s0, 0);
        return lazyListState0;
    }
}

