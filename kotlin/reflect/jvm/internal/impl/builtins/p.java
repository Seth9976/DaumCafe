package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.z;
import y8.a;

public final class p {
    public final int a;

    public p(int v) {
        super();
        this.a = v;
    }

    public final f getValue(ReflectionTypes reflectionTypes0, z z0) {
        A.checkNotNullParameter(reflectionTypes0, "types");
        A.checkNotNullParameter(z0, "property");
        return ReflectionTypes.access$find(reflectionTypes0, a.capitalizeAsciiOnly(z0.getName()), this.a);
    }
}

