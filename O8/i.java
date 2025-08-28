package o8;

import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.StringTableTypes;

public final class i extends l {
    public i(JvmProtoBuf.StringTableTypes jvmProtoBuf$StringTableTypes0, String[] arr_s) {
        A.checkNotNullParameter(jvmProtoBuf$StringTableTypes0, "types");
        Set set0;
        A.checkNotNullParameter(arr_s, "strings");
        List list0 = jvmProtoBuf$StringTableTypes0.getLocalNameList();
        if(list0.isEmpty()) {
            set0 = T0.emptySet();
        }
        else {
            A.checkNotNullExpressionValue(list0, "_init_$lambda$0");
            set0 = s0.toSet(list0);
        }
        List list1 = jvmProtoBuf$StringTableTypes0.getRecordList();
        A.checkNotNullExpressionValue(list1, "types.recordList");
        super(arr_s, set0, m.toExpandedRecordsList(list1));
    }
}

