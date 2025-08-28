package androidx.compose.ui.text;

import U7.p;
import androidx.compose.runtime.saveable.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0007\u001A\u0004\u0018\u00010\u0003*\u00020\u00002\u0014\u0010\u0004\u001A\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/runtime/saveable/l;", "", "Landroidx/compose/ui/text/g;", "", "it", "invoke", "(Landroidx/compose/runtime/saveable/l;Ljava/util/List;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SaversKt.AnnotationRangeListSaver.1 extends Lambda implements p {
    public static final SaversKt.AnnotationRangeListSaver.1 INSTANCE;

    static {
        SaversKt.AnnotationRangeListSaver.1.INSTANCE = new SaversKt.AnnotationRangeListSaver.1();
    }

    public SaversKt.AnnotationRangeListSaver.1() {
        super(2);
    }

    public final Object invoke(l l0, List list0) {
        Object object0 = new ArrayList(list0.size());
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((Collection)object0).add(Q.save(((g)list0.get(v1)), Q.c, l0));
        }
        return object0;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((List)object1));
    }
}

