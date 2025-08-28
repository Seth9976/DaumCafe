package androidx.compose.material3;

import O7.d;
import U7.p;
import U7.r;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.e;
import androidx.compose.material3.internal.E;
import androidx.compose.material3.internal.f;
import androidx.compose.material3.internal.h;
import androidx.compose.material3.internal.v;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.FloatRef;

@d(c = "androidx.compose.material3.DrawerState$animateTo$3", f = "NavigationDrawer.kt", i = {}, l = {0xFE}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001A\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0002H\u008A@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/material3/internal/f;", "Landroidx/compose/material3/internal/v;", "Landroidx/compose/material3/DrawerValue;", "anchors", "latestTarget", "Lkotlin/L;", "<anonymous>", "(Landroidx/compose/material3/internal/f;Landroidx/compose/material3/internal/v;Landroidx/compose/material3/DrawerValue;)V"}, k = 3, mv = {1, 8, 0})
final class DrawerState.animateTo.3 extends SuspendLambda implements r {
    final e $animationSpec;
    final float $velocity;
    private Object L$0;
    Object L$1;
    Object L$2;
    int label;

    public DrawerState.animateTo.3(DrawerState drawerState0, float f, e e0, kotlin.coroutines.d d0) {
        DrawerState.this = drawerState0;
        this.$velocity = f;
        this.$animationSpec = e0;
        super(4, d0);
    }

    public final Object invoke(f f0, v v0, DrawerValue drawerValue0, kotlin.coroutines.d d0) {
        DrawerState.animateTo.3 drawerState$animateTo$30 = new DrawerState.animateTo.3(DrawerState.this, this.$velocity, this.$animationSpec, d0);
        drawerState$animateTo$30.L$0 = f0;
        drawerState$animateTo$30.L$1 = v0;
        drawerState$animateTo$30.L$2 = drawerValue0;
        return drawerState$animateTo$30.invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        return this.invoke(((f)object0), ((v)object1), ((DrawerValue)object2), ((kotlin.coroutines.d)object3));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                kotlin.r.throwOnFailure(object0);
                f f0 = (f)this.L$0;
                float f1 = ((E)(((v)this.L$1))).positionOf(((DrawerValue)this.L$2));
                if(!Float.isNaN(f1)) {
                    Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                    float f2 = Float.isNaN(DrawerState.this.getCurrentOffset()) ? 0.0f : DrawerState.this.getCurrentOffset();
                    ref$FloatRef0.element = f2;
                    androidx.compose.material3.DrawerState.animateTo.3.1 drawerState$animateTo$3$10 = new p(ref$FloatRef0) {
                        final f $$this$anchoredDrag;
                        final Ref.FloatRef $prev;

                        {
                            this.$$this$anchoredDrag = f0;
                            this.$prev = ref$FloatRef0;
                            super(2);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            this.invoke(((Number)object0).floatValue(), ((Number)object1).floatValue());
                            return L.INSTANCE;
                        }

                        public final void invoke(float f, float f1) {
                            ((h)this.$$this$anchoredDrag).dragTo(f, f1);
                            this.$prev.element = f;
                        }
                    };
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    if(SuspendAnimationKt.animate(f2, f1, this.$velocity, this.$animationSpec, drawerState$animateTo$3$10, this) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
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
}

