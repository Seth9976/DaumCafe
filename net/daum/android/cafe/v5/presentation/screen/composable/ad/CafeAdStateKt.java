package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.compose.p;
import com.kakao.adfit.ads.media.NativeAdBinder;
import java.util.Map;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.t;

public abstract class CafeAdStateKt {
    public static final void access$rememberCafeAdState$lambda$2(D0 d00, i i0) {
        d00.setValue(i0);
    }

    public static final i rememberCafeAdState(F f0, CafeAdLoader cafeAdLoader0, long v, o o0, int v1, int v2) {
        F f1 = (v2 & 1) == 0 ? f0 : ((F)((s)o0).consume(p.getLocalLifecycleOwner()));
        CafeAdLoader cafeAdLoader1 = (v2 & 2) == 0 ? cafeAdLoader0 : ((CafeAdLoader)((s)o0).consume(CafeAdLoaderKt.getLocalAdLoader()));
        Object object0 = ((s)o0).rememberedValue();
        n n0 = o.Companion;
        int v3 = 0;
        if(object0 == n0.getEmpty()) {
            object0 = S1.mutableStateOf$default(new h(false), null, 2, null);
            ((s)o0).updateRememberedValue(object0);
        }
        t t0 = cafeAdLoader1 == null ? null : cafeAdLoader1.getLoadState();
        if(t0 == null) {
            ((s)o0).startReplaceGroup(0x67220765);
        }
        else {
            ((s)o0).startReplaceGroup(1731062364);
            Long long0 = v;
            boolean z = ((s)o0).changedInstance(f1);
            boolean z1 = ((s)o0).changedInstance(t0);
            if((v1 & 0x380 ^ 0x180) > 0x100 && ((s)o0).changed(v) || (v1 & 0x180) == 0x100) {
                v3 = 1;
            }
            Object object1 = ((s)o0).rememberedValue();
            if((z | z1 | v3) != 0 || object1 == n0.getEmpty()) {
                net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1 cafeAdStateKt$rememberCafeAdState$1$10 = new U7.p(f1, t0, v, ((D0)object0), null) {
                    final t $flow;
                    final F $lifecycleOwner;
                    final long $loadId;
                    final D0 $state$delegate;
                    int label;

                    {
                        this.$lifecycleOwner = f0;
                        this.$flow = t0;
                        this.$loadId = v;
                        this.$state$delegate = d00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1(this.$lifecycleOwner, this.$flow, this.$loadId, this.$state$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1.1 cafeAdStateKt$rememberCafeAdState$1$1$10 = new U7.p(this.$loadId, this.$state$delegate, null) {
                                    final t $flow;
                                    final long $loadId;
                                    final D0 $state$delegate;
                                    int label;

                                    {
                                        this.$flow = t0;
                                        this.$loadId = v;
                                        this.$state$delegate = d00;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1.1(this.$flow, this.$loadId, this.$state$delegate, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1.1.1 cafeAdStateKt$rememberCafeAdState$1$1$1$10 = new U7.p(this.$state$delegate, null) {
                                                    final long $loadId;
                                                    final D0 $state$delegate;
                                                    Object L$0;
                                                    int label;

                                                    {
                                                        this.$loadId = v;
                                                        this.$state$delegate = d00;
                                                        super(2, d0);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final d create(Object object0, d d0) {
                                                        d d1 = new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1.1.1(this.$loadId, this.$state$delegate, d0);
                                                        d1.L$0 = object0;
                                                        return d1;
                                                    }

                                                    @Override  // U7.p
                                                    public Object invoke(Object object0, Object object1) {
                                                        return this.invoke(((CafeAsyncState)object0), ((d)object1));
                                                    }

                                                    public final Object invoke(CafeAsyncState cafeAsyncState0, d d0) {
                                                        return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdStateKt.rememberCafeAdState.1.1.1.1)this.create(cafeAsyncState0, d0)).invokeSuspend(L.INSTANCE);
                                                    }

                                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                    public final Object invokeSuspend(Object object0) {
                                                        g g0;
                                                        CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$0;
                                                        if(this.label != 0) {
                                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                        }
                                                        r.throwOnFailure(object0);
                                                        Map map0 = (Map)cafeAsyncState0.getData();
                                                        NativeAdBinder nativeAdBinder0 = map0 == null ? null : ((NativeAdBinder)map0.get(O7.a.boxLong(this.$loadId)));
                                                        D0 d00 = this.$state$delegate;
                                                        if(!(cafeAsyncState0 instanceof Success) || nativeAdBinder0 == null) {
                                                            g0 = cafeAsyncState0 instanceof Error ? new h(true) : new h(false);
                                                        }
                                                        else {
                                                            g0 = new g(nativeAdBinder0);
                                                        }
                                                        CafeAdStateKt.access$rememberCafeAdState$lambda$2(d00, g0);
                                                        return L.INSTANCE;
                                                    }
                                                };
                                                this.label = 1;
                                                return j.collectLatest(this.$flow, cafeAdStateKt$rememberCafeAdState$1$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                                this.label = 1;
                                return RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycleOwner, Lifecycle.State.STARTED, cafeAdStateKt$rememberCafeAdState$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                ((s)o0).updateRememberedValue(cafeAdStateKt$rememberCafeAdState$1$10);
                object1 = cafeAdStateKt$rememberCafeAdState$1$10;
            }
            EffectsKt.LaunchedEffect(f1, t0, long0, ((U7.p)object1), ((s)o0), v1 & 910);
        }
        ((s)o0).endReplaceGroup();
        return (i)((D0)object0).getValue();
    }
}

