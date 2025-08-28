package me.saket.telephoto.subsamplingimage;

import U7.l;
import android.content.Context;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.ui.graphics.A0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.M0;
import g0.B;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import me.saket.telephoto.subsamplingimage.internal.ExifMetadata.ImageOrientation;
import me.saket.telephoto.subsamplingimage.internal.PooledImageRegionDecoder;
import me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt;
import me.saket.telephoto.subsamplingimage.internal.g;
import me.saket.telephoto.subsamplingimage.internal.q;
import me.saket.telephoto.subsamplingimage.internal.s;
import me.saket.telephoto.subsamplingimage.internal.t;
import me.saket.telephoto.zoomable.ZoomableState;
import me.saket.telephoto.zoomable.o;

public abstract class SubSamplingImageStateKt {
    public static final k access$createRegionDecoder$lambda$9(a2 a20) {
        return (k)a20.getValue();
    }

    public static final o access$rememberSubSamplingImageState$lambda$3(a2 a20) {
        return (o)a20.getValue();
    }

    public static final s access$rememberSubSamplingImageState$lambda$4(a2 a20) {
        return (s)a20.getValue();
    }

    public static final SubSamplingImageState rememberSubSamplingImageState(m m0, ZoomableState zoomableState0, e e0, k k0, androidx.compose.runtime.o o0, int v, int v1) {
        A.checkNotNullParameter(m0, "imageSource");
        A.checkNotNullParameter(zoomableState0, "zoomableState");
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(-1739799410);
        if((v1 & 4) != 0) {
            e0 = e.Companion.getDefault();
        }
        if((v1 & 8) != 0) {
            k0 = k.Companion.getNoOpInRelease();
        }
        SubSamplingImageState subSamplingImageState0 = SubSamplingImageStateKt.rememberSubSamplingImageState(m0, zoomableState0.getContentTransformation(), e0, k0, ((androidx.compose.runtime.s)o0), v & 8078, 0);
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x44FAF204);
        boolean z = ((androidx.compose.runtime.s)o0).changed(zoomableState0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = new l(zoomableState0) {
                final ZoomableState $zoomableState;

                {
                    this.$zoomableState = zoomableState0;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    A.checkNotNullParameter(a00, "$this$DisposableEffect");
                    this.$zoomableState.setAutoApplyTransformations(false);
                    return new p(this.$zoomableState);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        EffectsKt.DisposableEffect(subSamplingImageState0, ((l)object0), ((androidx.compose.runtime.s)o0), 0);
        g0.A a0 = subSamplingImageState0.getImageSize-bOM6tXw();
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x1E7B2B64);
        boolean z1 = ((androidx.compose.runtime.s)o0).changed(zoomableState0);
        boolean z2 = ((androidx.compose.runtime.s)o0).changed(subSamplingImageState0);
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((z1 | z2) != 0 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object1 = new U7.p(zoomableState0, subSamplingImageState0, null) {
                final SubSamplingImageState $state;
                final ZoomableState $zoomableState;
                int label;

                {
                    this.$zoomableState = zoomableState0;
                    this.$state = subSamplingImageState0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.2.1(this.$zoomableState, this.$state, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            g0.A a0 = this.$state.getImageSize-bOM6tXw();
                            O.r r0 = a0 == null ? null : O.r.box-impl(B.toSize-ozmzZPI(a0.unbox-impl()));
                            me.saket.telephoto.zoomable.m m0 = me.saket.telephoto.zoomable.m.Companion.unscaledAndTopLeftAligned-iaC8Vc4(r0);
                            this.label = 1;
                            return this.$zoomableState.setContentLocation(m0, this) == object1 ? object1 : L.INSTANCE;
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
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        EffectsKt.LaunchedEffect(a0, ((U7.p)object1), ((androidx.compose.runtime.s)o0), 0x40);
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return subSamplingImageState0;
    }

    public static final SubSamplingImageState rememberSubSamplingImageState(m m0, o o0, e e0, k k0, androidx.compose.runtime.o o1, int v, int v1) {
        A.checkNotNullParameter(m0, "imageSource");
        A.checkNotNullParameter(o0, "transformation");
        androidx.compose.runtime.s s0 = (androidx.compose.runtime.s)o1;
        s0.startReplaceableGroup(0xA37330DD);
        e e1 = (v1 & 4) == 0 ? e0 : e.Companion.getDefault();
        a2 a20 = N1.rememberUpdatedState(((v1 & 8) == 0 ? k0 : k.Companion.getNoOpInRelease()), s0, v >> 9 & 14);
        a2 a21 = N1.rememberUpdatedState(o0, s0, v >> 3 & 14);
        k k1 = (k)a20.getValue();
        s0.startReplaceableGroup(-1272024738);
        Context context0 = (Context)s0.consume(AndroidCompositionLocals_androidKt.getLocalContext());
        a2 a22 = N1.rememberUpdatedState(k1, s0, 0);
        int v2 = (v >> 3 & 0x70 | v & 14) & 14;
        s0.startReplaceableGroup(0x44FAF204);
        boolean z = s0.changed(m0);
        Object object0 = s0.rememberedValue();
        if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = S1.mutableStateOf$default(null, null, 2, null);
            s0.updateRememberedValue(object0);
        }
        s0.endReplaceableGroup();
        if(!((Boolean)s0.consume(M0.getLocalInspectionMode())).booleanValue()) {
            q q0 = (q)s0.consume(t.getLocalImageRegionDecoderFactory());
            EffectsKt.LaunchedEffect(m0, new SubSamplingImageStateKt.createRegionDecoder.1(context0, m0, ((D0)object0), PooledImageRegionDecoder.Companion.Factory(q0), e1, a22, null), s0, v2 | 0x40);
            s0.startReplaceableGroup(0x44FAF204);
            boolean z1 = s0.changed(((D0)object0));
            Object object1 = s0.rememberedValue();
            if(z1 || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object1 = new SubSamplingImageStateKt.createRegionDecoder.2.1(((D0)object0));
                s0.updateRememberedValue(object1);
            }
            s0.endReplaceableGroup();
            EffectsKt.DisposableEffect(m0, ((l)object1), s0, v2);
        }
        s0.endReplaceableGroup();
        s0.startReplaceableGroup(0x44FAF204);
        boolean z2 = s0.changed(m0);
        Object object2 = s0.rememberedValue();
        if(z2 || object2 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object2 = new SubSamplingImageState(m0);
            s0.updateRememberedValue(object2);
        }
        s0.endReplaceableGroup();
        s s1 = (s)((D0)object0).getValue();
        s0.startReplaceableGroup(0x1E7B2B64);
        boolean z3 = s0.changed(((SubSamplingImageState)object2));
        boolean z4 = s0.changed(((D0)object0));
        Object object3 = s0.rememberedValue();
        if((z3 | z4) != 0 || object3 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object3 = new l(((SubSamplingImageState)object2), ((D0)object0)) {
                final a2 $decoder$delegate;
                final SubSamplingImageState $state;

                {
                    this.$state = subSamplingImageState0;
                    this.$decoder$delegate = a20;
                    super(1);
                }

                public final Y invoke(a0 a00) {
                    A.checkNotNullParameter(a00, "$this$DisposableEffect");
                    s s0 = SubSamplingImageStateKt.access$rememberSubSamplingImageState$lambda$4(this.$decoder$delegate);
                    g0.A a0 = s0 == null ? null : g0.A.box-impl(s0.getImageSize-YbymL2g());
                    this.$state.setImageSize-fhxjrPA$sub_sampling_image_release(a0);
                    return new me.saket.telephoto.subsamplingimage.q(this.$state);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((a0)object0));
                }
            };
            s0.updateRememberedValue(object3);
        }
        s0.endReplaceableGroup();
        EffectsKt.DisposableEffect(((SubSamplingImageState)object2), s1, ((l)object3), s0, 0);
        EffectsKt.DisposableEffect(m0, new l(m0) {
            final m $imageSource;

            {
                this.$imageSource = m0;
                super(1);
            }

            public final Y invoke(a0 a00) {
                A.checkNotNullParameter(a00, "$this$DisposableEffect");
                return new me.saket.telephoto.subsamplingimage.r(this.$imageSource);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((a0)object0));
            }
        }, s0, v & 14);
        Object object4 = ((D0)object0).getValue();
        if(((s)object4) != null) {
            s0.startReplaceableGroup(0xE2A708A4);
            Object object5 = s0.rememberedValue();
            n n0 = androidx.compose.runtime.o.Companion;
            if(object5 == n0.getEmpty()) {
                object5 = N1.snapshotFlow(new U7.a(a21) {
                    final a2 $transformation$delegate;

                    {
                        this.$transformation$delegate = a20;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }

                    public final o invoke() {
                        return SubSamplingImageStateKt.access$rememberSubSamplingImageState$lambda$3(this.$transformation$delegate);
                    }
                });
                s0.updateRememberedValue(object5);
            }
            s0.endReplaceableGroup();
            s0.startReplaceableGroup(0x2E20B340);
            s0.startReplaceableGroup(0xE2A708A4);
            Object object6 = s0.rememberedValue();
            if(object6 == n0.getEmpty()) {
                object6 = B.e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            s0.endReplaceableGroup();
            V v3 = ((I)object6).getCoroutineScope();
            s0.endReplaceableGroup();
            EffectsKt.LaunchedEffect(((SubSamplingImageState)object2), ((h)object5), ((s)object4), new U7.p(v3, ((s)object4), ((SubSamplingImageState)object2), ((h)object5), m0, null) {
                final s $decoder;
                final m $imageSource;
                final V $scope;
                final SubSamplingImageState $state;
                final h $transformations;
                int label;

                {
                    this.$scope = v0;
                    this.$decoder = s0;
                    this.$state = subSamplingImageState0;
                    this.$transformations = h0;
                    this.$imageSource = m0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1(this.$scope, this.$decoder, this.$state, this.$transformations, this.$imageSource, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            g g0 = new g(W.plus(this.$scope, j0.getIO()), this.$decoder, 0L, 4, null);
                            h h0 = j.flowOn(j.distinctUntilChanged(j.transformLatest(new u(j.filterNotNull(N1.snapshotFlow(new U7.a() {
                                final SubSamplingImageState $state;

                                {
                                    this.$state = subSamplingImageState0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public Object invoke() {
                                    return this.invoke-bOM6tXw();
                                }

                                public final g0.A invoke-bOM6tXw() {
                                    return this.$state.getCanvasSize-bOM6tXw$sub_sampling_image_release();
                                }
                            }))), new U7.q(this.$decoder, this.$transformations, g0, this.$imageSource) {
                                final g $bitmapCache$inlined;
                                final s $decoder$inlined;
                                final m $imageSource$inlined;
                                final h $transformations$inlined;
                                private Object L$0;
                                Object L$1;
                                int label;

                                {
                                    this.$decoder$inlined = s0;
                                    this.$transformations$inlined = h0;
                                    this.$bitmapCache$inlined = g0;
                                    this.$imageSource$inlined = m0;
                                    super(3, d0);
                                }

                                @Override  // U7.q
                                public Object invoke(Object object0, Object object1, Object object2) {
                                    return this.invoke(((i)object0), object1, ((d)object2));
                                }

                                public final Object invoke(i i0, Object object0, d d0) {
                                    me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.flatMapLatest.1 subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$flatMapLatest$10 = new me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.flatMapLatest.1(d0, this.$decoder$inlined, this.$transformations$inlined, this.$bitmapCache$inlined, this.$imageSource$inlined);
                                    subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$flatMapLatest$10.L$0 = i0;
                                    subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$flatMapLatest$10.L$1 = object0;
                                    return subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$flatMapLatest$10.invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            i i0 = (i)this.L$0;
                                            long v = ((g0.A)this.L$1).unbox-impl();
                                            long v1 = this.$decoder$inlined.getImageSize-YbymL2g();
                                            long v2 = g0.A.div-YEO4UFw(v, 2);
                                            me.saket.telephoto.subsamplingimage.internal.j j0 = TileGridGeneratorKt.generate-JPKKBEo(me.saket.telephoto.subsamplingimage.internal.j.Companion, v, v1, v2);
                                            h h0 = this.$bitmapCache$inlined.cachedBitmaps();
                                            me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.1.1 subSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$10 = new me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.1.1(j0, this.$bitmapCache$inlined, v, this.$decoder$inlined, this.$imageSource$inlined, null);
                                            h h1 = j.combine(this.$transformations$inlined, h0, subSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$10);
                                            this.label = 1;
                                            return j.emitAll(i0, h1, this) == object1 ? object1 : L.INSTANCE;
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
                            })), j0.getIO());
                            me.saket.telephoto.subsamplingimage.t t0 = new me.saket.telephoto.subsamplingimage.t(this.$state);
                            this.label = 1;
                            return h0.collect(t0, this) == object1 ? object1 : L.INSTANCE;
                        }
                        case 1: {
                            r.throwOnFailure(object0);
                            return L.INSTANCE;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }

                    @O7.d(c = "me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$1", f = "SubSamplingImageState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001A\u00020\u00002\u0012\u0010\u0005\u001A\u000E\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u008A@¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lme/saket/telephoto/zoomable/o;", "transformation", "", "Lme/saket/telephoto/subsamplingimage/internal/h;", "Landroidx/compose/ui/graphics/A0;", "bitmaps", "", "Lme/saket/telephoto/subsamplingimage/internal/m;", "<anonymous>", "(Lme/saket/telephoto/zoomable/o;Ljava/util/Map;)Ljava/util/List;"}, k = 3, mv = {1, 9, 0})
                    final class me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.1.1 extends SuspendLambda implements U7.q {
                        final g $bitmapCache;
                        final long $canvasSize;
                        final s $decoder;
                        final m $imageSource;
                        final me.saket.telephoto.subsamplingimage.internal.j $tileGrid;
                        Object L$0;
                        Object L$1;
                        int label;

                        public me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.1.1(me.saket.telephoto.subsamplingimage.internal.j j0, g g0, long v, s s0, m m0, d d0) {
                            this.$tileGrid = j0;
                            this.$bitmapCache = g0;
                            this.$canvasSize = v;
                            this.$decoder = s0;
                            this.$imageSource = m0;
                            super(3, d0);
                        }

                        @Override  // U7.q
                        public Object invoke(Object object0, Object object1, Object object2) {
                            return this.invoke(((o)object0), ((Map)object1), ((d)object2));
                        }

                        public final Object invoke(o o0, Map map0, d d0) {
                            me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.1.1 subSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$10 = new me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.1.1(this.$tileGrid, this.$bitmapCache, this.$canvasSize, this.$decoder, this.$imageSource, d0);
                            subSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$10.L$0 = o0;
                            subSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$10.L$1 = map0;
                            return subSamplingImageStateKt$rememberSubSamplingImageState$5$1$1$10.invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            me.saket.telephoto.subsamplingimage.internal.m m0;
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            o o0 = (o)this.L$0;
                            Map map0 = (Map)this.L$1;
                            float f = me.saket.telephoto.subsamplingimage.internal.n.getMaxScale-FK8aYYs(o0.getScale-_hLwfpc());
                            int v = TileGridGeneratorKt.calculateFor(me.saket.telephoto.subsamplingimage.internal.l.Companion, f);
                            List list0 = (List)this.$tileGrid.getForeground().get(me.saket.telephoto.subsamplingimage.internal.l.box-impl(v));
                            if(list0 == null) {
                                list0 = h0.emptyList();
                            }
                            long v1 = this.$canvasSize;
                            s s0 = this.$decoder;
                            ArrayList arrayList0 = new ArrayList(list0.size());
                            int v2 = list0.size();
                            for(int v3 = 0; true; ++v3) {
                                m0 = null;
                                if(v3 >= v2) {
                                    break;
                                }
                                me.saket.telephoto.subsamplingimage.internal.h h0 = (me.saket.telephoto.subsamplingimage.internal.h)list0.get(v3);
                                O.l l0 = me.saket.telephoto.subsamplingimage.internal.n.scaledAndOffsetBy-8XQqqMA(h0.getBounds(), o0.getScale-_hLwfpc(), o0.getOffset-F1C5BW0());
                                if(me.saket.telephoto.subsamplingimage.internal.n.overlaps-O0kMr_c(l0, v1)) {
                                    m0 = new me.saket.telephoto.subsamplingimage.internal.m(((A0)map0.get(h0)), h0, l0, false, s0.getImageOrientation());
                                }
                                if(m0 != null) {
                                    arrayList0.add(m0);
                                }
                            }
                            if(arrayList0.isEmpty()) {
                            label_32:
                                me.saket.telephoto.subsamplingimage.internal.h h1 = this.$tileGrid.getBase();
                                A0 a00 = (A0)map0.get(h1);
                                O.l l1 = me.saket.telephoto.subsamplingimage.internal.n.scaledAndOffsetBy-8XQqqMA(h1.getBounds(), o0.getScale-_hLwfpc(), o0.getOffset-F1C5BW0());
                                m0 = new me.saket.telephoto.subsamplingimage.internal.m((a00 == null ? this.$imageSource.getPreview() : a00), h1, l1, true, (a00 == null ? ExifMetadata.ImageOrientation.None : this.$decoder.getImageOrientation()));
                            }
                            else {
                                int v4 = arrayList0.size();
                                int v5 = 0;
                                while(v5 < v4) {
                                    if(((me.saket.telephoto.subsamplingimage.internal.m)arrayList0.get(v5)).getBitmap() == null) {
                                        goto label_32;
                                    }
                                    ++v5;
                                }
                            }
                            g g0 = this.$bitmapCache;
                            Collection collection0 = f0.listOf(this.$tileGrid.getBase());
                            Iterable iterable0 = s0.sortedWith(arrayList0, new me.saket.telephoto.subsamplingimage.s(o0));
                            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                            for(Object object1: iterable0) {
                                arrayList1.add(((me.saket.telephoto.subsamplingimage.internal.m)object1).getBitmapRegion());
                            }
                            g0.loadOrUnloadForTiles(s0.plus(collection0, arrayList1));
                            return s0.plus(h0.listOfNotNull(m0), arrayList0);
                        }
                    }

                }
            }, s0, 0x1040);
        }
        s0.endReplaceableGroup();
        return (SubSamplingImageState)object2;
    }
}

