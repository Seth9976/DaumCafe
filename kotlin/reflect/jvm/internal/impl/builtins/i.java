package kotlin.reflect.jvm.internal.impl.builtins;

import U7.a;
import java.util.Arrays;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;

public final class i implements a {
    public final n b;

    public i(n n0) {
        super();
        this.b = n0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public Collection invoke() {
        return Arrays.asList(new d0[]{this.b.getBuiltInsModule().getPackage(s.BUILT_INS_PACKAGE_FQ_NAME), this.b.getBuiltInsModule().getPackage(s.COLLECTIONS_PACKAGE_FQ_NAME), this.b.getBuiltInsModule().getPackage(s.RANGES_PACKAGE_FQ_NAME), this.b.getBuiltInsModule().getPackage(s.ANNOTATION_PACKAGE_FQ_NAME)});
    }
}

