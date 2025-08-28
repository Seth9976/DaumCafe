package kotlinx.serialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public final class c implements r {
    public final r a;
    public final String b;
    public final d kClass;

    public c(r r0, d d0) {
        A.checkNotNullParameter(r0, "original");
        A.checkNotNullParameter(d0, "kClass");
        super();
        this.a = r0;
        this.kClass = d0;
        this.b = r0.getSerialName() + '<' + d0.getSimpleName() + '>';
    }

    // 去混淆评级： 低(25)
    @Override
    public boolean equals(Object object0) {
        c c0 = object0 instanceof c ? ((c)object0) : null;
        return c0 == null ? false : A.areEqual(this.a, c0.a) && A.areEqual(c0.kClass, this.kClass);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        return this.a.getElementAnnotations(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        return this.a.getElementDescriptor(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        return this.a.getElementIndex(s);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        return this.a.getElementName(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return this.a.getElementsCount();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return this.a.getKind();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.getSerialName().hashCode() + this.kClass.hashCode() * 0x1F;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        return this.a.isElementOptional(v);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isInline() {
        return this.a.isInline();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isNullable() {
        return this.a.isNullable();
    }

    @Override
    public String toString() {
        return "ContextDescriptor(kClass: " + this.kClass + ", original: " + this.a + ')';
    }
}

