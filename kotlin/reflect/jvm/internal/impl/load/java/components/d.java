package kotlin.reflect.jvm.internal.impl.load.java.components;

import i8.a;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.t;

public final class d {
    public static final d INSTANCE;
    public static final i a;
    public static final i b;
    public static final i c;
    public static final Map d;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
        i i0 = i.identifier("message");
        A.checkNotNullExpressionValue(i0, "identifier(\"message\")");
        d.a = i0;
        i i1 = i.identifier("allowedTargets");
        A.checkNotNullExpressionValue(i1, "identifier(\"allowedTargets\")");
        d.b = i1;
        i i2 = i.identifier("value");
        A.checkNotNullExpressionValue(i2, "identifier(\"value\")");
        d.c = i2;
        d.d = G0.mapOf(new Pair[]{t.to(r.target, F.TARGET_ANNOTATION), t.to(r.retention, F.RETENTION_ANNOTATION), t.to(r.mustBeDocumented, F.DOCUMENTED_ANNOTATION)});
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.d findMappedJavaAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0, i8.d d1, g g0) {
        A.checkNotNullParameter(d0, "kotlinName");
        A.checkNotNullParameter(d1, "annotationOwner");
        A.checkNotNullParameter(g0, "c");
        if(A.areEqual(d0, r.deprecated)) {
            A.checkNotNullExpressionValue(F.DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            a a0 = d1.findAnnotation(F.DEPRECATED_ANNOTATION);
            if(a0 != null || d1.isDeprecatedInJavaDoc()) {
                return new JavaDeprecatedAnnotationDescriptor(a0, g0);
            }
        }
        kotlin.reflect.jvm.internal.impl.name.d d2 = (kotlin.reflect.jvm.internal.impl.name.d)d.d.get(d0);
        if(d2 != null) {
            a a1 = d1.findAnnotation(d2);
            return a1 == null ? null : d.mapOrResolveJavaAnnotation$default(d.INSTANCE, a1, g0, false, 4, null);
        }
        return null;
    }

    public final i getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm() {
        return d.a;
    }

    public final i getRETENTION_ANNOTATION_VALUE$descriptors_jvm() {
        return d.c;
    }

    public final i getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm() {
        return d.b;
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.d mapOrResolveJavaAnnotation(a a0, g g0, boolean z) {
        A.checkNotNullParameter(a0, "annotation");
        A.checkNotNullParameter(g0, "c");
        c c0 = ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0).getClassId();
        if(A.areEqual(c0, c.topLevel(F.TARGET_ANNOTATION))) {
            return new JavaTargetAnnotationDescriptor(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0), g0);
        }
        if(A.areEqual(c0, c.topLevel(F.RETENTION_ANNOTATION))) {
            return new JavaRetentionAnnotationDescriptor(((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0), g0);
        }
        if(A.areEqual(c0, c.topLevel(F.DOCUMENTED_ANNOTATION))) {
            return new JavaAnnotationDescriptor(g0, ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0), r.mustBeDocumented);
        }
        return A.areEqual(c0, c.topLevel(F.DEPRECATED_ANNOTATION)) ? null : new LazyJavaAnnotationDescriptor(g0, ((kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.g)a0), z);
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.annotations.d mapOrResolveJavaAnnotation$default(d d0, a a0, g g0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        return d0.mapOrResolveJavaAnnotation(a0, g0, z);
    }
}

