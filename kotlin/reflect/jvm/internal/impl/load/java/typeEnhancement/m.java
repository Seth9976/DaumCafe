package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.i0;
import kotlin.collections.x0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.t;

public final class m {
    public final String a;
    public final ArrayList b;
    public Pair c;
    public final n d;

    public m(n n0, String s) {
        A.checkNotNullParameter(s, "functionName");
        this.d = n0;
        super();
        this.a = s;
        this.b = new ArrayList();
        this.c = t.to("V", null);
    }

    public final Pair build() {
        SignatureBuildingComponents signatureBuildingComponents0 = SignatureBuildingComponents.INSTANCE;
        String s = this.d.getClassName();
        ArrayList arrayList0 = this.b;
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object0: arrayList0) {
            arrayList1.add(((String)((Pair)object0).getFirst()));
        }
        String s1 = signatureBuildingComponents0.signature(s, signatureBuildingComponents0.jvmDescriptor(this.a, arrayList1, ((String)this.c.getFirst())));
        r r0 = (r)this.c.getSecond();
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList2.add(((r)((Pair)object1).getSecond()));
        }
        return t.to(s1, new l(r0, arrayList2));
    }

    public final void parameter(String s, h[] arr_h) {
        Object object0;
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(arr_h, "qualifiers");
        ArrayList arrayList0 = this.b;
        if(arr_h.length == 0) {
            object0 = null;
        }
        else {
            Iterable iterable0 = b0.withIndex(arr_h);
            LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
            for(Object object1: iterable0) {
                linkedHashMap0.put(((x0)object1).getIndex(), ((h)((x0)object1).getValue()));
            }
            object0 = new r(linkedHashMap0);
        }
        arrayList0.add(t.to(s, object0));
    }

    public final void returns(String s, h[] arr_h) {
        A.checkNotNullParameter(s, "type");
        A.checkNotNullParameter(arr_h, "qualifiers");
        Iterable iterable0 = b0.withIndex(arr_h);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            linkedHashMap0.put(((x0)object0).getIndex(), ((h)((x0)object0).getValue()));
        }
        this.c = t.to(s, new r(linkedHashMap0));
    }

    public final void returns(JvmPrimitiveType jvmPrimitiveType0) {
        A.checkNotNullParameter(jvmPrimitiveType0, "type");
        String s = jvmPrimitiveType0.getDesc();
        A.checkNotNullExpressionValue(s, "type.desc");
        this.c = t.to(s, null);
    }
}

