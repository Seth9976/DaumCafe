package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;

public final class z0 {
    public z0(s s0) {
        super();
    }

    public final K0 create(L l0) {
        A.checkNotNullParameter(l0, "kotlinType");
        return this.create(l0.getConstructor(), l0.getArguments());
    }

    public final K0 create(x0 x00, List list0) {
        A.checkNotNullParameter(x00, "typeConstructor");
        A.checkNotNullParameter(list0, "arguments");
        List list1 = x00.getParameters();
        A.checkNotNullExpressionValue(list1, "typeConstructor.parameters");
        v0 v00 = (v0)s0.lastOrNull(list1);
        if(v00 != null && v00.isCapturedFromOuterDeclaration()) {
            List list2 = x00.getParameters();
            A.checkNotNullExpressionValue(list2, "typeConstructor.parameters");
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
            for(Object object0: list2) {
                arrayList0.add(((v0)object0).getTypeConstructor());
            }
            return z0.createByConstructorsMap$default(this, G0.toMap(s0.zip(arrayList0, list0)), false, 2, null);
        }
        return new J(list1, list0);
    }

    public final A0 createByConstructorsMap(Map map0) {
        A.checkNotNullParameter(map0, "map");
        return z0.createByConstructorsMap$default(this, map0, false, 2, null);
    }

    public final A0 createByConstructorsMap(Map map0, boolean z) {
        A.checkNotNullParameter(map0, "map");
        return new y0(map0, z);
    }

    public static A0 createByConstructorsMap$default(z0 z00, Map map0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return z00.createByConstructorsMap(map0, z);
    }
}

