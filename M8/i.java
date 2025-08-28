package m8;

import java.util.LinkedList;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName.Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable.QualifiedName;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.QualifiedNameTable;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.StringTable;

public final class i implements g {
    public final ProtoBuf.StringTable a;
    public final ProtoBuf.QualifiedNameTable b;

    public i(ProtoBuf.StringTable protoBuf$StringTable0, ProtoBuf.QualifiedNameTable protoBuf$QualifiedNameTable0) {
        A.checkNotNullParameter(protoBuf$StringTable0, "strings");
        A.checkNotNullParameter(protoBuf$QualifiedNameTable0, "qualifiedNames");
        super();
        this.a = protoBuf$StringTable0;
        this.b = protoBuf$QualifiedNameTable0;
    }

    public final Triple a(int v) {
        LinkedList linkedList0 = new LinkedList();
        LinkedList linkedList1 = new LinkedList();
        boolean z = false;
        while(v != -1) {
            QualifiedName protoBuf$QualifiedNameTable$QualifiedName0 = this.b.getQualifiedName(v);
            String s = this.a.getString(protoBuf$QualifiedNameTable$QualifiedName0.getShortName());
            Kind protoBuf$QualifiedNameTable$QualifiedName$Kind0 = protoBuf$QualifiedNameTable$QualifiedName0.getKind();
            A.checkNotNull(protoBuf$QualifiedNameTable$QualifiedName$Kind0);
            switch(h.$EnumSwitchMapping$0[protoBuf$QualifiedNameTable$QualifiedName$Kind0.ordinal()]) {
                case 1: {
                    linkedList1.addFirst(s);
                    break;
                }
                case 2: {
                    linkedList0.addFirst(s);
                    break;
                }
                case 3: {
                    linkedList1.addFirst(s);
                    z = true;
                }
            }
            v = protoBuf$QualifiedNameTable$QualifiedName0.getParentQualifiedName();
        }
        return new Triple(linkedList0, linkedList1, Boolean.valueOf(z));
    }

    @Override  // m8.g
    public String getQualifiedClassName(int v) {
        Triple triple0 = this.a(v);
        List list0 = (List)triple0.component1();
        String s = s0.joinToString$default(((List)triple0.component2()), ".", null, null, 0, null, null, 62, null);
        return list0.isEmpty() ? s : s0.joinToString$default(list0, "/", null, null, 0, null, null, 62, null) + '/' + s;
    }

    @Override  // m8.g
    public String getString(int v) {
        String s = this.a.getString(v);
        A.checkNotNullExpressionValue(s, "strings.getString(index)");
        return s;
    }

    @Override  // m8.g
    public boolean isLocalClassName(int v) {
        return ((Boolean)this.a(v).getThird()).booleanValue();
    }
}

