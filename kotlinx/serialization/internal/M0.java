package kotlinx.serialization.internal;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.D;
import kotlinx.serialization.descriptors.q;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.descriptors.z;

public final class m0 implements r {
    public static final m0 INSTANCE;
    public static final D a;
    public static final String b;

    static {
        m0.INSTANCE = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
        m0.a = D.INSTANCE;
        m0.b = "kotlin.Nothing";
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getAnnotations() {
        return q.getAnnotations(this);
    }

    @Override  // kotlinx.serialization.descriptors.r
    public List getElementAnnotations(int v) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public r getElementDescriptor(int v) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementIndex(String s) {
        A.checkNotNullParameter(s, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getElementName(int v) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override  // kotlinx.serialization.descriptors.r
    public int getElementsCount() {
        return 0;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public z getKind() {
        return m0.a;
    }

    @Override  // kotlinx.serialization.descriptors.r
    public String getSerialName() {
        return m0.b;
    }

    @Override
    public int hashCode() {
        return this.getKind().hashCode() * 0x1F + this.getSerialName().hashCode();
    }

    @Override  // kotlinx.serialization.descriptors.r
    public boolean isElementOptional(int v) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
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
        return "NothingSerialDescriptor";
    }
}

