package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.a1;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.u0;
import androidx.compose.ui.g;
import g0.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public interface AnimatedContentTransitionScope extends u0 {
    g getContentAlignment();

    @Override  // androidx.compose.animation.core.u0
    Object getInitialState();

    default A getKeepUntilTransitionsFinished(z z0) {
        return z0.getKeepUntilTransitionsFinished$animation_release();
    }

    @Override  // androidx.compose.animation.core.u0
    Object getTargetState();

    @Override  // androidx.compose.animation.core.u0
    default boolean isTransitioningTo(Object object0, Object object1) {
        return u0.super.isTransitioningTo(object0, object1);
    }

    x slideIntoContainer-mOhB8PU(int arg1, H arg2, l arg3);

    static x slideIntoContainer-mOhB8PU$default(AnimatedContentTransitionScope animatedContentTransitionScope0, int v, H h0, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideIntoContainer-mOhB8PU");
        }
        if((v1 & 2) != 0) {
            h0 = f.spring$default(0.0f, 0.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 3, null);
        }
        if((v1 & 4) != 0) {
            l0 = androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer.1.INSTANCE;
        }
        return ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).slideIntoContainer-mOhB8PU(v, h0, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "S", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer.1 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer.1 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer.1.INSTANCE = new androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer.1();
            }

            public androidx.compose.animation.AnimatedContentTransitionScope.slideIntoContainer.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return v;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    A slideOutOfContainer-mOhB8PU(int arg1, H arg2, l arg3);

    static A slideOutOfContainer-mOhB8PU$default(AnimatedContentTransitionScope animatedContentTransitionScope0, int v, H h0, l l0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideOutOfContainer-mOhB8PU");
        }
        if((v1 & 2) != 0) {
            h0 = f.spring$default(0.0f, 0.0f, u.box-impl(a1.getVisibilityThreshold(u.Companion)), 3, null);
        }
        if((v1 & 4) != 0) {
            l0 = androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer.1.INSTANCE;
        }
        return ((AnimatedContentTransitionScopeImpl)animatedContentTransitionScope0).slideOutOfContainer-mOhB8PU(v, h0, l0);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0000\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "S", "it", "invoke", "(I)Ljava/lang/Integer;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer.1 extends Lambda implements l {
            public static final androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer.1 INSTANCE;

            static {
                androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer.1.INSTANCE = new androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer.1();
            }

            public androidx.compose.animation.AnimatedContentTransitionScope.slideOutOfContainer.1() {
                super(1);
            }

            public final Integer invoke(int v) {
                return v;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).intValue());
            }
        }

    }

    q using(q arg1, g0 arg2);
}

