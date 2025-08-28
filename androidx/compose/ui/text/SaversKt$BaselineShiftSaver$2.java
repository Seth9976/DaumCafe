package androidx.compose.ui.text;

import U7.l;
import androidx.compose.ui.text.style.b;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/style/b;", "invoke-jTk7eUs", "(Ljava/lang/Object;)Landroidx/compose/ui/text/style/b;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.BaselineShiftSaver.2 extends Lambda implements l {
    public static final SaversKt.BaselineShiftSaver.2 INSTANCE;

    static {
        SaversKt.BaselineShiftSaver.2.INSTANCE = new SaversKt.BaselineShiftSaver.2();
    }

    public SaversKt.BaselineShiftSaver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-jTk7eUs(object0);
    }

    public final b invoke-jTk7eUs(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Float");
        return b.box-impl(b.constructor-impl(((float)(((Float)object0)))));
    }
}

