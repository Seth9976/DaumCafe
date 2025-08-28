package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.t;

public final class u {
    public static final u INSTANCE;
    public static final Set a;
    public static final HashMap b;
    public static final HashMap c;
    public static final LinkedHashSet d;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        UnsignedType[] arr_unsignedType = UnsignedType.values();
        ArrayList arrayList0 = new ArrayList(arr_unsignedType.length);
        for(int v1 = 0; v1 < arr_unsignedType.length; ++v1) {
            arrayList0.add(arr_unsignedType[v1].getTypeName());
        }
        u.a = s0.toSet(arrayList0);
        UnsignedArrayType[] arr_unsignedArrayType = UnsignedArrayType.values();
        ArrayList arrayList1 = new ArrayList(arr_unsignedArrayType.length);
        for(int v2 = 0; v2 < arr_unsignedArrayType.length; ++v2) {
            arrayList1.add(arr_unsignedArrayType[v2].getTypeName());
        }
        s0.toSet(arrayList1);
        u.b = new HashMap();
        u.c = new HashMap();
        i i0 = i.identifier("ubyteArrayOf");
        Pair pair0 = t.to(UnsignedArrayType.UBYTEARRAY, i0);
        i i1 = i.identifier("ushortArrayOf");
        Pair pair1 = t.to(UnsignedArrayType.USHORTARRAY, i1);
        i i2 = i.identifier("uintArrayOf");
        Pair pair2 = t.to(UnsignedArrayType.UINTARRAY, i2);
        i i3 = i.identifier("ulongArrayOf");
        G0.hashMapOf(new Pair[]{pair0, pair1, pair2, t.to(UnsignedArrayType.ULONGARRAY, i3)});
        UnsignedType[] arr_unsignedType1 = UnsignedType.values();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(int v3 = 0; v3 < arr_unsignedType1.length; ++v3) {
            linkedHashSet0.add(arr_unsignedType1[v3].getArrayClassId().getShortClassName());
        }
        u.d = linkedHashSet0;
        UnsignedType[] arr_unsignedType2 = UnsignedType.values();
        for(int v = 0; v < arr_unsignedType2.length; ++v) {
            UnsignedType unsignedType0 = arr_unsignedType2[v];
            u.b.put(unsignedType0.getArrayClassId(), unsignedType0.getClassId());
            u.c.put(unsignedType0.getClassId(), unsignedType0.getArrayClassId());
        }
    }

    public final c getUnsignedClassIdByArrayClassId(c c0) {
        A.checkNotNullParameter(c0, "arrayClassId");
        return (c)u.b.get(c0);
    }

    public final boolean isShortNameOfUnsignedArray(i i0) {
        A.checkNotNullParameter(i0, "name");
        return u.d.contains(i0);
    }

    public final boolean isUnsignedClass(m m0) {
        A.checkNotNullParameter(m0, "descriptor");
        m m1 = m0.getContainingDeclaration();
        if(m1 instanceof Z && A.areEqual(((Q)(((Z)m1))).getFqName(), s.BUILT_INS_PACKAGE_FQ_NAME)) {
            i i0 = m0.getName();
            return u.a.contains(i0);
        }
        return false;
    }

    public static final boolean isUnsignedType(L l0) {
        A.checkNotNullParameter(l0, "type");
        if(R0.noExpectedType(l0)) {
            return false;
        }
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        return h0 == null ? false : u.INSTANCE.isUnsignedClass(h0);
    }
}

