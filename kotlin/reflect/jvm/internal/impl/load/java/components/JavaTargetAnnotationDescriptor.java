package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.a;
import i8.b;
import i8.e;
import java.util.List;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.m;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;
import kotlin.t;

public final class JavaTargetAnnotationDescriptor extends JavaAnnotationDescriptor {
    public final y g;
    public static final z[] h;

    static {
        JavaTargetAnnotationDescriptor.h = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(JavaTargetAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public JavaTargetAnnotationDescriptor(a a0, g g0) {
        A.checkNotNullParameter(a0, "annotation");
        A.checkNotNullParameter(g0, "c");
        super(g0, a0, r.target);
        this.g = ((v)g0.getStorageManager()).createLazyValue(new U7.a() {
            {
                JavaTargetAnnotationDescriptor.this = javaTargetAnnotationDescriptor0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Map invoke() {
                kotlin.reflect.jvm.internal.impl.resolve.constants.g g0;
                b b0 = JavaTargetAnnotationDescriptor.this.d;
                Map map0 = null;
                if(b0 instanceof e) {
                    List list0 = ((m)(((e)b0))).getElements();
                    g0 = JavaAnnotationTargetMapper.INSTANCE.mapJavaTargetArguments$descriptors_jvm(list0);
                }
                else if(b0 instanceof i8.m) {
                    List list1 = f0.listOf(b0);
                    g0 = JavaAnnotationTargetMapper.INSTANCE.mapJavaTargetArguments$descriptors_jvm(list1);
                }
                else {
                    g0 = null;
                }
                if(g0 != null) {
                    map0 = F0.mapOf(t.to(d.INSTANCE.getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm(), g0));
                }
                return map0 == null ? G0.emptyMap() : map0;
            }
        });
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationDescriptor
    public Map getAllValueArguments() {
        return (Map)D.getValue(this.g, this, JavaTargetAnnotationDescriptor.h[0]);
    }
}

