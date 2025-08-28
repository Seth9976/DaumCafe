package kotlinx.serialization.modules;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;

public final class a extends c {
    public final b a;

    public a(b b0) {
        A.checkNotNullParameter(b0, "serializer");
        super(null);
        this.a = b0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof a && A.areEqual(((a)object0).a, this.a);
    }

    public final b getSerializer() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // kotlinx.serialization.modules.c
    public b invoke(List list0) {
        A.checkNotNullParameter(list0, "typeArgumentsSerializers");
        return this.a;
    }
}

