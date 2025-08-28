package m8;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Type;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.TypeTable;

public final class l {
    public final List a;

    public l(ProtoBuf.TypeTable protoBuf$TypeTable0) {
        A.checkNotNullParameter(protoBuf$TypeTable0, "typeTable");
        super();
        List list0 = protoBuf$TypeTable0.getTypeList();
        if(protoBuf$TypeTable0.hasFirstNullable()) {
            int v = protoBuf$TypeTable0.getFirstNullable();
            List list1 = protoBuf$TypeTable0.getTypeList();
            A.checkNotNullExpressionValue(list1, "typeTable.typeList");
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
            int v1 = 0;
            for(Object object0: list1) {
                if(v1 < 0) {
                    h0.throwIndexOverflow();
                }
                ProtoBuf.Type protoBuf$Type0 = (ProtoBuf.Type)object0;
                if(v1 >= v) {
                    protoBuf$Type0 = protoBuf$Type0.toBuilder().setNullable(true).build();
                }
                arrayList0.add(protoBuf$Type0);
                ++v1;
            }
            list0 = arrayList0;
        }
        A.checkNotNullExpressionValue(list0, "run {\n        val origin… else originalTypes\n    }");
        this.a = list0;
    }

    public final ProtoBuf.Type get(int v) {
        return (ProtoBuf.Type)this.a.get(v);
    }
}

