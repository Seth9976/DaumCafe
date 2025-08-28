package kotlinx.serialization.internal;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.p;
import kotlinx.serialization.descriptors.q;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;

public final class z0 implements r {
    public final String a;
    public final p b;

    public z0(String s, p p0) {
        A.checkNotNullParameter(s, "serialName");
        A.checkNotNullParameter(p0, "kind");
        super();
        this.a = s;
        this.b = p0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof z0 ? A.areEqual(this.getSerialName(), ((z0)object0).getSerialName()) && A.areEqual(this.getKind(), ((z0)object0).getKind()) : false;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return q.getAnnotations(this);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return 0;
    }

    public p getKind() {
        return this.b;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return this.getKind();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.getKind().hashCode() * 0x1F + this.getSerialName().hashCode();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isInline() {
        return false;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isNullable() {
        return false;
    }

    @Override
    public String toString() {
        return "PrimitiveDescriptor(" + this.getSerialName() + ')';
    }
}

