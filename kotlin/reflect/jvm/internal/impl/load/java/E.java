package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.t;

public final class e {
    public static final e INSTANCE;
    public static final Map a;
    public static final LinkedHashMap b;
    public static final Set c;
    public static final Set d;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        Map map0 = G0.mapOf(new Pair[]{t.to(f.access$childSafe(r._enum, "name"), i.identifier("name")), t.to(f.access$childSafe(r._enum, "ordinal"), i.identifier("ordinal")), t.to(f.access$child(r.collection, "size"), i.identifier("size")), t.to(f.access$child(r.map, "size"), i.identifier("size")), t.to(f.access$childSafe(r.charSequence, "length"), i.identifier("length")), t.to(f.access$child(r.map, "keys"), i.identifier("keySet")), t.to(f.access$child(r.map, "values"), i.identifier("values")), t.to(f.access$child(r.map, "entries"), i.identifier("entrySet"))});
        e.a = map0;
        Iterable iterable0 = map0.entrySet();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(new Pair(((d)((Map.Entry)object0).getKey()).shortName(), ((Map.Entry)object0).getValue()));
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object1: arrayList0) {
            i i0 = (i)((Pair)object1).getSecond();
            Object object2 = linkedHashMap0.get(i0);
            if(object2 == null) {
                object2 = new ArrayList();
                linkedHashMap0.put(i0, object2);
            }
            ((List)object2).add(((i)((Pair)object1).getFirst()));
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(linkedHashMap0.size()));
        for(Object object3: linkedHashMap0.entrySet()) {
            linkedHashMap1.put(((Map.Entry)object3).getKey(), s0.distinct(((Iterable)((Map.Entry)object3).getValue())));
        }
        e.b = linkedHashMap1;
        Set set0 = e.a.keySet();
        e.c = set0;
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(set0, 10));
        for(Object object4: set0) {
            arrayList1.add(((d)object4).shortName());
        }
        e.d = s0.toSet(arrayList1);
    }

    public final Map getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP() {
        return e.a;
    }

    public final List getPropertyNameCandidatesBySpecialGetterName(i i0) {
        A.checkNotNullParameter(i0, "name1");
        List list0 = (List)e.b.get(i0);
        return list0 == null ? h0.emptyList() : list0;
    }

    public final Set getSPECIAL_FQ_NAMES() {
        return e.c;
    }

    public final Set getSPECIAL_SHORT_NAMES() {
        return e.d;
    }
}

