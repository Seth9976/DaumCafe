package kotlin.reflect.jvm.internal.impl.load.java.components;

import e8.o;
import i8.a;
import i8.b;
import java.util.Collection;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.z;

public class JavaAnnotationDescriptor implements d, h {
    public final kotlin.reflect.jvm.internal.impl.name.d a;
    public final o0 b;
    public final y c;
    public final b d;
    public final boolean e;
    public static final z[] f;

    static {
        JavaAnnotationDescriptor.f = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};
    }

    public JavaAnnotationDescriptor(g g0, a a0, kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(g0, "c");
        b b0;
        o0 o00;
        A.checkNotNullParameter(d0, "fqName");
        super();
        this.a = d0;
        if(a0 == null) {
            o00 = o0.NO_SOURCE;
            A.checkNotNullExpressionValue(o00, "NO_SOURCE");
        }
        else {
            o00 = ((o)g0.getComponents().getSourceElementFactory()).source(a0);
            if(o00 == null) {
                o00 = o0.NO_SOURCE;
                A.checkNotNullExpressionValue(o00, "NO_SOURCE");
            }
        }
        this.b = o00;
        this.c = ((v)g0.getStorageManager()).createLazyValue(new U7.a(this) {
            final g $c;

            {
                this.$c = g0;
                JavaAnnotationDescriptor.this = javaAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final T invoke() {
                T t0 = this.$c.getModule().getBuiltIns().getBuiltInClassByFqName(JavaAnnotationDescriptor.this.getFqName()).getDefaultType();
                A.checkNotNullExpressionValue(t0, "c.module.builtIns.getBui…qName(fqName).defaultType");
                return t0;
            }
        });
        if(a0 == null) {
            b0 = null;
        }
        else {
            Collection collection0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0).getArguments();
            b0 = collection0 == null ? null : ((b)s0.firstOrNull(collection0));
        }
        this.d = b0;
        this.e = a0 != null && ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0).isIdeExternalAnnotation();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public Map getAllValueArguments() {
        return G0.emptyMap();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public kotlin.reflect.jvm.internal.impl.name.d getFqName() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public o0 getSource() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d, kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public L getType() {
        return this.getType();
    }

    public T getType() {
        return (T)D.getValue(this.c, this, JavaAnnotationDescriptor.f[0]);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.h
    public boolean isIdeExternalAnnotation() {
        return this.e;
    }
}

