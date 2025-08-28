package androidx.compose.material3.pulltorefresh;

import U7.l;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.H0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.u;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/material3/pulltorefresh/d;", "invoke", "(F)Landroidx/compose/material3/pulltorefresh/d;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PullToRefreshStateImpl.Companion.Saver.2 extends Lambda implements l {
    public static final PullToRefreshStateImpl.Companion.Saver.2 INSTANCE;

    static {
        PullToRefreshStateImpl.Companion.Saver.2.INSTANCE = new PullToRefreshStateImpl.Companion.Saver.2();
    }

    public PullToRefreshStateImpl.Companion.Saver.2() {
        super(1);
    }

    public final d invoke(float f) {
        return new d(new Animatable(f, H0.getVectorConverter(u.INSTANCE), null, null, 12, null), null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Number)object0).floatValue());
    }
}

