package androidx.compose.ui.text;

import U7.l;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/graphics/b0;", "invoke-ijrfgN4", "(Ljava/lang/Object;)Landroidx/compose/ui/graphics/b0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.ColorSaver.2 extends Lambda implements l {
    public static final SaversKt.ColorSaver.2 INSTANCE;

    static {
        SaversKt.ColorSaver.2.INSTANCE = new SaversKt.ColorSaver.2();
    }

    public SaversKt.ColorSaver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-ijrfgN4(object0);
    }

    public final b0 invoke-ijrfgN4(Object object0) {
        if(A.areEqual(object0, Boolean.FALSE)) {
            return b0.box-impl(b0.Companion.getUnspecified-0d7_KjU());
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.Int");
        return b0.box-impl(e0.Color(((int)(((Integer)object0)))));
    }
}

