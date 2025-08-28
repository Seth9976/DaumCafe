package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

final class LazyJavaStaticClassScope.computeNonDeclaredProperties.propertiesFromSupertypes.1 extends Lambda implements l {
    final i $name;

    public LazyJavaStaticClassScope.computeNonDeclaredProperties.propertiesFromSupertypes.1(i i0) {
        this.$name = i0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((o)object0));
    }

    public final Collection invoke(o o0) {
        A.checkNotNullParameter(o0, "it");
        return o0.getContributedVariables(this.$name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
    }
}

