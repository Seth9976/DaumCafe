package androidx.compose.material3;

import U7.a;
import androidx.compose.runtime.D0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class DatePickerKt.DatePickerContent.2.3.1 extends Lambda implements a {
    final D0 $yearPickerVisible$delegate;

    public DatePickerKt.DatePickerContent.2.3.1(D0 d00) {
        this.$yearPickerVisible$delegate = d00;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        boolean z = DatePickerKt.access$DatePickerContent$lambda$10(this.$yearPickerVisible$delegate);
        DatePickerKt.access$DatePickerContent$lambda$11(this.$yearPickerVisible$delegate, !z);
    }
}

