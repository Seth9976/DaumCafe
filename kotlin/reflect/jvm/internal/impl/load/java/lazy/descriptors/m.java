package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.List;
import kotlin.jvm.internal.A;

public final class m {
    public final List a;
    public final boolean b;

    public m(List list0, boolean z) {
        A.checkNotNullParameter(list0, "descriptors");
        super();
        this.a = list0;
        this.b = z;
    }

    public final List getDescriptors() {
        return this.a;
    }

    public final boolean getHasSynthesizedNames() {
        return this.b;
    }
}

