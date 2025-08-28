package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import kotlin.collections.S0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;

public abstract class b {
    public static final a toAttributes(TypeUsage typeUsage0, boolean z, boolean z1, v0 v00) {
        A.checkNotNullParameter(typeUsage0, "<this>");
        return v00 == null ? new a(typeUsage0, null, z1, z, null, null, 34, null) : new a(typeUsage0, null, z1, z, S0.setOf(v00), null, 34, null);
    }

    public static a toAttributes$default(TypeUsage typeUsage0, boolean z, boolean z1, v0 v00, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        if((v & 4) != 0) {
            v00 = null;
        }
        return b.toAttributes(typeUsage0, z, z1, v00);
    }
}

