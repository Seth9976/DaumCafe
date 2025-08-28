package kotlin.reflect.jvm.internal.impl.load.java;

import Z7.B;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.collections.U0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.t;

public class N {
    public static final M Companion;
    public static final ArrayList a;
    public static final ArrayList b;
    public static final Map c;
    public static final LinkedHashMap d;
    public static final Set e;
    public static final Set f;
    public static final L g;
    public static final Map h;
    public static final LinkedHashMap i;
    public static final ArrayList j;
    public static final LinkedHashMap k;

    static {
        N.Companion = new M(null);
        Iterable iterable0 = T0.setOf(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            String s = JvmPrimitiveType.BOOLEAN.getDesc();
            A.checkNotNullExpressionValue(s, "BOOLEAN.desc");
            arrayList0.add(M.access$method(N.Companion, "java/util/Collection", ((String)object0), "Ljava/util/Collection;", s));
        }
        N.a = arrayList0;
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(((L)object1).getSignature());
        }
        N.b = arrayList1;
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(N.a, 10));
        for(Object object2: N.a) {
            arrayList2.add(((L)object2).getName().asString());
        }
        String s1 = SignatureBuildingComponents.INSTANCE.javaUtil("Collection");
        String s2 = JvmPrimitiveType.BOOLEAN.getDesc();
        A.checkNotNullExpressionValue(s2, "BOOLEAN.desc");
        Pair pair0 = t.to(M.access$method(N.Companion, s1, "contains", "Ljava/lang/Object;", s2), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
        String s3 = SignatureBuildingComponents.INSTANCE.javaUtil("Collection");
        String s4 = JvmPrimitiveType.BOOLEAN.getDesc();
        A.checkNotNullExpressionValue(s4, "BOOLEAN.desc");
        Pair pair1 = t.to(M.access$method(N.Companion, s3, "remove", "Ljava/lang/Object;", s4), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
        String s5 = SignatureBuildingComponents.INSTANCE.javaUtil("Map");
        String s6 = JvmPrimitiveType.BOOLEAN.getDesc();
        A.checkNotNullExpressionValue(s6, "BOOLEAN.desc");
        Pair pair2 = t.to(M.access$method(N.Companion, s5, "containsKey", "Ljava/lang/Object;", s6), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
        String s7 = SignatureBuildingComponents.INSTANCE.javaUtil("Map");
        String s8 = JvmPrimitiveType.BOOLEAN.getDesc();
        A.checkNotNullExpressionValue(s8, "BOOLEAN.desc");
        Pair pair3 = t.to(M.access$method(N.Companion, s7, "containsValue", "Ljava/lang/Object;", s8), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
        String s9 = SignatureBuildingComponents.INSTANCE.javaUtil("Map");
        String s10 = JvmPrimitiveType.BOOLEAN.getDesc();
        A.checkNotNullExpressionValue(s10, "BOOLEAN.desc");
        Pair pair4 = t.to(M.access$method(N.Companion, s9, "remove", "Ljava/lang/Object;Ljava/lang/Object;", s10), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
        String s11 = SignatureBuildingComponents.INSTANCE.javaUtil("Map");
        Pair pair5 = t.to(M.access$method(N.Companion, s11, "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
        String s12 = SignatureBuildingComponents.INSTANCE.javaUtil("Map");
        Pair pair6 = t.to(M.access$method(N.Companion, s12, "get", "Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.NULL);
        String s13 = SignatureBuildingComponents.INSTANCE.javaUtil("Map");
        Pair pair7 = t.to(M.access$method(N.Companion, s13, "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.NULL);
        String s14 = SignatureBuildingComponents.INSTANCE.javaUtil("List");
        String s15 = JvmPrimitiveType.INT.getDesc();
        A.checkNotNullExpressionValue(s15, "INT.desc");
        Pair pair8 = t.to(M.access$method(N.Companion, s14, "indexOf", "Ljava/lang/Object;", s15), SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX);
        String s16 = SignatureBuildingComponents.INSTANCE.javaUtil("List");
        String s17 = JvmPrimitiveType.INT.getDesc();
        A.checkNotNullExpressionValue(s17, "INT.desc");
        Map map0 = G0.mapOf(new Pair[]{pair0, pair1, pair2, pair3, pair4, pair5, pair6, pair7, pair8, t.to(M.access$method(N.Companion, s16, "lastIndexOf", "Ljava/lang/Object;", s17), SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX)});
        N.c = map0;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(F0.mapCapacity(map0.size()));
        for(Object object3: map0.entrySet()) {
            linkedHashMap0.put(((L)((Map.Entry)object3).getKey()).getSignature(), ((Map.Entry)object3).getValue());
        }
        N.d = linkedHashMap0;
        Iterable iterable1 = U0.plus(N.c.keySet(), N.a);
        ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
        for(Object object4: iterable1) {
            arrayList3.add(((L)object4).getName());
        }
        N.e = s0.toSet(arrayList3);
        ArrayList arrayList4 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
        for(Object object5: iterable1) {
            arrayList4.add(((L)object5).getSignature());
        }
        N.f = s0.toSet(arrayList4);
        String s18 = JvmPrimitiveType.INT.getDesc();
        A.checkNotNullExpressionValue(s18, "INT.desc");
        L l0 = M.access$method(N.Companion, "java/util/List", "removeAt", s18, "Ljava/lang/Object;");
        N.g = l0;
        String s19 = SignatureBuildingComponents.INSTANCE.javaLang("Number");
        String s20 = JvmPrimitiveType.BYTE.getDesc();
        A.checkNotNullExpressionValue(s20, "BYTE.desc");
        Pair pair9 = t.to(M.access$method(N.Companion, s19, "toByte", "", s20), i.identifier("byteValue"));
        String s21 = SignatureBuildingComponents.INSTANCE.javaLang("Number");
        String s22 = JvmPrimitiveType.SHORT.getDesc();
        A.checkNotNullExpressionValue(s22, "SHORT.desc");
        Pair pair10 = t.to(M.access$method(N.Companion, s21, "toShort", "", s22), i.identifier("shortValue"));
        String s23 = SignatureBuildingComponents.INSTANCE.javaLang("Number");
        String s24 = JvmPrimitiveType.INT.getDesc();
        A.checkNotNullExpressionValue(s24, "INT.desc");
        Pair pair11 = t.to(M.access$method(N.Companion, s23, "toInt", "", s24), i.identifier("intValue"));
        String s25 = SignatureBuildingComponents.INSTANCE.javaLang("Number");
        String s26 = JvmPrimitiveType.LONG.getDesc();
        A.checkNotNullExpressionValue(s26, "LONG.desc");
        Pair pair12 = t.to(M.access$method(N.Companion, s25, "toLong", "", s26), i.identifier("longValue"));
        String s27 = SignatureBuildingComponents.INSTANCE.javaLang("Number");
        String s28 = JvmPrimitiveType.FLOAT.getDesc();
        A.checkNotNullExpressionValue(s28, "FLOAT.desc");
        Pair pair13 = t.to(M.access$method(N.Companion, s27, "toFloat", "", s28), i.identifier("floatValue"));
        String s29 = SignatureBuildingComponents.INSTANCE.javaLang("Number");
        String s30 = JvmPrimitiveType.DOUBLE.getDesc();
        A.checkNotNullExpressionValue(s30, "DOUBLE.desc");
        Pair pair14 = t.to(M.access$method(N.Companion, s29, "toDouble", "", s30), i.identifier("doubleValue"));
        Pair pair15 = t.to(l0, i.identifier("remove"));
        String s31 = SignatureBuildingComponents.INSTANCE.javaLang("CharSequence");
        String s32 = JvmPrimitiveType.INT.getDesc();
        A.checkNotNullExpressionValue(s32, "INT.desc");
        String s33 = JvmPrimitiveType.CHAR.getDesc();
        A.checkNotNullExpressionValue(s33, "CHAR.desc");
        Map map1 = G0.mapOf(new Pair[]{pair9, pair10, pair11, pair12, pair13, pair14, pair15, t.to(M.access$method(N.Companion, s31, "get", s32, s33), i.identifier("charAt"))});
        N.h = map1;
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(F0.mapCapacity(map1.size()));
        for(Object object6: map1.entrySet()) {
            linkedHashMap1.put(((L)((Map.Entry)object6).getKey()).getSignature(), ((Map.Entry)object6).getValue());
        }
        N.i = linkedHashMap1;
        Iterable iterable2 = N.h.keySet();
        ArrayList arrayList5 = new ArrayList(i0.collectionSizeOrDefault(iterable2, 10));
        for(Object object7: iterable2) {
            arrayList5.add(((L)object7).getName());
        }
        N.j = arrayList5;
        Iterable iterable3 = N.h.entrySet();
        ArrayList arrayList6 = new ArrayList(i0.collectionSizeOrDefault(iterable3, 10));
        for(Object object8: iterable3) {
            arrayList6.add(new Pair(((L)((Map.Entry)object8).getKey()).getName(), ((Map.Entry)object8).getValue()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(arrayList6, 10)), 16));
        for(Object object9: arrayList6) {
            linkedHashMap2.put(((i)((Pair)object9).getSecond()), ((i)((Pair)object9).getFirst()));
        }
        N.k = linkedHashMap2;
    }

    public N() {
        super();
    }
}

