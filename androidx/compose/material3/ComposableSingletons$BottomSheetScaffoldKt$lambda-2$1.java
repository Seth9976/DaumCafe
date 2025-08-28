package androidx.compose.material3;

import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/material3/SnackbarHostState;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.BottomSheetScaffoldKt.lambda-2.1 extends Lambda implements q {
    public static final ComposableSingletons.BottomSheetScaffoldKt.lambda-2.1 INSTANCE;

    static {
        ComposableSingletons.BottomSheetScaffoldKt.lambda-2.1.INSTANCE = new ComposableSingletons.BottomSheetScaffoldKt.lambda-2.1();
    }

    public ComposableSingletons.BottomSheetScaffoldKt.lambda-2.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((SnackbarHostState)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(SnackbarHostState snackbarHostState0, o o0, int v) {
        if((v & 6) == 0) {
            v |= (((s)o0).changed(snackbarHostState0) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        SnackbarHostKt.SnackbarHost(snackbarHostState0, null, null, o0, v & 14, 6);
    }
}

