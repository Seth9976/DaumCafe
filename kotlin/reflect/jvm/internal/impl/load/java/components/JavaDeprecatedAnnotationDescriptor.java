package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.a;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;
import kotlin.t;

public final class JavaDeprecatedAnnotationDescriptor extends JavaAnnotationDescriptor {
    public final y g;
    public static final z[] h;

    static {
        JavaDeprecatedAnnotationDescriptor.h = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JavaDeprecatedAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public JavaDeprecatedAnnotationDescriptor(a a0, g g0) {
        A.checkNotNullParameter(g0, "c");
        super(g0, a0, r.deprecated);
        this.g = ((v)g0.getStorageManager()).createLazyValue(kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor.allValueArguments.2.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor.allValueArguments.2 extends Lambda implements U7.a {
            public static final kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor.allValueArguments.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor.allValueArguments.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor.allValueArguments.2();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.components.JavaDeprecatedAnnotationDescriptor.allValueArguments.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                return F0.mapOf(t.to(d.INSTANCE.getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm(), new C("Deprecated in Java")));
            }
        }

    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor
    public Map getAllValueArguments() {
        return (Map)D.getValue(this.g, this, JavaDeprecatedAnnotationDescriptor.h[0]);
    }
}

