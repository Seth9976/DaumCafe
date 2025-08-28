package androidx.compose.material3;

import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/p2;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/material3/p2;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.SnackbarHostKt.lambda-1.1 extends Lambda implements q {
    public static final ComposableSingletons.SnackbarHostKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.SnackbarHostKt.lambda-1.1.INSTANCE = new ComposableSingletons.SnackbarHostKt.lambda-1.1();
    }

    public ComposableSingletons.SnackbarHostKt.lambda-1.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((p2)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(p2 p20, o o0, int v) {
        int v1 = (v & 6) == 0 ? v | (((s)o0).changed(p20) ? 4 : 2) : v;
        if((v1 & 19) == 18 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        SnackbarKt.Snackbar-sDKtq54(p20, null, false, null, 0L, 0L, 0L, 0L, 0L, o0, v1 & 14, 510);
    }
}

