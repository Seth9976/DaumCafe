package androidx.compose.ui.text;

import U7.l;
import androidx.compose.runtime.saveable.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "it", "", "Landroidx/compose/ui/text/g;", "invoke", "(Ljava/lang/Object;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.AnnotationRangeListSaver.2 extends Lambda implements l {
    public static final SaversKt.AnnotationRangeListSaver.2 INSTANCE;

    static {
        SaversKt.AnnotationRangeListSaver.2.INSTANCE = new SaversKt.AnnotationRangeListSaver.2();
    }

    public SaversKt.AnnotationRangeListSaver.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(object0);
    }

    public final List invoke(Object object0) {
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list0 = new ArrayList(((List)object0).size());
        int v = ((List)object0).size();
        for(int v1 = 0; v1 < v; ++v1) {
            Object object1 = ((List)object0).get(v1);
            i i0 = Q.c;
            g g0 = A.areEqual(object1, Boolean.FALSE) && !(i0 instanceof v) || object1 == null ? null : ((g)i0.restore(object1));
            A.checkNotNull(g0);
            list0.add(g0);
        }
        return list0;
    }
}

