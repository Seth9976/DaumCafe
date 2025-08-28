package androidx.compose.animation.core;

import U7.p;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class DeferredTargetAnimation {
    public static final int $stable = 8;
    public final F0 a;
    public final D0 b;
    public Animatable c;

    public DeferredTargetAnimation(F0 f00) {
        super();
        this.a = f00;
        this.b = S1.mutableStateOf$default(null, null, 2, null);
    }

    public static final Object access$get_pendingTarget(DeferredTargetAnimation deferredTargetAnimation0) {
        return deferredTargetAnimation0.b.getValue();
    }

    public final Object getPendingTarget() {
        return this.b.getValue();
    }

    // 去混淆评级： 低(20)
    public final boolean isIdle() {
        return A.areEqual(this.b.getValue(), (this.c == null ? null : this.c.getTargetValue())) && (this.c == null || !this.c.isRunning());
    }

    public final Object updateTarget(Object object0, V v0, H h0) {
        Animatable animatable1;
        this.b.setValue(object0);
        Animatable animatable0 = this.c;
        if(animatable0 == null) {
            animatable1 = new Animatable(object0, this.a, null, null, 12, null);
            this.c = animatable1;
        }
        else {
            animatable1 = animatable0;
        }
        l.launch$default(v0, null, null, new p(this, object0, h0, null) {
            final Animatable $anim;
            final H $animationSpec;
            final Object $target;
            int label;

            {
                this.$anim = animatable0;
                DeferredTargetAnimation.this = deferredTargetAnimation0;
                this.$target = object0;
                this.$animationSpec = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.animation.core.DeferredTargetAnimation.updateTarget.1(this.$anim, DeferredTargetAnimation.this, this.$target, this.$animationSpec, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.animation.core.DeferredTargetAnimation.updateTarget.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(!A.areEqual(this.$anim.getTargetValue(), DeferredTargetAnimation.access$get_pendingTarget(DeferredTargetAnimation.this))) {
                            this.label = 1;
                            if(Animatable.animateTo$default(this.$anim, this.$target, this.$animationSpec, null, null, this, 12, null) == object1) {
                                return object1;
                            }
                        }
                        return L.INSTANCE;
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
        }, 3, null);
        return animatable1.getValue();
    }

    public static Object updateTarget$default(DeferredTargetAnimation deferredTargetAnimation0, Object object0, V v0, H h0, int v1, Object object1) {
        if((v1 & 4) != 0) {
            h0 = f.spring$default(0.0f, 0.0f, null, 7, null);
        }
        return deferredTargetAnimation0.updateTarget(object0, v0, h0);
    }
}

