package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.PackageFragment;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class b {
    public b(s s0) {
        super();
    }

    public final c create(d d0, E e0, U u0, InputStream inputStream0, boolean z) {
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(inputStream0, "inputStream");
        Pair pair0 = l8.d.readBuiltinsPackageFragment(inputStream0);
        Object object0 = pair0.component1();
        Object object1 = pair0.component2();
        if(((ProtoBuf.PackageFragment)object0) == null) {
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + l8.b.INSTANCE + ", actual " + ((l8.b)object1) + ". Please update Kotlin");
        }
        return new c(d0, e0, u0, ((ProtoBuf.PackageFragment)object0), ((l8.b)object1), z, null);
    }
}

