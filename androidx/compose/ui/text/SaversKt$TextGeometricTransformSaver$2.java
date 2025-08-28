package androidx.compose.ui.text;

import U7.l;
import androidx.compose.ui.text.style.G;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/style/G;", "invoke", "(Ljava/lang/Object;)Landroidx/compose/ui/text/style/G;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextGeometricTransformSaver.2 extends Lambda implements l {
    public static final SaversKt.TextGeometricTransformSaver.2 INSTANCE;

    static {
        SaversKt.TextGeometricTransformSaver.2.INSTANCE = new SaversKt.TextGeometricTransformSaver.2();
    }

    public SaversKt.TextGeometricTransformSaver.2() {
        super(1);
    }

    public final G invoke(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
        return new G(((Number)((List)object0).get(0)).floatValue(), ((Number)((List)object0).get(1)).floatValue());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }
}

