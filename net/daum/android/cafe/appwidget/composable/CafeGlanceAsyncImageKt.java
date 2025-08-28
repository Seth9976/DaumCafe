package net.daum.android.cafe.appwidget.composable;

import B.e;
import Fa.J;
import U7.p;
import android.content.Context;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.glance.B;
import androidx.glance.ImageKt;
import androidx.glance.layout.j;
import androidx.glance.m;
import androidx.glance.y;
import coil.RealImageLoader;
import coil.i;
import coil.request.ImageRequest.Builder;
import coil.request.l;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;

public abstract class CafeGlanceAsyncImageKt {
    public static final void CafeGlanceAsyncImage-GOa9KEI(y y0, Object object0, int v, String s, int v1, o o0, int v2, int v3) {
        int v5;
        y y1;
        int v7;
        int v6;
        y y2;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0x324535EA);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changedInstance(object0) ? 0x20 : 16);
        }
        if((v2 & 0x180) == 0) {
            v4 |= (((s)o1).changed(v) ? 0x100 : 0x80);
        }
        if((v2 & 0xC00) == 0) {
            v4 |= (((s)o1).changed(s) ? 0x800 : 0x400);
        }
        if((v2 & 0x6000) == 0) {
            v4 |= ((v3 & 16) != 0 || !((s)o1).changed(v1) ? 0x2000 : 0x4000);
        }
        if((v4 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y y3 = (v3 & 1) == 0 ? y0 : y.Companion;
                if((v3 & 16) == 0) {
                    y2 = y3;
                    v6 = v1;
                    v7 = v4;
                }
                else {
                    y2 = y3;
                    v7 = v4 & 0xFFFF1FFF;
                    v6 = j.Companion.getCrop-Ae3V0ko();
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                y2 = y0;
                v6 = v1;
                v7 = v4;
            }
            ((s)o1).endDefaults();
            Object object1 = ((s)o1).consume(m.getLocalContext());
            Object object2 = ((s)o1).rememberedValue();
            n n0 = o.Companion;
            if(object2 == n0.getEmpty()) {
                object2 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, ((s)o1)), ((s)o1));
            }
            V v8 = ((I)object2).getCoroutineScope();
            Object object3 = ((s)o1).rememberedValue();
            if(object3 == n0.getEmpty()) {
                object3 = S1.mutableStateOf$default(ImageKt.ImageProvider(v), null, 2, null);
                ((s)o1).updateRememberedValue(object3);
            }
            boolean z = ((s)o1).changedInstance(((Context)object1));
            boolean z1 = ((s)o1).changedInstance(object0);
            boolean z2 = ((s)o1).changedInstance(v8);
            Object object4 = ((s)o1).rememberedValue();
            if((z | z1 | z2) != 0 || object4 == n0.getEmpty()) {
                net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt.CafeGlanceAsyncImage.1.1 cafeGlanceAsyncImageKt$CafeGlanceAsyncImage$1$10 = new p(((Context)object1), object0, v8, ((D0)object3), null) {
                    final Context $context;
                    final Object $data;
                    final D0 $provider$delegate;
                    final V $scope;
                    int label;

                    {
                        this.$context = context0;
                        this.$data = object0;
                        this.$scope = v0;
                        this.$provider$delegate = d00;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt.CafeGlanceAsyncImage.1.1(this.$context, this.$data, this.$scope, this.$provider$delegate, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt.CafeGlanceAsyncImage.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt.CafeGlanceAsyncImage.1.1.1 cafeGlanceAsyncImageKt$CafeGlanceAsyncImage$1$1$10 = new p(new ImageRequest.Builder(this.$context).data(this.$data).target(new b(this.$provider$delegate)).build(), null) {
                            final i $imageLoader;
                            final l $request;
                            int label;

                            {
                                this.$imageLoader = i0;
                                this.$request = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt.CafeGlanceAsyncImage.1.1.1(this.$imageLoader, this.$request, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.android.cafe.appwidget.composable.CafeGlanceAsyncImageKt.CafeGlanceAsyncImage.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return ((RealImageLoader)this.$imageLoader).execute(this.$request, this) == object1 ? object1 : L.INSTANCE;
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
                        kotlinx.coroutines.l.launch$default(this.$scope, j0.getIO(), null, cafeGlanceAsyncImageKt$CafeGlanceAsyncImage$1$1$10, 2, null);
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(cafeGlanceAsyncImageKt$CafeGlanceAsyncImage$1$10);
                object4 = cafeGlanceAsyncImageKt$CafeGlanceAsyncImage$1$10;
            }
            EffectsKt.LaunchedEffect(object0, ((p)object4), ((s)o1), v7 >> 3 & 14);
            ImageKt.Image-GCr5PR4(((B)((D0)object3).getValue()), s, y2, v6, null, ((s)o1), v7 >> 6 & 0x70 | v7 << 6 & 0x380 | v7 >> 3 & 0x1C00, 16);
            y1 = y2;
            v5 = v6;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y1 = y0;
            v5 = v1;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.appwidget.composable.a(y1, object0, v, s, v5, v2, v3));
        }
    }

    public static final void a(y y0, B b0, String s, int v, o o0, int v1, int v2) {
        int v4;
        y y1;
        y y2;
        int v3;
        o o1 = ((s)o0).startRestartGroup(-690496915);
        if((v2 & 1) == 0) {
            v3 = (v1 & 6) == 0 ? (((s)o1).changed(y0) ? 4 : 2) | v1 : v1;
        }
        else {
            v3 = v1 | 6;
        }
        if((v1 & 0x30) == 0) {
            v3 |= (((s)o1).changedInstance(b0) ? 0x20 : 16);
        }
        if((v1 & 0x180) == 0) {
            v3 |= (((s)o1).changed(s) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v3 |= ((v2 & 8) != 0 || !((s)o1).changed(v) ? 0x400 : 0x800);
        }
        if((v3 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v1 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                y2 = (v2 & 1) == 0 ? y0 : y.Companion;
                if((v2 & 8) == 0) {
                    v4 = v;
                }
                else {
                    v4 = j.Companion.getCrop-Ae3V0ko();
                    v3 &= 0xFFFFE3FF;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v2 & 8) != 0) {
                    v3 &= 0xFFFFE3FF;
                }
                y2 = y0;
                v4 = v;
            }
            ((s)o1).endDefaults();
            ImageKt.Image-GCr5PR4(b0, s, y2, v4, null, ((s)o1), v3 >> 3 & 0x7E | v3 << 6 & 0x380 | v3 & 0x1C00, 16);
            y1 = y2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            y1 = y0;
            v4 = v;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new J(y1, b0, s, v4, v1, v2));
        }
    }

    public static final void access$CafeGlanceAsyncImage-Wv19zek(y y0, B b0, String s, int v, o o0, int v1, int v2) {
        CafeGlanceAsyncImageKt.a(y0, b0, s, v, o0, v1, v2);
    }

    public static final void access$CafeGlanceAsyncImage_GOa9KEI$lambda$2(D0 d00, B b0) {
        d00.setValue(b0);
    }
}

