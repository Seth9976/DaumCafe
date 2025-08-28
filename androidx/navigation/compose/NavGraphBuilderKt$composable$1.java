package androidx.navigation.compose;

import U7.q;
import U7.r;
import androidx.compose.animation.d;
import androidx.compose.runtime.o;
import androidx.navigation.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/d;", "Landroidx/navigation/s;", "entry", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/d;Landroidx/navigation/s;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavGraphBuilderKt.composable.1 extends Lambda implements r {
    final q $content;

    public NavGraphBuilderKt.composable.1(q q0) {
        this.$content = q0;
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((d)object0), ((s)object1), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(d d0, s s0, o o0, int v) {
        this.$content.invoke(s0, o0, ((int)(v >> 3 & 14)));
    }
}

