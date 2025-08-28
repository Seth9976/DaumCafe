package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import U7.l;
import i8.a;
import i8.u;
import java.util.Collection;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class y extends r implements u {
    public final d a;

    public y(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        super();
        this.a = d0;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof y && A.areEqual(this.getFqName(), ((y)object0).getFqName());
    }

    @Override  // i8.u
    public a findAnnotation(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return null;
    }

    @Override  // i8.u
    public Collection getAnnotations() {
        return this.getAnnotations();
    }

    public List getAnnotations() {
        return h0.emptyList();
    }

    @Override  // i8.u
    public Collection getClasses(l l0) {
        A.checkNotNullParameter(l0, "nameFilter");
        return h0.emptyList();
    }

    @Override  // i8.u
    public d getFqName() {
        return this.a;
    }

    @Override  // i8.u
    public Collection getSubPackages() {
        return h0.emptyList();
    }

    @Override
    public int hashCode() {
        return this.getFqName().hashCode();
    }

    @Override  // i8.u
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }

    @Override
    public String toString() {
        return y.class.getName() + ": " + this.getFqName();
    }
}

