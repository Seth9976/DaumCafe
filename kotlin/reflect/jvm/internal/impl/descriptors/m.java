package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.t;

public final class M extends w0 {
    public final i a;
    public final x8.i b;

    public M(i i0, x8.i i1) {
        A.checkNotNullParameter(i0, "underlyingPropertyName");
        A.checkNotNullParameter(i1, "underlyingType");
        super(null);
        this.a = i0;
        this.b = i1;
    }

    public final i getUnderlyingPropertyName() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.w0
    public List getUnderlyingPropertyNamesToTypes() {
        return f0.listOf(t.to(this.a, this.b));
    }

    public final x8.i getUnderlyingType() {
        return this.b;
    }

    @Override
    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.a + ", underlyingType=" + this.b + ')';
    }
}

