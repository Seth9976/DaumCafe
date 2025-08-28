package androidx.compose.ui.text;

import U7.l;
import androidx.compose.ui.text.font.T;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/font/T;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/font/T;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.FontWeightSaver.2 extends Lambda implements l {
    public static final SaversKt.FontWeightSaver.2 INSTANCE;

    static {
        SaversKt.FontWeightSaver.2.INSTANCE = new SaversKt.FontWeightSaver.2();
    }

    public SaversKt.FontWeightSaver.2() {
        super(1);
    }

    public final T invoke(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        return new T(((int)(((Integer)object0))));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

