package kotlin.reflect.jvm.internal.impl.builtins;

import U7.l;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class k implements l {
    public final n b;

    public k(n n0) {
        super();
        this.b = n0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }

    public f invoke(i i0) {
        h h0 = this.b.getBuiltInsPackageScope().getContributedClassifier(i0, NoLookupLocation.FROM_BUILTINS);
        if(h0 == null) {
            throw new AssertionError("Built-in class " + s.BUILT_INS_PACKAGE_FQ_NAME.child(i0) + " is not found");
        }
        if(!(h0 instanceof f)) {
            throw new AssertionError("Must be a class descriptor " + i0 + ", but was " + h0);
        }
        return (f)h0;
    }
}

