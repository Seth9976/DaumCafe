package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.j;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.t;

public abstract class c {
    public static final d a;
    public static final d b;
    public static final d c;
    public static final d d;
    public static final Map e;
    public static final Map f;
    public static final Set g;

    static {
        c.a = new d("javax.annotation.meta.TypeQualifierNickname");
        c.b = new d("javax.annotation.meta.TypeQualifier");
        c.c = new d("javax.annotation.meta.TypeQualifierDefault");
        c.d = new d("kotlin.annotations.jvm.UnderMigration");
        List list0 = h0.listOf(new AnnotationQualifierApplicabilityType[]{AnnotationQualifierApplicabilityType.FIELD, AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, AnnotationQualifierApplicabilityType.TYPE_USE});
        Map map0 = G0.mapOf(new Pair[]{t.to(G.getJSPECIFY_OLD_NULL_MARKED(), new q(new j(NullabilityQualifier.NOT_NULL, false, 2, null), list0, false)), t.to(G.getJSPECIFY_NULL_MARKED(), new q(new j(NullabilityQualifier.NOT_NULL, false, 2, null), list0, false))});
        c.e = map0;
        c.f = G0.plus(G0.mapOf(new Pair[]{t.to(new d("javax.annotation.ParametersAreNullableByDefault"), new q(new j(NullabilityQualifier.NULLABLE, false, 2, null), f0.listOf(AnnotationQualifierApplicabilityType.VALUE_PARAMETER), false, 4, null)), t.to(new d("javax.annotation.ParametersAreNonnullByDefault"), new q(new j(NullabilityQualifier.NOT_NULL, false, 2, null), f0.listOf(AnnotationQualifierApplicabilityType.VALUE_PARAMETER), false, 4, null))}), map0);
        c.g = T0.setOf(new d[]{G.getJAVAX_NONNULL_ANNOTATION(), G.getJAVAX_CHECKFORNULL_ANNOTATION()});
    }

    public static final Map getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS() {
        return c.f;
    }

    public static final Set getBUILT_IN_TYPE_QUALIFIER_FQ_NAMES() {
        return c.g;
    }

    public static final Map getJSPECIFY_DEFAULT_ANNOTATIONS() {
        return c.e;
    }

    public static final d getMIGRATION_ANNOTATION_FQNAME() {
        return c.d;
    }

    public static final d getTYPE_QUALIFIER_DEFAULT_FQNAME() {
        return c.c;
    }

    public static final d getTYPE_QUALIFIER_FQNAME() {
        return c.b;
    }

    public static final d getTYPE_QUALIFIER_NICKNAME_FQNAME() {
        return c.a;
    }
}

