package androidx.compose.material3;

import U7.q;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "", "Landroidx/compose/animation/core/H;", "Landroidx/compose/ui/graphics/b0;", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TabKt.TabTransition.color.2 extends Lambda implements q {
    public static final TabKt.TabTransition.color.2 INSTANCE;

    static {
        TabKt.TabTransition.color.2.INSTANCE = new TabKt.TabTransition.color.2();
    }

    public TabKt.TabTransition.color.2() {
        super(3);
    }

    public final H invoke(u0 u00, o o0, int v) {
        ((s)o0).startReplaceGroup(0xCA60D591);
        H h0 = u00.isTransitioningTo(Boolean.FALSE, Boolean.TRUE) ? f.tween(150, 100, G.getLinearEasing()) : f.tween$default(100, 0, G.getLinearEasing(), 2, null);
        ((s)o0).endReplaceGroup();
        return h0;
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
    }
}

