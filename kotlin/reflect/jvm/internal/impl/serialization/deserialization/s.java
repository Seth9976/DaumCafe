package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.storage.E;

public abstract class s extends Q {
    public s(d d0, E e0, U u0) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "module");
        super(u0, d0);
    }

    public abstract h getClassDataFinder();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.Q
    public abstract o getMemberScope();

    public boolean hasTopLevelClass(i i0) {
        A.checkNotNullParameter(i0, "name");
        o o0 = this.getMemberScope();
        return o0 instanceof kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i && ((kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i)o0).getClassNames$deserialization().contains(i0);
    }

    public abstract void initialize(n arg1);
}

