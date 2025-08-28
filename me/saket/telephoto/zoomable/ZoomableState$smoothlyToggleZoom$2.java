package me.saket.telephoto.zoomable;

import O.i;
import O.j;
import O7.d;
import U7.l;
import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.animation.core.l0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import me.saket.telephoto.zoomable.internal.c;
import me.saket.telephoto.zoomable.internal.q;

@d(c = "me.saket.telephoto.zoomable.ZoomableState$smoothlyToggleZoom$2", f = "ZoomableState.kt", i = {}, l = {441}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lme/saket/telephoto/zoomable/internal/q;", "Lkotlin/L;", "<anonymous>", "(Lme/saket/telephoto/zoomable/internal/q;)V"}, k = 3, mv = {1, 9, 0})
final class ZoomableState.smoothlyToggleZoom.2 extends SuspendLambda implements p {
    final long $centroid;
    final f $start;
    final long $targetOffset;
    final b $targetZoom;
    int label;

    public ZoomableState.smoothlyToggleZoom.2(f f0, b b0, long v, ZoomableState zoomableState0, long v1, kotlin.coroutines.d d0) {
        this.$start = f0;
        this.$targetZoom = b0;
        this.$targetOffset = v;
        ZoomableState.this = zoomableState0;
        this.$centroid = v1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ZoomableState.smoothlyToggleZoom.2(this.$start, this.$targetZoom, this.$targetOffset, ZoomableState.this, this.$centroid, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((q)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(q q0, kotlin.coroutines.d d0) {
        return ((ZoomableState.smoothlyToggleZoom.2)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                g g0 = h.AnimationState$default(0.0f, 0.0f, 0L, 0L, false, 30, null);
                l0 l00 = androidx.compose.animation.core.f.spring$default(0.0f, 400.0f, O7.a.boxFloat(0.0001f), 1, null);
                me.saket.telephoto.zoomable.ZoomableState.smoothlyToggleZoom.2.1 zoomableState$smoothlyToggleZoom$2$10 = new l(this.$targetZoom, this.$targetOffset, ZoomableState.this, this.$centroid) {
                    final long $centroid;
                    final f $start;
                    final long $targetOffset;
                    final b $targetZoom;

                    {
                        this.$start = f0;
                        this.$targetZoom = b0;
                        this.$targetOffset = v;
                        ZoomableState.this = zoomableState0;
                        this.$centroid = v1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((androidx.compose.animation.core.d)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.core.d d0) {
                        A.checkNotNullParameter(d0, "$this$animateTo");
                        b b0 = b.copy-oyDd2qo$default(this.$start.getZoom(), 0L, i0.b.lerp(this.$start.getZoom().getUserZoom(), this.$targetZoom.getUserZoom(), ((Number)d0.getValue()).floatValue()), 1, null);
                        long v = j.lerp-Wko1d7g(c.times-3MmeM6k(i.unaryMinus-F1C5BW0(this.$start.getOffset-F1C5BW0()), this.$start.getZoom()), c.times-3MmeM6k(i.unaryMinus-F1C5BW0(this.$targetOffset), this.$targetZoom), ((Number)d0.getValue()).floatValue());
                        f f0 = ZoomableState.this.getRawTransformation$zoomable_release();
                        A.checkNotNull(f0);
                        f f1 = f.copy-lq-_M4o$default(f0, c.div-3MmeM6k(i.unaryMinus-F1C5BW0(v), b0), b0, this.$centroid, 0L, 8, null);
                        ZoomableState.this.setRawTransformation$zoomable_release(f1);
                    }
                };
                this.label = 1;
                return SuspendAnimationKt.animateTo$default(g0, O7.a.boxFloat(1.0f), l00, false, zoomableState$smoothlyToggleZoom$2$10, this, 4, null) == object1 ? object1 : L.INSTANCE;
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
}

