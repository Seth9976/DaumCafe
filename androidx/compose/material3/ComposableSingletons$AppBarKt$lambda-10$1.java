package androidx.compose.material3;

import U7.q;
import androidx.compose.foundation.layout.X0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/X0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/X0;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.AppBarKt.lambda-10.1 extends Lambda implements q {
    public static final ComposableSingletons.AppBarKt.lambda-10.1 INSTANCE;

    static {
        ComposableSingletons.AppBarKt.lambda-10.1.INSTANCE = new ComposableSingletons.AppBarKt.lambda-10.1();
    }

    public ComposableSingletons.AppBarKt.lambda-10.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((X0)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(X0 x00, o o0, int v) {
        if((v & 17) == 16 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
        }
    }
}

