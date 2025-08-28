package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.name.d;

final class JavaTypeEnhancementState.Companion.DEFAULT.1 extends FunctionReference implements l {
    public static final JavaTypeEnhancementState.Companion.DEFAULT.1 INSTANCE;

    static {
        JavaTypeEnhancementState.Companion.DEFAULT.1.INSTANCE = new JavaTypeEnhancementState.Companion.DEFAULT.1();
    }

    public JavaTypeEnhancementState.Companion.DEFAULT.1() {
        super(1);
    }

    @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
    public final String getName() {
        return "getDefaultReportLevelForAnnotation";
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final g getOwner() {
        return G.getOrCreateKotlinPackage(y.class, "compiler.common.jvm");
    }

    @Override  // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;";
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((d)object0));
    }

    public final ReportLevel invoke(d d0) {
        A.checkNotNullParameter(d0, "p0");
        return y.getDefaultReportLevelForAnnotation(d0);
    }
}

