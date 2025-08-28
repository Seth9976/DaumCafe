package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import U7.l;
import android.content.Context;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.Z0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.compose.p;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;

public abstract class CafeAdLoaderKt {
    public static final Z0 a;

    static {
        CafeAdLoaderKt.a = CompositionLocalKt.staticCompositionLocalOf(new e(0));
    }

    public static final Z0 getLocalAdLoader() {
        return CafeAdLoaderKt.a;
    }

    public static final CafeAdLoader rememberCafeAdLoader(Context context0, F f0, V v0, CafeAdManager.Type cafeAdManager$Type0, List list0, o o0, int v1, int v2) {
        A.checkNotNullParameter(cafeAdManager$Type0, "type");
        A.checkNotNullParameter(list0, "ids");
        if((v2 & 1) != 0) {
            context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        }
        if((v2 & 2) != 0) {
            f0 = (F)((s)o0).consume(p.getLocalLifecycleOwner());
        }
        if((v2 & 4) != 0) {
            Object object0 = ((s)o0).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o0)), ((s)o0));
            }
            v0 = ((I)object0).getCoroutineScope();
        }
        boolean z = ((s)o0).changed(f0);
        boolean z1 = (v1 & 0x1C00 ^ 0xC00) > 0x800 && ((s)o0).changed(cafeAdManager$Type0.ordinal()) || (v1 & 0xC00) == 0x800;
        Object object1 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new CafeAdLoader(context0, f0, v0, cafeAdManager$Type0);
            ((s)o0).updateRememberedValue(object1);
        }
        boolean z2 = ((s)o0).changedInstance(f0);
        boolean z3 = ((s)o0).changed(((CafeAdLoader)object1));
        boolean z4 = ((s)o0).changedInstance(list0);
        Object object2 = ((s)o0).rememberedValue();
        if((z2 | z3 | z4) != 0 || object2 == o.Companion.getEmpty()) {
            object2 = new U7.p(f0, ((CafeAdLoader)object1), list0, null) {
                final List $ids;
                final F $lifecycleOwner;
                final CafeAdLoader $loader;
                int label;

                {
                    this.$lifecycleOwner = f0;
                    this.$loader = cafeAdLoader0;
                    this.$ids = list0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderKt.rememberCafeAdLoader.1.1(this.$lifecycleOwner, this.$loader, this.$ids, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderKt.rememberCafeAdLoader.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderKt.rememberCafeAdLoader.1.1.1 cafeAdLoaderKt$rememberCafeAdLoader$1$1$10 = new U7.p(this.$ids, null) {
                                final List $ids;
                                final CafeAdLoader $loader;
                                int label;

                                {
                                    this.$loader = cafeAdLoader0;
                                    this.$ids = list0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderKt.rememberCafeAdLoader.1.1.1(this.$loader, this.$ids, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderKt.rememberCafeAdLoader.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    this.$loader.load(this.$ids);
                                    return L.INSTANCE;
                                }
                            };
                            this.label = 1;
                            return RepeatOnLifecycleKt.repeatOnLifecycle(this.$lifecycleOwner, Lifecycle.State.RESUMED, cafeAdLoaderKt$rememberCafeAdLoader$1$1$10, this) == object1 ? object1 : L.INSTANCE;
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
            ((s)o0).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(f0, list0, ((U7.p)object2), ((s)o0), v1 >> 3 & 14 | v1 >> 9 & 0x70);
        boolean z5 = ((s)o0).changed(((CafeAdLoader)object1));
        Object object3 = ((s)o0).rememberedValue();
        if(z5 || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.activity.cafe.home.tabs.recent.o(((CafeAdLoader)object1), 29);
            ((s)o0).updateRememberedValue(object3);
        }
        EffectsKt.DisposableEffect(((CafeAdLoader)object1), ((l)object3), ((s)o0), 0);
        return (CafeAdLoader)object1;
    }
}

