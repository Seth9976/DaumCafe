package kotlin.reflect.jvm.internal.impl.load.java.components;

import U7.l;
import i8.b;
import i8.m;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.T0;
import kotlin.collections.i0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.s;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.resolve.constants.j;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.t;

public final class JavaAnnotationTargetMapper {
    public static final JavaAnnotationTargetMapper INSTANCE;
    public static final Map a;
    public static final Map b;

    static {
        JavaAnnotationTargetMapper.INSTANCE = new JavaAnnotationTargetMapper();  // 初始化器: Ljava/lang/Object;-><init>()V
        JavaAnnotationTargetMapper.a = G0.mapOf(new Pair[]{t.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), t.to("TYPE", EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE)), t.to("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS)), t.to("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER)), t.to("FIELD", EnumSet.of(KotlinTarget.FIELD)), t.to("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE)), t.to("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER)), t.to("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR)), t.to("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER)), t.to("TYPE_USE", EnumSet.of(KotlinTarget.TYPE))});
        JavaAnnotationTargetMapper.b = G0.mapOf(new Pair[]{t.to("RUNTIME", KotlinRetention.RUNTIME), t.to("CLASS", KotlinRetention.BINARY), t.to("SOURCE", KotlinRetention.SOURCE)});
    }

    public final g mapJavaRetentionArgument$descriptors_jvm(b b0) {
        m m0 = b0 instanceof m ? ((m)b0) : null;
        if(m0 != null) {
            i i0 = ((s)m0).getEntryName();
            String s = i0 == null ? null : i0.asString();
            KotlinRetention kotlinRetention0 = (KotlinRetention)JavaAnnotationTargetMapper.b.get(s);
            if(kotlinRetention0 != null) {
                c c0 = c.topLevel(r.annotationRetention);
                A.checkNotNullExpressionValue(c0, "topLevel(StandardNames.F…ames.annotationRetention)");
                i i1 = i.identifier(kotlinRetention0.name());
                A.checkNotNullExpressionValue(i1, "identifier(retention.name)");
                return new j(c0, i1);
            }
        }
        return null;
    }

    public final Set mapJavaTargetArgumentByName(String s) {
        Set set0 = (EnumSet)JavaAnnotationTargetMapper.a.get(s);
        return set0 == null ? T0.emptySet() : set0;
    }

    public final g mapJavaTargetArguments$descriptors_jvm(List list0) {
        A.checkNotNullParameter(list0, "arguments");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof m) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: arrayList0) {
            i i0 = ((s)(((m)object1))).getEntryName();
            String s = i0 == null ? null : i0.asString();
            n0.addAll(arrayList1, JavaAnnotationTargetMapper.INSTANCE.mapJavaTargetArgumentByName(s));
        }
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
        for(Object object2: arrayList1) {
            c c0 = c.topLevel(r.annotationTarget);
            A.checkNotNullExpressionValue(c0, "topLevel(StandardNames.FqNames.annotationTarget)");
            i i1 = i.identifier(((KotlinTarget)object2).name());
            A.checkNotNullExpressionValue(i1, "identifier(kotlinTarget.name)");
            arrayList2.add(new j(c0, i1));
        }
        return new kotlin.reflect.jvm.internal.impl.resolve.constants.b(arrayList2, kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper.mapJavaTargetArguments.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper.mapJavaTargetArguments.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper.mapJavaTargetArguments.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper.mapJavaTargetArguments.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper.mapJavaTargetArguments.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper.mapJavaTargetArguments.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((U)object0));
            }

            public final L invoke(U u0) {
                A.checkNotNullParameter(u0, "module");
                z0 z00 = kotlin.reflect.jvm.internal.impl.load.java.components.c.getAnnotationParameterByName(d.INSTANCE.getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm(), u0.getBuiltIns().getBuiltInClassByFqName(r.target));
                L l0 = z00 == null ? null : ((j0)z00).getType();
                return l0 == null ? v8.i.createErrorType(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : l0;
            }
        }

    }
}

