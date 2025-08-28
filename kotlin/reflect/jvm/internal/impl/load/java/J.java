package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.l;
import kotlin.t;

public final class j {
    public static final j INSTANCE;
    public static final LinkedHashMap a;
    public static final Map b;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        j.a = linkedHashMap0;
        j.b(l.INSTANCE.getMutableList(), j.a(new String[]{"java.util.ArrayList", "java.util.LinkedList"}));
        j.b(l.INSTANCE.getMutableSet(), j.a(new String[]{"java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"}));
        j.b(l.INSTANCE.getMutableMap(), j.a(new String[]{"java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"}));
        c c0 = c.topLevel(new d("java.util.function.Function"));
        A.checkNotNullExpressionValue(c0, "topLevel(FqName(\"java.util.function.Function\"))");
        j.b(c0, j.a(new String[]{"java.util.function.UnaryOperator"}));
        c c1 = c.topLevel(new d("java.util.function.BiFunction"));
        A.checkNotNullExpressionValue(c1, "topLevel(FqName(\"java.util.function.BiFunction\"))");
        j.b(c1, j.a(new String[]{"java.util.function.BinaryOperator"}));
        ArrayList arrayList0 = new ArrayList(linkedHashMap0.size());
        for(Object object0: linkedHashMap0.entrySet()) {
            c c2 = (c)((Map.Entry)object0).getKey();
            c c3 = (c)((Map.Entry)object0).getValue();
            arrayList0.add(t.to(c2.asSingleFqName(), c3.asSingleFqName()));
        }
        j.b = G0.toMap(arrayList0);
    }

    public static ArrayList a(String[] arr_s) {
        ArrayList arrayList0 = new ArrayList(arr_s.length);
        for(int v = 0; v < arr_s.length; ++v) {
            arrayList0.add(c.topLevel(new d(arr_s[v])));
        }
        return arrayList0;
    }

    public static void b(c c0, ArrayList arrayList0) {
        for(Object object0: arrayList0) {
            c c1 = (c)object0;
            j.a.put(object0, c0);
        }
    }

    public final d getPurelyImplementedInterface(d d0) {
        A.checkNotNullParameter(d0, "classFqName");
        return (d)j.b.get(d0);
    }
}

