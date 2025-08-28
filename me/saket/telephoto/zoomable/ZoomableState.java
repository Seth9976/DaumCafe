package me.saket.telephoto.zoomable;

import O.j;
import O.l;
import U7.a;
import U7.p;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.l0;
import androidx.compose.animation.k0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.U0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.J;
import g0.e;
import g0.u;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.s;
import kotlin.t;
import me.saket.telephoto.zoomable.internal.DefaultTransformableState;
import me.saket.telephoto.zoomable.internal.TransformableStateKt;
import me.saket.telephoto.zoomable.internal.c;
import me.saket.telephoto.zoomable.internal.h;
import me.saket.telephoto.zoomable.internal.q;
import me.saket.telephoto.zoomable.internal.r;

public final class ZoomableState {
    public static final int $stable;
    public static final z Companion;
    public final a2 a;
    public final D0 b;
    public final D0 c;
    public final D0 d;
    public final a2 e;
    public final D0 f;
    public final D0 g;
    public final D0 h;
    public String i;
    public final D0 j;
    public final D0 k;
    public final a2 l;
    public final a2 m;
    public final r n;
    public static final i o;

    static {
        ZoomableState.Companion = new z(null);
        ZoomableState.o = k.Saver(ZoomableState.Companion.Saver.1.INSTANCE, ZoomableState.Companion.Saver.2.INSTANCE);
    }

    public ZoomableState() {
        this(null, false, 3, null);
    }

