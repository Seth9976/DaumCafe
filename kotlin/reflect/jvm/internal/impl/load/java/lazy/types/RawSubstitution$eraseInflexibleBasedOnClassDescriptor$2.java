package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

final class RawSubstitution.eraseInflexibleBasedOnClassDescriptor.2 extends Lambda implements l {
    final a $attr;
    final f $declaration;
    final T $type;

    public RawSubstitution.eraseInflexibleBasedOnClassDescriptor.2(f f0, h h0, T t0, a a0) {
        this.$declaration = f0;
        h.this = h0;
        this.$type = t0;
        this.$attr = a0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k)object0));
    }

    public final T invoke(k k0) {
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        f f0 = this.$declaration == null ? null : this.$declaration;
        if(f0 != null) {
            c c0 = DescriptorUtilsKt.getClassId(f0);
            if(c0 != null) {
                f f1 = k0.findClassAcrossModuleDependencies(c0);
                if(f1 == null) {
                    return null;
                }
                return A.areEqual(f1, this.$declaration) ? null : ((T)h.access$eraseInflexibleBasedOnClassDescriptor(h.this, this.$type, f1, this.$attr).getFirst());
            }
        }
        return null;
    }
}

