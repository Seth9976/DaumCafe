package androidx.compose.animation.core;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;

public abstract class AnimationKt {
    public static final long MillisToNanos = 1000000L;
    public static final long SecondsToMillis = 1000L;

    public static final y DecayAnimation(J j0, float f, float f1) {
        z z0 = B.generateDecayAnimationSpec(j0);
        i i0 = n.AnimationVector(f1);
        return new y(z0, H0.getVectorConverter(u.INSTANCE), f, i0);
    }

    public static y DecayAnimation$default(J j0, float f, float f1, int v, Object object0) {
        if((v & 4) != 0) {
            f1 = 0.0f;
        }
        return AnimationKt.DecayAnimation(j0, f, f1);
    }

    public static final r0 TargetBasedAnimation(e e0, F0 f00, Object object0, Object object1, Object object2) {
        return new r0(e0, ((G0)f00), object0, object1, ((m)((G0)f00).getConvertToVector().invoke(object2)));
    }

    public static final r0 createAnimation(I0 i00, m m0, m m1, m m2) {
        return new r0(i00, H0.TwoWayConverter(androidx.compose.animation.core.AnimationKt.createAnimation.1.INSTANCE, androidx.compose.animation.core.AnimationKt.createAnimation.2.INSTANCE), m0, m1, m2);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0005\u001A\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/m;", "V", "it", "invoke", "(Landroidx/compose/animation/core/m;)Landroidx/compose/animation/core/m;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.core.AnimationKt.createAnimation.1 extends Lambda implements l {
            public static final androidx.compose.animation.core.AnimationKt.createAnimation.1 INSTANCE;

            static {
                androidx.compose.animation.core.AnimationKt.createAnimation.1.INSTANCE = new androidx.compose.animation.core.AnimationKt.createAnimation.1();
            }

            public androidx.compose.animation.core.AnimationKt.createAnimation.1() {
                super(1);
            }

            public final m invoke(m m0) {
                return m0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m)object0));
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0010\u0005\u001A\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/m;", "V", "it", "invoke", "(Landroidx/compose/animation/core/m;)Landroidx/compose/animation/core/m;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.core.AnimationKt.createAnimation.2 extends Lambda implements l {
            public static final androidx.compose.animation.core.AnimationKt.createAnimation.2 INSTANCE;

            static {
                androidx.compose.animation.core.AnimationKt.createAnimation.2.INSTANCE = new androidx.compose.animation.core.AnimationKt.createAnimation.2();
            }

            public androidx.compose.animation.core.AnimationKt.createAnimation.2() {
                super(1);
            }

            public final m invoke(m m0) {
                return m0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m)object0));
            }
        }

    }

    public static final long getDurationMillis(b b0) {
        return b0.getDurationNanos() / 1000000L;
    }

    public static final Object getVelocityFromNanos(b b0, long v) {
        return ((G0)b0.getTypeConverter()).getConvertFromVector().invoke(b0.getVelocityVectorFromNanos(v));
    }
}

