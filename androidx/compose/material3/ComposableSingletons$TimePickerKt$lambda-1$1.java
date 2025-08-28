package androidx.compose.material3;

import U7.q;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/X0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/X0;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.TimePickerKt.lambda-1.1 extends Lambda implements q {
    public static final ComposableSingletons.TimePickerKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.TimePickerKt.lambda-1.1.INSTANCE = new ComposableSingletons.TimePickerKt.lambda-1.1();
    }

    public ComposableSingletons.TimePickerKt.lambda-1.1() {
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
            return;
        }
        TextKt.Text--4IGK_g(P.getString-2EP1pXo(G1.m3c_time_picker_am, o0, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
    }
}

