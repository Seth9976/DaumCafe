package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import U7.a;
import i8.j;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.x0;

final class JavaTypeResolver.computeRawTypeArguments.1.erasedUpperBound.1 extends Lambda implements a {
    final kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a $attr;
    final x0 $constructor;
    final j $javaType;
    final v0 $parameter;

    public JavaTypeResolver.computeRawTypeArguments.1.erasedUpperBound.1(c c0, v0 v00, kotlin.reflect.jvm.internal.impl.load.java.lazy.types.a a0, x0 x00, j j0) {
        c.this = c0;
        this.$parameter = v00;
        this.$attr = a0;
        this.$constructor = x00;
        this.$javaType = j0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final L invoke() {
        TypeParameterUpperBoundEraser typeParameterUpperBoundEraser0 = c.access$getTypeParameterUpperBoundEraser$p(c.this);
        h h0 = this.$constructor.getDeclarationDescriptor();
        return h0 == null ? typeParameterUpperBoundEraser0.getErasedUpperBound(this.$parameter, this.$attr.withDefaultType(null).markIsRaw(((p)this.$javaType).isRaw())) : typeParameterUpperBoundEraser0.getErasedUpperBound(this.$parameter, this.$attr.withDefaultType(h0.getDefaultType()).markIsRaw(((p)this.$javaType).isRaw()));
    }
}

