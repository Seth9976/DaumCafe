package a8;

import e8.g;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.reflect.jvm.internal.impl.load.java.F;
import kotlin.reflect.jvm.internal.impl.load.kotlin.T;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class b {
    public static final b INSTANCE;
    public static final LinkedHashSet a;
    public static final c b;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
        Iterable iterable0 = h0.listOf(new d[]{F.METADATA_FQ_NAME, F.JETBRAINS_NOT_NULL_ANNOTATION, F.JETBRAINS_NULLABLE_ANNOTATION, F.TARGET_ANNOTATION, F.RETENTION_ANNOTATION, F.DOCUMENTED_ANNOTATION});
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object0: iterable0) {
            linkedHashSet0.add(c.topLevel(((d)object0)));
        }
        b.a = linkedHashSet0;
        c c0 = c.topLevel(F.REPEATABLE_ANNOTATION);
        A.checkNotNullExpressionValue(c0, "topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION)");
        b.b = c0;
    }

    public final c getJAVA_LANG_ANNOTATION_REPEATABLE() {
        return b.b;
    }

    public final Set getSPECIAL_ANNOTATIONS() {
        return b.a;
    }

    public final boolean isAnnotatedWithContainerMetaAnnotation(T t0) {
        A.checkNotNullParameter(t0, "klass");
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        ((g)t0).loadClassAnnotations(new a(ref$BooleanRef0), null);
        return ref$BooleanRef0.element;
    }
}

