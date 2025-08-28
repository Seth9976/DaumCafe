package androidx.compose.material3.pulltorefresh;

import O7.a;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import kotlin.L;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;

public final class d implements b {
    public static final int $stable;
    public static final c Companion;
    public final Animatable a;
    public static final i b;

    static {
        d.Companion = new c(null);
        d.b = k.Saver(PullToRefreshStateImpl.Companion.Saver.1.INSTANCE, PullToRefreshStateImpl.Companion.Saver.2.INSTANCE);
    }

    public d() {
        this(new Animatable(0.0f, H0.getVectorConverter(u.INSTANCE), null, null, 12, null));
    }

    public d(Animatable animatable0) {
        super();
        this.a = animatable0;
    }

    public d(Animatable animatable0, s s0) {
        this(animatable0);
    }

    public static final Animatable access$getAnim$p(d d0) {
        return d0.a;
    }

    public static final i access$getSaver$cp() {
        return d.b;
    }

    @Override  // androidx.compose.material3.pulltorefresh.b
    public Object animateToHidden(kotlin.coroutines.d d0) {
        Object object0 = Animatable.animateTo$default(this.a, a.boxFloat(0.0f), null, null, null, d0, 14, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.material3.pulltorefresh.b
    public Object animateToThreshold(kotlin.coroutines.d d0) {
        Object object0 = Animatable.animateTo$default(this.a, a.boxFloat(1.0f), null, null, null, d0, 14, null);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // androidx.compose.material3.pulltorefresh.b
    public float getDistanceFraction() {
        return ((Number)this.a.getValue()).floatValue();
    }

    @Override  // androidx.compose.material3.pulltorefresh.b
    public boolean isAnimating() {
        return this.a.isRunning();
    }

    @Override  // androidx.compose.material3.pulltorefresh.b
    public Object snapTo(float f, kotlin.coroutines.d d0) {
        Object object0 = this.a.snapTo(a.boxFloat(f), d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

