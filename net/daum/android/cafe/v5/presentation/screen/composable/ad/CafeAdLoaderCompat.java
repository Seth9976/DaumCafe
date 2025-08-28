package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import U7.p;
import com.kakao.adfit.ads.media.NativeAdLoader;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;

public final class CafeAdLoaderCompat {
    public static final int $stable;

    public CafeAdLoaderCompat() {
        super();
    }

    public final h invoke(NativeAdLoader nativeAdLoader0, Integer integer0) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        return j.callbackFlow(new p(integer0, null) {
            final Integer $count;
            final NativeAdLoader $nativeAdLoader;
            private Object L$0;
            int label;

            {
                this.$nativeAdLoader = nativeAdLoader0;
                this.$count = integer0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderCompat.invoke.1(this.$nativeAdLoader, this.$count, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderCompat.invoke.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0 = (y)this.L$0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.$nativeAdLoader.load((this.$count == null ? 10 : ((int)this.$count)), new net.daum.android.cafe.v5.presentation.screen.composable.ad.d(y0));
                        this.L$0 = null;
                        this.label = 1;
                        return ProduceKt.awaitClose$default(y0, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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
        });
    }

    public static h invoke$default(CafeAdLoaderCompat cafeAdLoaderCompat0, NativeAdLoader nativeAdLoader0, Integer integer0, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        return cafeAdLoaderCompat0.invoke(nativeAdLoader0, integer0);
    }
}

