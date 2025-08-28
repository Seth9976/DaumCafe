package o8;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes.Record;

public abstract class m {
    public static final List toExpandedRecordsList(List list0) {
        A.checkNotNullParameter(list0, "<this>");
        List list1 = new ArrayList();
        ((ArrayList)list1).ensureCapacity(list0.size());
        for(Object object0: list0) {
            Record jvmProtoBuf$StringTableTypes$Record0 = (Record)object0;
            int v = jvmProtoBuf$StringTableTypes$Record0.getRange();
            for(int v1 = 0; v1 < v; ++v1) {
                ((ArrayList)list1).add(jvmProtoBuf$StringTableTypes$Record0);
            }
        }
        ((ArrayList)list1).trimToSize();
        return list1;
    }
}

