package kotlinx.serialization.json;

import U7.a;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.descriptors.q;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;

public final class p implements r {
    public final l a;

    public p(a a0) {
        super();
        this.a = n.lazy(a0);
    }

    public final r a() {
        return (r)this.a.getValue();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return q.getAnnotations(this);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        return this.a().getElementAnnotations(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        return this.a().getElementDescriptor(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        return this.a().getElementIndex(s);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return this.a().getElementName(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return this.a().getElementsCount();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return this.a().getKind();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return this.a().getSerialName();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        return this.a().isElementOptional(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isInline() {
        return false;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isNullable() {
        return false;
    }
}

