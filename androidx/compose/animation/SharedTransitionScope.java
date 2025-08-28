package androidx.compose.animation;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.k0;
import androidx.compose.ui.w;
import kotlin.f;

public interface SharedTransitionScope extends k0 {
    Q OverlayClip(w1 arg1);

    @Override  // androidx.compose.ui.layout.k0
    N getLookaheadScopeCoordinates(M0 arg1);

    boolean isTransitionActive();

    @Override  // androidx.compose.ui.layout.k0
    default long localLookaheadPositionOf-au-aQtc(N n0, N n1, long v, boolean z) {
        return k0.super.localLookaheadPositionOf-au-aQtc(n0, n1, v, z);
    }

    Y rememberSharedContentState(Object arg1, o arg2, int arg3);

    w renderInSharedTransitionScopeOverlay(w arg1, a arg2, float arg3, p arg4);

    static w renderInSharedTransitionScopeOverlay$default(SharedTransitionScope sharedTransitionScope0, w w0, a a0, float f, p p0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderInSharedTransitionScopeOverlay");
        }
        if((v & 1) != 0) {
            a0 = new a(sharedTransitionScope0) {
                {
                    SharedTransitionScope.this = sharedTransitionScope0;
                    super(0);
                }

                public final Boolean invoke() {
                    return Boolean.valueOf(((SharedTransitionScopeImpl)SharedTransitionScope.this).isTransitionActive());
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
        }
        if((v & 2) != 0) {
            f = 0.0f;
        }
        if((v & 4) != 0) {
            p0 = SharedTransitionScopeKt.access$getDefaultClipInOverlayDuringTransition$p();
        }
        return ((SharedTransitionScopeImpl)sharedTransitionScope0).renderInSharedTransitionScopeOverlay(w0, a0, f, p0);
    }

    @f
    default x scaleInSharedContentToBounds(B b0, g g0) {
        return EnterExitTransitionKt.withEffect(x.Companion.getNone(), new androidx.compose.animation.p(b0, g0));
    }

    static x scaleInSharedContentToBounds$default(SharedTransitionScope sharedTransitionScope0, B b0, g g0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scaleInSharedContentToBounds");
        }
        if((v & 1) != 0) {
            b0 = B.Companion.getFit();
        }
        if((v & 2) != 0) {
            g0 = g.Companion.getCenter();
        }
        return ((SharedTransitionScopeImpl)sharedTransitionScope0).scaleInSharedContentToBounds(b0, g0);
    }

    @f
    default A scaleOutSharedContentToBounds(B b0, g g0) {
        return EnterExitTransitionKt.withEffect(A.Companion.getNone(), new androidx.compose.animation.p(b0, g0));
    }

    static A scaleOutSharedContentToBounds$default(SharedTransitionScope sharedTransitionScope0, B b0, g g0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scaleOutSharedContentToBounds");
        }
        if((v & 1) != 0) {
            b0 = B.Companion.getFit();
        }
        if((v & 2) != 0) {
            g0 = g.Companion.getCenter();
        }
        return ((SharedTransitionScopeImpl)sharedTransitionScope0).scaleOutSharedContentToBounds(b0, g0);
    }

    w sharedBounds(w arg1, Y arg2, AnimatedVisibilityScope arg3, x arg4, A arg5, m arg6, X arg7, V arg8, boolean arg9, float arg10, Q arg11);

    static w sharedBounds$default(SharedTransitionScope sharedTransitionScope0, w w0, Y y0, AnimatedVisibilityScope animatedVisibilityScope0, x x0, A a0, m m0, X x1, V v0, boolean z, float f, Q q0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedBounds");
        }
        x x2 = (v1 & 4) == 0 ? x0 : EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null);
        A a1 = (v1 & 8) == 0 ? a0 : EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null);
        m m1 = (v1 & 16) == 0 ? m0 : SharedTransitionScopeKt.access$getDefaultBoundsTransform$p();
        X x3 = (v1 & 0x20) == 0 ? x1 : X.Companion.ScaleToBounds(B.Companion.getFillWidth(), g.Companion.getCenter());
        V v2 = (v1 & 0x40) == 0 ? v0 : V.Companion.getContentSize();
        boolean z1 = (v1 & 0x80) == 0 ? z : true;
        float f1 = (v1 & 0x100) == 0 ? f : 0.0f;
        return (v1 & 0x200) == 0 ? ((SharedTransitionScopeImpl)sharedTransitionScope0).sharedBounds(w0, y0, animatedVisibilityScope0, x2, a1, m1, x3, v2, z1, f1, q0) : ((SharedTransitionScopeImpl)sharedTransitionScope0).sharedBounds(w0, y0, animatedVisibilityScope0, x2, a1, m1, x3, v2, z1, f1, SharedTransitionScopeKt.access$getParentClip$p());
    }

    w sharedElement(w arg1, Y arg2, AnimatedVisibilityScope arg3, m arg4, V arg5, boolean arg6, float arg7, Q arg8);

    static w sharedElement$default(SharedTransitionScope sharedTransitionScope0, w w0, Y y0, AnimatedVisibilityScope animatedVisibilityScope0, m m0, V v0, boolean z, float f, Q q0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElement");
        }
        m m1 = (v1 & 4) == 0 ? m0 : SharedTransitionScopeKt.access$getDefaultBoundsTransform$p();
        V v2 = (v1 & 8) == 0 ? v0 : V.Companion.getContentSize();
        boolean z1 = (v1 & 16) == 0 ? z : true;
        float f1 = (v1 & 0x20) == 0 ? f : 0.0f;
        return (v1 & 0x40) == 0 ? ((SharedTransitionScopeImpl)sharedTransitionScope0).sharedElement(w0, y0, animatedVisibilityScope0, m1, v2, z1, f1, q0) : ((SharedTransitionScopeImpl)sharedTransitionScope0).sharedElement(w0, y0, animatedVisibilityScope0, m1, v2, z1, f1, SharedTransitionScopeKt.access$getParentClip$p());
    }

    w sharedElementWithCallerManagedVisibility(w arg1, Y arg2, boolean arg3, m arg4, V arg5, boolean arg6, float arg7, Q arg8);

    static w sharedElementWithCallerManagedVisibility$default(SharedTransitionScope sharedTransitionScope0, w w0, Y y0, boolean z, m m0, V v0, boolean z1, float f, Q q0, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElementWithCallerManagedVisibility");
        }
        m m1 = (v1 & 4) == 0 ? m0 : SharedTransitionScopeKt.access$getDefaultBoundsTransform$p();
        V v2 = (v1 & 8) == 0 ? v0 : V.Companion.getContentSize();
        boolean z2 = (v1 & 16) == 0 ? z1 : true;
        float f1 = (v1 & 0x20) == 0 ? f : 0.0f;
        return (v1 & 0x40) == 0 ? ((SharedTransitionScopeImpl)sharedTransitionScope0).sharedElementWithCallerManagedVisibility(w0, y0, z, m1, v2, z2, f1, q0) : ((SharedTransitionScopeImpl)sharedTransitionScope0).sharedElementWithCallerManagedVisibility(w0, y0, z, m1, v2, z2, f1, SharedTransitionScopeKt.access$getParentClip$p());
    }

    w skipToLookaheadSize(w arg1);

    @Override  // androidx.compose.ui.layout.k0
    N toLookaheadCoordinates(N arg1);
}

