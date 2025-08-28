package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;

public final class d {
    public static final d INSTANCE;
    public static final LinkedHashSet a;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(PrimitiveType.NUMBER_TYPES, 10));
        for(Object object0: PrimitiveType.NUMBER_TYPES) {
            arrayList0.add(s.getPrimitiveFqName(((PrimitiveType)object0)));
        }
        kotlin.reflect.jvm.internal.impl.name.d d0 = r.string.toSafe();
        A.checkNotNullExpressionValue(d0, "string.toSafe()");
        Collection collection0 = s0.plus(arrayList0, d0);
        kotlin.reflect.jvm.internal.impl.name.d d1 = r._boolean.toSafe();
        A.checkNotNullExpressionValue(d1, "_boolean.toSafe()");
        Collection collection1 = s0.plus(collection0, d1);
        kotlin.reflect.jvm.internal.impl.name.d d2 = r._enum.toSafe();
        A.checkNotNullExpressionValue(d2, "_enum.toSafe()");
        Iterable iterable0 = s0.plus(collection1, d2);
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object1: iterable0) {
            linkedHashSet0.add(c.topLevel(((kotlin.reflect.jvm.internal.impl.name.d)object1)));
        }
        d.a = linkedHashSet0;
    }

    public final Set allClassesWithIntrinsicCompanions() {
        return d.a;
    }

    public final Set getClassIds() {
        return d.a;
    }
}

