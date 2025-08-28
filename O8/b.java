package o8;

import P7.d;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.text.N;

public final class b {
    public static final b INSTANCE;
    public static final String a;
    public static final LinkedHashMap b;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        b.a = s0.joinToString$default(h0.listOf(new Character[]{Character.valueOf('k'), Character.valueOf('o'), Character.valueOf('t'), Character.valueOf('l'), Character.valueOf('i'), Character.valueOf('n')}), "", null, null, 0, null, null, 62, null);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        List list0 = h0.listOf(new String[]{"Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D"});
        int v1 = d.getProgressionLastElement(0, list0.size() - 1, 2);
        if(v1 >= 0) {
            for(int v2 = 0; true; v2 += 2) {
                linkedHashMap0.put(b.a + '/' + ((String)list0.get(v2)), list0.get(v2 + 1));
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append(b.a);
                stringBuilder0.append('/');
                String s = j0.r(stringBuilder0, ((String)list0.get(v2)), "Array");
                linkedHashMap0.put(s, "[" + ((String)list0.get(v2 + 1)));
                if(v2 == v1) {
                    break;
                }
            }
        }
        linkedHashMap0.put(b.a + "/Unit", "V");
        b.a(linkedHashMap0, "Any", "java/lang/Object");
        b.a(linkedHashMap0, "Nothing", "java/lang/Void");
        b.a(linkedHashMap0, "Annotation", "java/lang/annotation/Annotation");
        for(Object object0: h0.listOf(new String[]{"String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum"})) {
            b.a(linkedHashMap0, ((String)object0), "java/lang/" + ((String)object0));
        }
        for(Object object1: h0.listOf(new String[]{"Iterator", "Collection", "List", "Set", "Map", "ListIterator"})) {
            b.a(linkedHashMap0, a.D("collections/", ((String)object1)), "java/util/" + ((String)object1));
            b.a(linkedHashMap0, "collections/Mutable" + ((String)object1), "java/util/" + ((String)object1));
        }
        b.a(linkedHashMap0, "collections/Iterable", "java/lang/Iterable");
        b.a(linkedHashMap0, "collections/MutableIterable", "java/lang/Iterable");
        b.a(linkedHashMap0, "collections/Map.Entry", "java/util/Map$Entry");
        b.a(linkedHashMap0, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for(int v = 0; v < 23; ++v) {
            b.a(linkedHashMap0, "Function" + v, b.a + "/jvm/functions/Function" + v);
            b.a(linkedHashMap0, "reflect/KFunction" + v, b.a + "/reflect/KFunction");
        }
        for(Object object2: h0.listOf(new String[]{"Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum"})) {
            b.a(linkedHashMap0, a.p(((String)object2), ".Companion"), a.t(new StringBuilder(), b.a, "/jvm/internal/", ((String)object2), "CompanionObject"));
        }
        b.b = linkedHashMap0;
    }

    public static final void a(LinkedHashMap linkedHashMap0, String s, String s1) {
        linkedHashMap0.put(b.a + '/' + s, "L" + s1 + ';');
    }

    public static final String mapClass(String s) {
        A.checkNotNullParameter(s, "classId");
        String s1 = (String)b.b.get(s);
        return s1 == null ? j0.q(new StringBuilder("L"), N.replace$default(s, '.', '$', false, 4, null), ';') : s1;
    }
}

