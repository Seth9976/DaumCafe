package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import O7.f;
import U7.p;
import android.content.Context;
import androidx.lifecycle.F;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Initial;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

public final class CafeAdLoader implements CafeFlow {
    public static final int $stable;
    public final Context a;
    public final F b;
    public final CafeAdManager.Type c;
    public final V d;
    public final t e;

    public CafeAdLoader(Context context0, F f0, V v0, CafeAdManager.Type cafeAdManager$Type0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "lifecycleOwner");
        A.checkNotNullParameter(v0, "coroutineScope");
        A.checkNotNullParameter(cafeAdManager$Type0, "type");
        super();
        this.a = context0;
        this.b = f0;
        this.c = cafeAdManager$Type0;
        m m0 = v0.getCoroutineContext();
        this.d = W.CoroutineScope(m0.plus(Q0.Job(((N0)m0.get(N0.Key)))));
        this.e = CafeFlow.Companion.stateFlow(Initial.INSTANCE);
    }

    public final void dispose() {
        W.cancel$default(this.d, null, 1, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(r r0, Object object0, d d0) {
        return CafeFlow.super.emit(r0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object emit(t t0, Object object0, d d0) {
        return CafeFlow.super.emit(t0, object0, d0);
    }

    public final t getLoadState() {
        return this.e;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object invoke(t t0) {
        return CafeFlow.super.invoke(t0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValue(r r0) {
        return CafeFlow.super.lastValue(r0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object lastValueOrNull(r r0) {
        return CafeFlow.super.lastValueOrNull(r0);
    }

    public final N0 load(List list0) {
        A.checkNotNullParameter(list0, "ids");
        net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoader.load.1 cafeAdLoader$load$10 = new p(this, null) {
            final List $ids;
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$ids = list0;
                CafeAdLoader.this = cafeAdLoader0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoader.load.1(this.$ids, CafeAdLoader.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoader.load.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                t t1;
                CafeAdLoader cafeAdLoader1;
                NativeAdLoader nativeAdLoader1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        if(this.$ids.isEmpty()) {
                            return L.INSTANCE;
                        }
                        nativeAdLoader1 = qc.a.INSTANCE.get(CafeAdLoader.this.a, CafeAdLoader.this.b, CafeAdLoader.this.c);
                        Loading cafeAsyncState$Loading0 = new Loading(null, 1, null);
                        this.L$0 = nativeAdLoader1;
                        this.label = 1;
                        if(CafeAdLoader.this.emit(CafeAdLoader.this.getLoadState(), cafeAsyncState$Loading0, this) == object1) {
                            return object1;
                        }
                        goto label_18;
                    }
                    case 1: {
                        NativeAdLoader nativeAdLoader2 = (NativeAdLoader)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        nativeAdLoader1 = nativeAdLoader2;
                    label_18:
                        CafeAdLoader cafeAdLoader0 = CafeAdLoader.this;
                        t t0 = cafeAdLoader0.getLoadState();
                        this.L$0 = nativeAdLoader1;
                        this.L$1 = this.$ids;
                        this.L$2 = cafeAdLoader0;
                        this.L$3 = t0;
                        this.I$0 = 0;
                        this.label = 2;
                        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                        s0.initCancellability();
                        c c0 = new c(s0, this.$ids);
                        nativeAdLoader1.load(this.$ids.size(), c0);
                        Object object2 = s0.getResult();
                        if(object2 == a.getCOROUTINE_SUSPENDED()) {
                            f.probeCoroutineSuspended(this);
                        }
                        if(object2 == object1) {
                            return object1;
                        }
                        object0 = object2;
                        cafeAdLoader1 = cafeAdLoader0;
                        t1 = t0;
                        break;
                    }
                    case 2: {
                        t1 = (t)this.L$3;
                        cafeAdLoader1 = (CafeAdLoader)this.L$2;
                        List list0 = (List)this.L$1;
                        NativeAdLoader nativeAdLoader3 = (NativeAdLoader)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        NativeAdLoader nativeAdLoader0 = (NativeAdLoader)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 3;
                return cafeAdLoader1.emit(t1, object0, this) == object1 ? object1 : L.INSTANCE;
            }
        };
        return l.launch$default(this.d, j0.getIO(), null, cafeAdLoader$load$10, 2, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(r r0, Object object0) {
        return CafeFlow.super.tryEmit(r0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public boolean tryEmit(t t0, Object object0) {
        return CafeFlow.super.tryEmit(t0, object0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeFlow
    public Object update(e0 e00, p p0, d d0) {
        return CafeFlow.super.update(e00, p0, d0);
    }
}

