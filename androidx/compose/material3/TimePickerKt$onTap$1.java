package androidx.compose.material3;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.compose.material3.TimePickerKt", f = "TimePicker.kt", i = {0, 0, 1, 1}, l = {894, 897}, m = "onTap-rOwcSBo", n = {"$this$onTap_u2drOwcSBo", "autoSwitchToMinute", "$this$onTap_u2drOwcSBo", "autoSwitchToMinute"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class TimePickerKt.onTap.1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    Object result;

    public TimePickerKt.onTap.1(kotlin.coroutines.d d0) {
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return TimePickerKt.access$onTap-rOwcSBo(null, 0.0f, 0.0f, 0.0f, false, 0L, this);
    }
}

