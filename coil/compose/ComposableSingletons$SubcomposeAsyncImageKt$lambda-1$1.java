package coil.compose;

import U7.q;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcoil/compose/s;", "Lkotlin/L;", "invoke", "(Lcoil/compose/s;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.SubcomposeAsyncImageKt.lambda-1.1 extends Lambda implements q {
    public static final ComposableSingletons.SubcomposeAsyncImageKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.SubcomposeAsyncImageKt.lambda-1.1.INSTANCE = new ComposableSingletons.SubcomposeAsyncImageKt.lambda-1.1();
    }

    public ComposableSingletons.SubcomposeAsyncImageKt.lambda-1.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((s)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(s s0, o o0, int v) {
        int v1 = (v & 14) == 0 ? (((androidx.compose.runtime.s)o0).changed(s0) ? 4 : 2) | v : v;
        if((v1 & 91) == 18 && ((androidx.compose.runtime.s)o0).getSkipping()) {
            ((androidx.compose.runtime.s)o0).skipToGroupEnd();
            return;
        }
        SubcomposeAsyncImageKt.SubcomposeAsyncImageContent(s0, null, null, null, null, null, 0.0f, null, o0, v1 & 14, 0x7F);
    }
}

