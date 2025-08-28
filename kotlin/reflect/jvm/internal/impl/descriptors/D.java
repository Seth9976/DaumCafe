package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class d implements v0 {
    public final v0 b;
    public final m c;
    public final int d;

    public d(v0 v00, m m0, int v) {
        A.checkNotNullParameter(v00, "originalDescriptor");
        A.checkNotNullParameter(m0, "declarationDescriptor");
        super();
        this.b = v00;
        this.c = m0;
        this.d = v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public Object accept(o o0, Object object0) {
        return this.b.accept(o0, object0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public i getAnnotations() {
        return this.b.getAnnotations();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public m getContainingDeclaration() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public T getDefaultType() {
        return this.b.getDefaultType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public int getIndex() {
        return this.b.getIndex() + this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public kotlin.reflect.jvm.internal.impl.name.i getName() {
        return this.b.getName();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public h getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public v0 getOriginal() {
        v0 v00 = this.b.getOriginal();
        A.checkNotNullExpressionValue(v00, "originalDescriptor.original");
        return v00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public o0 getSource() {
        return this.b.getSource();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public E getStorageManager() {
        return this.b.getStorageManager();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public x0 getTypeConstructor() {
        return this.b.getTypeConstructor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public List getUpperBounds() {
        return this.b.getUpperBounds();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public Variance getVariance() {
        return this.b.getVariance();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public boolean isCapturedFromOuterDeclaration() {
        return true;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public boolean isReified() {
        return this.b.isReified();
    }

    @Override
    public String toString() {
        return this.b + "[inner-copy]";
    }
}

