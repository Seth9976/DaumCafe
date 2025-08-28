package kotlinx.serialization.modules;

import U7.l;
import java.util.List;
import kotlin.jvm.internal.A;

public final class b extends c {
    public final l a;

    public b(l l0) {
        A.checkNotNullParameter(l0, "provider");
        super(null);
        this.a = l0;
    }

    public final l getProvider() {
        return this.a;
    }

    @Override  // kotlinx.serialization.modules.c
    public kotlinx.serialization.b invoke(List list0) {
        A.checkNotNullParameter(list0, "typeArgumentsSerializers");
        return (kotlinx.serialization.b)this.a.invoke(list0);
    }
}

