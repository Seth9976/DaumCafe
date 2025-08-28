package androidx.compose.material3;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.text.input.Y;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/D0;", "Landroidx/compose/ui/text/input/Y;", "invoke", "()Landroidx/compose/runtime/D0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TimePickerKt.TimeInputImpl.hourValue.2.1 extends Lambda implements a {
    final L2 $state;

    public TimePickerKt.TimeInputImpl.hourValue.2.1(L2 l20) {
        this.$state = l20;
        super(0);
    }

    public final D0 invoke() {
        return S1.mutableStateOf$default(new Y(s.toLocalString$default(TimePickerKt.getHourForDisplay(this.$state), 2, 0, false, 6, null), 0L, null, 6, null), null, 2, null);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

