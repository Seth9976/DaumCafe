package androidx.compose.material3;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.DateRangePickerKt.lambda-1.1 extends Lambda implements p {
    public static final ComposableSingletons.DateRangePickerKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.DateRangePickerKt.lambda-1.1.INSTANCE = new ComposableSingletons.DateRangePickerKt.lambda-1.1();
    }

    public ComposableSingletons.DateRangePickerKt.lambda-1.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 3) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        TextKt.Text--4IGK_g("-", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 6, 0, 0x1FFFE);
    }
}

