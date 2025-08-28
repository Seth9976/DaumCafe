package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.a;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;
import kotlin.t;

public final class JavaRetentionAnnotationDescriptor extends JavaAnnotationDescriptor {
    public final y g;
    public static final z[] h;

    static {
        JavaRetentionAnnotationDescriptor.h = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JavaRetentionAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public JavaRetentionAnnotationDescriptor(a a0, g g0) {
        A.checkNotNullParameter(a0, "annotation");
        A.checkNotNullParameter(g0, "c");
        super(g0, a0, r.retention);
        this.g = ((v)g0.getStorageManager()).createLazyValue(new U7.a() {
            {
                JavaRetentionAnnotationDescriptor.this = javaRetentionAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                kotlin.reflect.jvm.internal.impl.resolve.constants.g g0 = JavaAnnotationTargetMapper.INSTANCE.mapJavaRetentionArgument$descriptors_jvm(JavaRetentionAnnotationDescriptor.this.d);
                Map map0 = g0 == null ? null : F0.mapOf(t.to(d.INSTANCE.getRETENTION_ANNOTATION_VALUE$descriptors_jvm(), g0));
                return map0 == null ? G0.emptyMap() : map0;
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor
    public Map getAllValueArguments() {
        return (Map)D.getValue(this.g, this, JavaRetentionAnnotationDescriptor.h[0]);
    }
}

