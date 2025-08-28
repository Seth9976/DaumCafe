package f8;

import g8.b;
import g8.c;
import g8.d;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.name.i;

public abstract class a {
    public static final void record(d d0, b b0, Z z0, i i0) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(b0, "from");
        A.checkNotNullParameter(z0, "scopeOwner");
        A.checkNotNullParameter(i0, "name");
        String s = ((Q)z0).getFqName().asString();
        A.checkNotNullExpressionValue(s, "scopeOwner.fqName.asString()");
        String s1 = i0.asString();
        A.checkNotNullExpressionValue(s1, "name.asString()");
        a.recordPackageLookup(d0, b0, s, s1);
    }

    public static final void record(d d0, b b0, f f0, i i0) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(b0, "from");
        A.checkNotNullParameter(f0, "scopeOwner");
        A.checkNotNullParameter(i0, "name");
        if(d0 == c.INSTANCE) {
            return;
        }
        b0.getLocation();
    }

    public static final void recordPackageLookup(d d0, b b0, String s, String s1) {
        A.checkNotNullParameter(d0, "<this>");
        A.checkNotNullParameter(b0, "from");
        A.checkNotNullParameter(s, "packageFqName");
        A.checkNotNullParameter(s1, "name");
        if(d0 == c.INSTANCE) {
            return;
        }
        b0.getLocation();
    }
}

