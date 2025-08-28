package androidx.compose.runtime.saveable;

import U7.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0007\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0002\u001A\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/runtime/saveable/l;", "it", "", "", "invoke", "(Landroidx/compose/runtime/saveable/l;Ljava/lang/Object;)Ljava/util/List;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class MapSaverKt.mapSaver.1 extends Lambda implements p {
    final p $save;

    public MapSaverKt.mapSaver.1(p p0) {
        this.$save = p0;
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), object1);
    }

    public final List invoke(l l0, Object object0) {
        List list0 = new ArrayList();
        for(Object object1: ((Map)this.$save.invoke(l0, object0)).entrySet()) {
            list0.add(((Map.Entry)object1).getKey());
            list0.add(((Map.Entry)object1).getValue());
        }
        return list0;
    }
}

