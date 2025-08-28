package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.b0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class r implements h {
    public final a0 a;

    public r(a0 a00) {
        A.checkNotNullParameter(a00, "packageFragmentProvider");
        super();
        this.a = a00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.h
    public g findClassData(c c0) {
        A.checkNotNullParameter(c0, "classId");
        d d0 = c0.getPackageFqName();
        A.checkNotNullExpressionValue(d0, "classId.packageFqName");
        for(Object object0: b0.packageFragments(this.a, d0)) {
            Z z0 = (Z)object0;
            if(z0 instanceof s) {
                g g0 = ((s)z0).getClassDataFinder().findClassData(c0);
                if(g0 != null) {
                    return g0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }
}

