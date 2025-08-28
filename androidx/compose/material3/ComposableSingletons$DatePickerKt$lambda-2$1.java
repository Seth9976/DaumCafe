package androidx.compose.material3;

import D.b;
import F.d;
import U7.p;
import androidx.compose.material3.internal.P;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposableSingletons.DatePickerKt.lambda-2.1 extends Lambda implements p {
    public static final ComposableSingletons.DatePickerKt.lambda-2.1 INSTANCE;

    static {
        ComposableSingletons.DatePickerKt.lambda-2.1.INSTANCE = new ComposableSingletons.DatePickerKt.lambda-2.1();
    }

    public ComposableSingletons.DatePickerKt.lambda-2.1() {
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
        IconKt.Icon-ww6aTOc(d.getDateRange(b.INSTANCE), P.getString-2EP1pXo(G1.m3c_date_picker_switch_to_calendar_mode, o0, 0), null, 0L, o0, 0, 12);
    }
}