    public ZoomableState(f f0, boolean z) {
        super();
        this.a = N1.derivedStateOf(new a() {
            {
                ZoomableState.this = zoomableState0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final o invoke() {
                U0 u00;
                f f0 = ZoomableState.this.getRawTransformation$zoomable_release();
                if(f0 == null) {
                    u00 = null;
                }
                else {
                    b b0 = f0.getZoom();
                    u00 = b0 == null ? null : U0.box-impl(b0.finalZoom-_hLwfpc());
                }
                if(u00 != null && !U0.equals-impl0(u00.unbox-impl(), c.getZero(U0.Companion))) {
                    return new o(true, f0.getContentSize-NH-jbRc(), u00.unbox-impl(), 0.0f, c.times-3MmeM6k(O.i.unaryMinus-F1C5BW0(f0.getOffset-F1C5BW0()), f0.getZoom()), 0L, O.i.box-impl(f0.getLastCentroid-F1C5BW0()), 40, null);
                }
                long v = c.getZero(U0.Companion);
                return new o(false, O.r.Companion.getUnspecified-NH-jbRc(), v, 0.0f, O.i.Companion.getZero-F1C5BW0(), 0L, null, 40, null);
            }
        });
        this.b = S1.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
        this.c = S1.mutableStateOf$default(B.Companion.getFit(), null, 2, null);
        this.d = S1.mutableStateOf$default(g.Companion.getCenter(), null, 2, null);
        this.e = N1.derivedStateOf(new a() {
            {
                ZoomableState.this = zoomableState0;
                super(0);
            }

            public final Float invoke() {
                f f0 = ZoomableState.this.getRawTransformation$zoomable_release();
                if(f0 != null) {
                    float f1 = ZoomableState.this.getZoomSpec$zoomable_release().getRange$zoomable_release().minZoom-FK8aYYs$zoomable_release(f0.getZoom().getBaseZoom-_hLwfpc());
                    float f2 = ZoomableState.this.getZoomSpec$zoomable_release().getRange$zoomable_release().maxZoom-FK8aYYs$zoomable_release(f0.getZoom().getBaseZoom-_hLwfpc());
                    float f3 = Z7.B.coerceIn(c.getMaxScale-FK8aYYs(f0.getZoom().finalZoom-_hLwfpc()), f1, f2);
                    return (float)(Float.compare(f3, f1) == 0 && f1 == f2 ? 1.0f : Z7.B.coerceIn((f3 - f1) / (f2 - f1), 0.0f, 1.0f));
                }
                return null;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.f = S1.mutableStateOf$default(f0, null, 2, null);
        this.g = S1.mutableStateOf$default(new me.saket.telephoto.zoomable.i(0.0f, false, 3, null), null, 2, null);
        this.h = S1.mutableStateOf$default(LayoutDirection.Ltr, null, 2, null);
        this.i = "uninitialized";
        this.j = S1.mutableStateOf$default(me.saket.telephoto.zoomable.k.INSTANCE, null, 2, null);
        this.k = S1.mutableStateOf$default(O.r.box-impl(O.r.Companion.getZero-NH-jbRc()), null, 2, null);
        this.l = N1.derivedStateOf(new a() {
            {
                ZoomableState.this = zoomableState0;
                super(0);
            }

            public final l invoke() {
                return ZoomableState.access$getUnscaledContentLocation(ZoomableState.this).location-TmRCtEA(ZoomableState.this.getContentLayoutSize-NH-jbRc$zoomable_release(), ZoomableState.this.getLayoutDirection$zoomable_release());
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.m = N1.derivedStateOf(new a() {
            {
                ZoomableState.this = zoomableState0;
                super(0);
            }

            public final Boolean invoke() {
                return !n.isSpecified(ZoomableState.access$getUnscaledContentLocation(ZoomableState.this)) || O.r.getMinDimension-impl(ZoomableState.this.getContentLayoutSize-NH-jbRc$zoomable_release()) == 0.0f ? false : true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.n = TransformableStateKt.TransformableState(new U7.r() {
            {
                ZoomableState.this = zoomableState0;
                super(4);
            }

            @Override  // U7.r
            public Object invoke(Object object0, Object object1, Object object2, Object object3) {
                this.invoke-0DeBYlg(((Number)object0).floatValue(), ((O.i)object1).unbox-impl(), ((Number)object2).floatValue(), ((O.i)object3).unbox-impl());
                return L.INSTANCE;
            }

            public final void invoke-0DeBYlg(float f, long v, float f1, long v1) {
                long v3;
                float f4;
                float f2 = f;
                boolean z = true;
                ZoomableState zoomableState0 = ZoomableState.this;
                if(!Float.isInfinite(f) && !Float.isNaN(f)) {
                    long v2 = zoomableState0.getContentScale().computeScaleFactor-H7hwNQA(ZoomableState.access$getUnscaledContentBounds(ZoomableState.this).getSize-NH-jbRc(), ZoomableState.this.getContentLayoutSize-NH-jbRc$zoomable_release());
                    boolean z1 = c.isPositiveAndFinite-FK8aYYs(v2);
                    ZoomableState zoomableState1 = ZoomableState.this;
                    if(!z1) {
                        throw new IllegalStateException(androidx.compose.ui.contentcapture.a.D("Base zoom is invalid/infinite. ", ZoomableState.access$collectDebugInfoForIssue41(zoomableState1, new Pair[0])).toString());
                    }
                    f f3 = ZoomableState.this.getRawTransformation$zoomable_release();
                    if(f3 == null) {
                        f4 = 1.0f;
                    }
                    else {
                        b b0 = f3.getZoom();
                        f4 = b0 == null ? 1.0f : b0.getUserZoom();
                    }
                    b b1 = new b(v2, f4, null);
                    boolean z2 = c.isPositiveAndFinite-FK8aYYs(b1.finalZoom-_hLwfpc());
                    ZoomableState zoomableState2 = ZoomableState.this;
                    if(!z2) {
                        throw new IllegalStateException(androidx.compose.ui.contentcapture.a.D("Old zoom is invalid/infinite. ", ZoomableState.access$collectDebugInfoForIssue41(zoomableState2, new Pair[0])).toString());
                    }
                    if(f2 <= 1.0f) {
                        z = false;
                    }
                    boolean z3 = b1.isAtMaxZoom(zoomableState2.getZoomSpec$zoomable_release().getRange$zoomable_release());
                    boolean z4 = b1.isAtMinZoom(ZoomableState.this.getZoomSpec$zoomable_release().getRange$zoomable_release());
                    if(ZoomableState.this.getZoomSpec$zoomable_release().getPreventOverOrUnderZoom()) {
                        if(z && z3) {
                            f2 = f2 / 250.0f + 1.0f;
                        }
                        else if(f2 < 1.0f && z4) {
                            f2 = 1.0f - f2 / 250.0f;
                        }
                    }
                    b b2 = new b(v2, b1.getUserZoom() * f2, null);
                    ZoomableState zoomableState3 = ZoomableState.this;
                    if(zoomableState3.getZoomSpec$zoomable_release().getPreventOverOrUnderZoom() && (z4 || z3)) {
                        b2 = b2.coercedIn(zoomableState3.getZoomSpec$zoomable_release().getRange$zoomable_release(), 0.1f, 0.4f);
                    }
                    boolean z5 = c.isPositiveAndFinite-FK8aYYs(b2.finalZoom-_hLwfpc());
                    ZoomableState zoomableState4 = ZoomableState.this;
                    if(!z5) {
                        throw new IllegalStateException(("New zoom is invalid/infinite = " + b2 + ". " + ZoomableState.access$collectDebugInfoForIssue41(zoomableState4, new Pair[]{t.to("zoomDelta", f2)})).toString());
                    }
                    f f5 = zoomableState4.getRawTransformation$zoomable_release();
                    ZoomableState zoomableState5 = ZoomableState.this;
                    if(f5 == null) {
                        long v4 = zoomableState5.getContentAlignment().align-KFBX0sM(c.roundToIntSize-uvyYCjk(c.times-UQTWf7w(ZoomableState.access$getUnscaledContentBounds(zoomableState5).getSize-NH-jbRc(), v2)), c.roundToIntSize-uvyYCjk(zoomableState5.getContentLayoutSize-NH-jbRc$zoomable_release()), zoomableState5.getLayoutDirection$zoomable_release());
                        v3 = O.i.plus-MK-Hz9U(ZoomableState.access$getUnscaledContentBounds(zoomableState5).getTopLeft-F1C5BW0(), c.div-3MmeM6k(O.i.unaryMinus-F1C5BW0(j.Offset(u.getX-impl(v4), u.getY-impl(v4))), b1));
                    }
                    else {
                        v3 = f5.getOffset-F1C5BW0();
                    }
                    long v5 = ZoomableState.access$retainCentroidPositionAfterZoom-4bD9QCA(ZoomableState.this, v3, v1, v, b1, b2);
                    f f6 = new f(ZoomableState.access$coerceWithinBounds-8S9VItk(ZoomableState.this, v5, b2), b2, v1, ZoomableState.access$getUnscaledContentLocation(ZoomableState.this).size-E7KxVPU(ZoomableState.this.getContentLayoutSize-NH-jbRc$zoomable_release()), null);
                    ZoomableState.this.setRawTransformation$zoomable_release(f6);
                    return;
                }
                String s = O.i.toString-impl(v);
                String s1 = O.i.toString-impl(v1);
                String s2 = ZoomableState.access$collectDebugInfoForIssue41(zoomableState0, new Pair[0]);
                StringBuilder stringBuilder0 = new StringBuilder("Can\'t transform with zoomDelta=");
                stringBuilder0.append(f2);
                stringBuilder0.append(", panDelta=");
                stringBuilder0.append(s);
                stringBuilder0.append(", centroid=");
                throw new IllegalStateException(androidx.compose.ui.contentcapture.a.s(stringBuilder0, s1, ". ", s2).toString());
            }
        });
    }

    public ZoomableState(f f0, boolean z, int v, s s0) {
        if((v & 1) != 0) {
            f0 = null;
        }
        if((v & 2) != 0) {
            z = true;
        }
        this(f0, z);
    }

    public final long a(long v, b b0) {
        long v1 = c.times-3MmeM6k(((l)this.l.getValue()).getTopLeft-F1C5BW0(), b0);
        return c.withZoomAndTranslate-aysBKyA(v, c.unaryMinus-FK8aYYs(b0.finalZoom-_hLwfpc()), v1, new ZoomableState.coerceWithinBounds.2(this, b0));
    }

    public static final long access$coerceWithinBounds-8S9VItk(ZoomableState zoomableState0, long v, b b0) {
        return zoomableState0.a(v, b0);
    }

    public static final String access$collectDebugInfoForIssue41(ZoomableState zoomableState0, Pair[] arr_pair) {
        return zoomableState0.b(arr_pair);
    }

    public static final l access$getUnscaledContentBounds(ZoomableState zoomableState0) {
        return (l)zoomableState0.l.getValue();
    }

    public static final m access$getUnscaledContentLocation(ZoomableState zoomableState0) {
        return (m)zoomableState0.j.getValue();
    }

    public static final long access$retainCentroidPositionAfterZoom-4bD9QCA(ZoomableState zoomableState0, long v, long v1, long v2, b b0, b b1) {
        return zoomableState0.c(v, v1, v2, b0, b1);
    }

    public static final Object access$smoothlyToggleZoom-d-4ec7I(ZoomableState zoomableState0, boolean z, long v, d d0) {
        return zoomableState0.d(z, v, d0);
    }

    public final String b(Pair[] arr_pair) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        for(int v = 0; v < arr_pair.length; ++v) {
            Pair pair0 = arr_pair[v];
            stringBuilder0.append(((String)pair0.component1()) + " = " + pair0.component2());
            A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
            stringBuilder0.append('\n');
            A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        }
        stringBuilder0.append("rawTransformation = " + this.getRawTransformation$zoomable_release());
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("contentTransformation = " + this.getContentTransformation());
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("contentScale = " + this.getContentScale());
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("contentAlignment = " + this.getContentAlignment());
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("isReadyToInteract = " + this.isReadyToInteract$zoomable_release());
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("unscaledContentLocation = " + ((m)this.j.getValue()));
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("unscaledContentBounds = " + ((l)this.l.getValue()));
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("contentLayoutSize = " + O.r.toString-impl(this.getContentLayoutSize-NH-jbRc$zoomable_release()));
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append("zoomSpec = " + this.getZoomSpec$zoomable_release());
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        stringBuilder0.append(this.i);
        stringBuilder0.append("Please share this error message to https://github.com/saket/telephoto/issues/41?");
        A.checkNotNullExpressionValue(stringBuilder0, "append(value)");
        stringBuilder0.append('\n');
        A.checkNotNullExpressionValue(stringBuilder0, "append(\'\\n\')");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public final long c(long v, long v1, long v2, b b0, b b1) {
        return O.i.minus-MK-Hz9U(O.i.plus-MK-Hz9U(v, c.div-3MmeM6k(v1, b0)), O.i.plus-MK-Hz9U(c.div-3MmeM6k(v1, b1), c.div-3MmeM6k(v2, b0)));
    }

    public final boolean canConsumePanChange-k-4lQ0M$zoomable_release(long v) {
        f f0 = this.getRawTransformation$zoomable_release();
        if(f0 == null) {
            return false;
        }
        long v1 = c.div-3MmeM6k(v, f0.getZoom());
        long v2 = O.i.minus-MK-Hz9U(f0.getOffset-F1C5BW0(), v1);
        long v3 = O.i.minus-MK-Hz9U(v1, O.i.minus-MK-Hz9U(this.a(v2, f0.getZoom()), v2));
        return Math.abs((Math.abs(O.i.getX-impl(v1)) > Math.abs(O.i.getY-impl(v1)) ? O.i.getX-impl(v3) : O.i.getY-impl(v3))) > 0.01f;
    }

    public final Object d(boolean z, long v, d d0) {
        f f0 = this.getRawTransformation$zoomable_release();
        if(f0 == null) {
            return L.INSTANCE;
        }
        b b0 = b.copy-oyDd2qo$default(f0.getZoom(), 0L, (z ? this.getZoomSpec$zoomable_release().getRange$zoomable_release().maxZoom-FK8aYYs$zoomable_release(f0.getZoom().getBaseZoom-_hLwfpc()) : this.getZoomSpec$zoomable_release().getRange$zoomable_release().minZoom-FK8aYYs$zoomable_release(f0.getZoom().getBaseZoom-_hLwfpc())) / c.getMaxScale-FK8aYYs(f0.getZoom().getBaseZoom-_hLwfpc()), 1, null);
        ZoomableState.smoothlyToggleZoom.2 zoomableState$smoothlyToggleZoom$20 = new ZoomableState.smoothlyToggleZoom.2(f0, b0, this.a(this.c(f0.getOffset-F1C5BW0(), v, O.i.Companion.getZero-F1C5BW0(), f0.getZoom(), b0), b0), this, v, null);
        Object object0 = ((DefaultTransformableState)this.n).transform(MutatePriority.UserInput, zoomableState$smoothlyToggleZoom$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object fling-BMRW4eQ$zoomable_release(long v, e e0, d d0) {
        float f = J.getX-impl(v);
        if(!Float.isInfinite(f) && !Float.isNaN(f)) {
            float f1 = J.getY-impl(v);
            if(!Float.isInfinite(f1) && !Float.isNaN(f1)) {
                f f2 = this.getRawTransformation$zoomable_release();
                A.checkNotNull(f2);
                me.saket.telephoto.zoomable.ZoomableState.fling.3 zoomableState$fling$30 = new p(v, e0, this, null) {
                    final e $density;
                    final f $start;
                    final long $velocity;
                    private Object L$0;
                    int label;

                    {
                        this.$start = f0;
                        this.$velocity = v;
                        this.$density = e0;
                        ZoomableState.this = zoomableState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new me.saket.telephoto.zoomable.ZoomableState.fling.3(this.$start, this.$velocity, this.$density, ZoomableState.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((q)object0), ((d)object1));
                    }

                    public final Object invoke(q q0, d d0) {
                        return ((me.saket.telephoto.zoomable.ZoomableState.fling.3)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                q q0 = (q)this.L$0;
                                Ref.LongRef ref$LongRef0 = new Ref.LongRef();
                                ref$LongRef0.element = this.$start.getOffset-F1C5BW0();
                                O.i i0 = O.i.box-impl(ref$LongRef0.element);
                                androidx.compose.animation.core.j j0 = androidx.compose.animation.core.n.AnimationVector(J.getX-impl(this.$velocity), J.getY-impl(this.$velocity));
                                androidx.compose.animation.core.g g0 = new androidx.compose.animation.core.g(H0.getVectorConverter(O.i.Companion), i0, j0, 0L, 0L, false, 56, null);
                                androidx.compose.animation.core.z z0 = k0.splineBasedDecay(this.$density);
                                me.saket.telephoto.zoomable.ZoomableState.fling.3.1 zoomableState$fling$3$10 = new U7.l(ref$LongRef0, q0, ZoomableState.this, this.$velocity) {
                                    final q $$this$transform;
                                    final Ref.LongRef $previous;
                                    final f $start;
                                    final long $velocity;

                                    {
                                        this.$start = f0;
                                        this.$previous = ref$LongRef0;
                                        this.$$this$transform = q0;
                                        ZoomableState.this = zoomableState0;
                                        this.$velocity = v;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((androidx.compose.animation.core.d)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.animation.core.d d0) {
                                        A.checkNotNullParameter(d0, "$this$animateDecay");
                                        long v = O.i.minus-MK-Hz9U(((O.i)d0.getValue()).unbox-impl(), this.$previous.element);
                                        q.transformBy-0DeBYlg$default(this.$$this$transform, 0.0f, v, 0.0f, this.$start.getLastCentroid-F1C5BW0(), 5, null);
                                        this.$previous.element = ((O.i)d0.getValue()).unbox-impl();
                                    }
                                };
                                this.label = 1;
                                return SuspendAnimationKt.animateDecay$default(g0, z0, false, zoomableState$fling$3$10, this, 2, null) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                };
                Object object0 = ((DefaultTransformableState)this.n).transform(h.INSTANCE.getFlingAnimation(), zoomableState$fling$30, d0);
                return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
            }
        }
        throw new IllegalStateException(("Invalid velocity = " + J.toString-impl(v)).toString());
    }

    public final boolean getAutoApplyTransformations() {
        return ((Boolean)this.b.getValue()).booleanValue();
    }

    public final g getContentAlignment() {
        return (g)this.d.getValue();
    }

    public final long getContentLayoutSize-NH-jbRc$zoomable_release() {
        return ((O.r)this.k.getValue()).unbox-impl();
    }

    public final B getContentScale() {
        return (B)this.c.getValue();
    }

    public final o getContentTransformation() {
        return (o)this.a.getValue();
    }

    public final String getDeviceInfo$zoomable_release() {
        return this.i;
    }

    public final LayoutDirection getLayoutDirection$zoomable_release() {
        return (LayoutDirection)this.h.getValue();
    }

    public final f getRawTransformation$zoomable_release() {
        return (f)this.f.getValue();
    }

    public final r getTransformableState$zoomable_release() {
        return this.n;
    }

    public static void getTransformableState$zoomable_release$annotations() {
    }

    public final Float getZoomFraction() {
        return (Float)this.e.getValue();
    }

    public final me.saket.telephoto.zoomable.i getZoomSpec$zoomable_release() {
        return (me.saket.telephoto.zoomable.i)this.g.getValue();
    }

    public final Object handleDoubleTapZoomTo-3MmeM6k$zoomable_release(long v, d d0) {
        f f0 = this.getRawTransformation$zoomable_release();
        if(f0 == null) {
            return L.INSTANCE;
        }
        Object object0 = this.d(!f0.getZoom().isAtMaxZoom(this.getZoomSpec$zoomable_release().getRange$zoomable_release()), v, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final boolean isReadyToInteract$zoomable_release() {
        return ((Boolean)this.m.getValue()).booleanValue();
    }

    public final boolean isZoomOutsideRange$zoomable_release() {
        f f0 = this.getRawTransformation$zoomable_release();
        A.checkNotNull(f0);
        b b0 = f0.getZoom();
        return Math.abs(b0.getUserZoom() - b.coercedIn$default(b0, this.getZoomSpec$zoomable_release().getRange$zoomable_release(), 0.0f, 0.0f, 6, null).getUserZoom()) > 0.01f;
    }

    public final Object refreshContentTransformation$zoomable_release(d d0) {
        if(this.isReadyToInteract$zoomable_release()) {
            me.saket.telephoto.zoomable.ZoomableState.refreshContentTransformation.2 zoomableState$refreshContentTransformation$20 = new p() {
                private Object L$0;
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new me.saket.telephoto.zoomable.ZoomableState.refreshContentTransformation.2(d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((q)object0), ((d)object1));
                }

                public final Object invoke(q q0, d d0) {
                    return ((me.saket.telephoto.zoomable.ZoomableState.refreshContentTransformation.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    q.transformBy-0DeBYlg$default(((q)this.L$0), 0.0f, 0L, 0.0f, 0L, 15, null);
                    return L.INSTANCE;
                }
            };
            Object object0 = ((DefaultTransformableState)this.n).transform(MutatePriority.PreventUserInput, zoomableState$refreshContentTransformation$20, d0);
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public final Object resetZoom(boolean z, d d0) {
        if(z) {
            Object object0 = this.d(false, O.i.Companion.getZero-F1C5BW0(), d0);
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        me.saket.telephoto.zoomable.ZoomableState.resetZoom.2 zoomableState$resetZoom$20 = new p(null) {
            int label;

            {
                ZoomableState.this = zoomableState0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new me.saket.telephoto.zoomable.ZoomableState.resetZoom.2(ZoomableState.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((q)object0), ((d)object1));
            }

            public final Object invoke(q q0, d d0) {
                return ((me.saket.telephoto.zoomable.ZoomableState.resetZoom.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                ZoomableState.this.setRawTransformation$zoomable_release(null);
                return L.INSTANCE;
            }
        };
        Object object1 = ((DefaultTransformableState)this.n).transform(MutatePriority.PreventUserInput, zoomableState$resetZoom$20, d0);
        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static Object resetZoom$default(ZoomableState zoomableState0, boolean z, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        return zoomableState0.resetZoom(z, d0);
    }

    public final void setAutoApplyTransformations(boolean z) {
        this.b.setValue(Boolean.valueOf(z));
    }

    public final void setContentAlignment(g g0) {
        A.checkNotNullParameter(g0, "<set-?>");
        this.d.setValue(g0);
    }

    public final void setContentLayoutSize-uvyYCjk$zoomable_release(long v) {
        O.r r0 = O.r.box-impl(v);
        this.k.setValue(r0);
    }

    public final Object setContentLocation(m m0, d d0) {
        D0 d00 = this.j;
        if(!A.areEqual(((m)d00.getValue()), m0)) {
            d00.setValue(m0);
            Object object0 = this.refreshContentTransformation$zoomable_release(d0);
            return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public final void setContentScale(B b0) {
        A.checkNotNullParameter(b0, "<set-?>");
        this.c.setValue(b0);
    }

    public final void setDeviceInfo$zoomable_release(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.i = s;
    }

    public final void setLayoutDirection$zoomable_release(LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(layoutDirection0, "<set-?>");
        this.h.setValue(layoutDirection0);
    }

    public final void setRawTransformation$zoomable_release(f f0) {
        this.f.setValue(f0);
    }

    public final void setZoomSpec$zoomable_release(me.saket.telephoto.zoomable.i i0) {
        A.checkNotNullParameter(i0, "<set-?>");
        this.g.setValue(i0);
    }

    public final Object smoothlySettleZoomOnGestureEnd$zoomable_release(d d0) {
        f f0 = this.getRawTransformation$zoomable_release();
        A.checkNotNull(f0);
        me.saket.telephoto.zoomable.ZoomableState.smoothlySettleZoomOnGestureEnd.2 zoomableState$smoothlySettleZoomOnGestureEnd$20 = new p(b.coercedIn$default(f0.getZoom(), this.getZoomSpec$zoomable_release().getRange$zoomable_release(), 0.0f, 0.0f, 6, null).getUserZoom(), null) {
            final f $start;
            final float $userZoomWithinBounds;
            private Object L$0;
            int label;

            {
                this.$start = f0;
                this.$userZoomWithinBounds = f1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new me.saket.telephoto.zoomable.ZoomableState.smoothlySettleZoomOnGestureEnd.2(this.$start, this.$userZoomWithinBounds, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((q)object0), ((d)object1));
            }

            public final Object invoke(q q0, d d0) {
                return ((me.saket.telephoto.zoomable.ZoomableState.smoothlySettleZoomOnGestureEnd.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        q q0 = (q)this.L$0;
                        Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                        float f = this.$start.getZoom().getUserZoom();
                        ref$FloatRef0.element = f;
                        androidx.compose.animation.core.g g0 = androidx.compose.animation.core.h.AnimationState$default(f, 0.0f, 0L, 0L, false, 30, null);
                        l0 l00 = androidx.compose.animation.core.f.spring$default(0.0f, 0.0f, null, 7, null);
                        me.saket.telephoto.zoomable.ZoomableState.smoothlySettleZoomOnGestureEnd.2.1 zoomableState$smoothlySettleZoomOnGestureEnd$2$10 = new U7.l(ref$FloatRef0, q0) {
                            final q $$this$transform;
                            final Ref.FloatRef $previous;
                            final f $start;

                            {
                                this.$start = f0;
                                this.$previous = ref$FloatRef0;
                                this.$$this$transform = q0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((androidx.compose.animation.core.d)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.core.d d0) {
                                A.checkNotNullParameter(d0, "$this$animateTo");
                                float f = this.$previous.element == 0.0f ? 1.0f : ((Number)d0.getValue()).floatValue() / this.$previous.element;
                                q.transformBy-0DeBYlg$default(this.$$this$transform, f, 0L, 0.0f, this.$start.getLastCentroid-F1C5BW0(), 6, null);
                                this.$previous.element = ((Number)d0.getValue()).floatValue();
                            }
                        };
                        this.label = 1;
                        return SuspendAnimationKt.animateTo$default(g0, O7.a.boxFloat(this.$userZoomWithinBounds), l00, false, zoomableState$smoothlySettleZoomOnGestureEnd$2$10, this, 4, null) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        Object object0 = ((DefaultTransformableState)this.n).transform(MutatePriority.Default, zoomableState$smoothlySettleZoomOnGestureEnd$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

