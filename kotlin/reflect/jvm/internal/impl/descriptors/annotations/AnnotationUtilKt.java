package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import U7.l;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import kotlin.reflect.jvm.internal.impl.resolve.constants.a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.j;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.t;

public abstract class AnnotationUtilKt {
    public static final i a;
    public static final i b;
    public static final i c;
    public static final i d;
    public static final i e;

    static {
        i i0 = i.identifier("message");
        A.checkNotNullExpressionValue(i0, "identifier(\"message\")");
        AnnotationUtilKt.a = i0;
        i i1 = i.identifier("replaceWith");
        A.checkNotNullExpressionValue(i1, "identifier(\"replaceWith\")");
        AnnotationUtilKt.b = i1;
        i i2 = i.identifier("level");
        A.checkNotNullExpressionValue(i2, "identifier(\"level\")");
        AnnotationUtilKt.c = i2;
        i i3 = i.identifier("expression");
        A.checkNotNullExpressionValue(i3, "identifier(\"expression\")");
        AnnotationUtilKt.d = i3;
        i i4 = i.identifier("imports");
        A.checkNotNullExpressionValue(i4, "identifier(\"imports\")");
        AnnotationUtilKt.e = i4;
    }

    public static final d createDeprecatedAnnotation(n n0, String s, String s1, String s2) {
        A.checkNotNullParameter(n0, "<this>");
        A.checkNotNullParameter(s, "message");
        A.checkNotNullParameter(s1, "replaceWith");
        A.checkNotNullParameter(s2, "level");
        C c0 = new C(s1);
        Pair pair0 = t.to(AnnotationUtilKt.d, c0);
        b b0 = new b(h0.emptyList(), new l(n0) {
            final n $this_createDeprecatedAnnotation;

            {
                this.$this_createDeprecatedAnnotation = n0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U)object0));
            }

            public final L invoke(U u0) {
                A.checkNotNullParameter(u0, "module");
                n n0 = u0.getBuiltIns();
                T t0 = this.$this_createDeprecatedAnnotation.getStringType();
                L l0 = n0.getArrayType(Variance.INVARIANT, t0);
                A.checkNotNullExpressionValue(l0, "module.builtIns.getArray…ce.INVARIANT, stringType)");
                return l0;
            }
        });
        Map map0 = G0.mapOf(new Pair[]{pair0, t.to(AnnotationUtilKt.e, b0)});
        BuiltInAnnotationDescriptor builtInAnnotationDescriptor0 = new BuiltInAnnotationDescriptor(n0, r.replaceWith, map0);
        C c1 = new C(s);
        Pair pair1 = t.to(AnnotationUtilKt.a, c1);
        a a0 = new a(builtInAnnotationDescriptor0);
        Pair pair2 = t.to(AnnotationUtilKt.b, a0);
        c c2 = c.topLevel(r.deprecationLevel);
        A.checkNotNullExpressionValue(c2, "topLevel(StandardNames.FqNames.deprecationLevel)");
        i i0 = i.identifier(s2);
        A.checkNotNullExpressionValue(i0, "identifier(level)");
        j j0 = new j(c2, i0);
        Map map1 = G0.mapOf(new Pair[]{pair1, pair2, t.to(AnnotationUtilKt.c, j0)});
        return new BuiltInAnnotationDescriptor(n0, r.deprecated, map1);
    }

    public static d createDeprecatedAnnotation$default(n n0, String s, String s1, String s2, int v, Object object0) {
        if((v & 2) != 0) {
            s1 = "";
        }
        if((v & 4) != 0) {
            s2 = "WARNING";
        }
        return AnnotationUtilKt.createDeprecatedAnnotation(n0, s, s1, s2);
    }
}

