package androidx.compose.ui.text;

import U7.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Landroidx/compose/ui/text/h0;", "invoke-VqIyPBM", "(Ljava/lang/Object;)Landroidx/compose/ui/text/h0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.TextRangeSaver.2 extends Lambda implements l {
    public static final SaversKt.TextRangeSaver.2 INSTANCE;

    static {
        SaversKt.TextRangeSaver.2.INSTANCE = new SaversKt.TextRangeSaver.2();
    }

    public SaversKt.TextRangeSaver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke-VqIyPBM(object0);
    }

    public final h0 invoke-VqIyPBM(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        Object object1 = ((List)object0).get(0);
        Integer integer0 = null;
        Integer integer1 = object1 == null ? null : ((Integer)object1);
        A.checkNotNull(integer1);
        int v = integer1.intValue();
        Object object2 = ((List)object0).get(1);
        if(object2 != null) {
            integer0 = (Integer)object2;
        }
        A.checkNotNull(integer0);
        return h0.box-impl(i0.TextRange(v, integer0.intValue()));
    }
}

