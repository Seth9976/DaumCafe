package kotlin.reflect.jvm.internal.impl.builtins.functions;

import b8.g;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class FunctionClassKind extends Enum {
    private static final FunctionClassKind[] $VALUES;
    public static final g Companion;
    public static final enum FunctionClassKind Function;
    public static final enum FunctionClassKind KFunction;
    public static final enum FunctionClassKind KSuspendFunction;
    public static final enum FunctionClassKind SuspendFunction;
    private final String classNamePrefix;
    private final boolean isReflectType;
    private final boolean isSuspendType;
    private final d packageFqName;

    private static final FunctionClassKind[] $values() [...] // Inlined contents

    static {
        FunctionClassKind.Function = new FunctionClassKind("Function", 0, s.BUILT_INS_PACKAGE_FQ_NAME, "Function", false, false);
        FunctionClassKind.SuspendFunction = new FunctionClassKind("SuspendFunction", 1, s.COROUTINES_PACKAGE_FQ_NAME, "SuspendFunction", true, false);
        FunctionClassKind.KFunction = new FunctionClassKind("KFunction", 2, s.KOTLIN_REFLECT_FQ_NAME, "KFunction", false, true);
        FunctionClassKind.KSuspendFunction = new FunctionClassKind("KSuspendFunction", 3, s.KOTLIN_REFLECT_FQ_NAME, "KSuspendFunction", true, true);
        FunctionClassKind.$VALUES = new FunctionClassKind[]{FunctionClassKind.Function, FunctionClassKind.SuspendFunction, FunctionClassKind.KFunction, FunctionClassKind.KSuspendFunction};
        FunctionClassKind.Companion = new g(null);
    }

    private FunctionClassKind(String s, int v, d d0, String s1, boolean z, boolean z1) {
        super(s, v);
        this.packageFqName = d0;
        this.classNamePrefix = s1;
        this.isSuspendType = z;
        this.isReflectType = z1;
    }

    public final String getClassNamePrefix() {
        return this.classNamePrefix;
    }

    public final d getPackageFqName() {
        return this.packageFqName;
    }

    public final i numberedClassName(int v) {
        i i0 = i.identifier((this.classNamePrefix + v));
        A.checkNotNullExpressionValue(i0, "identifier(\"$classNamePrefix$arity\")");
        return i0;
    }

    public static FunctionClassKind valueOf(String s) {
        return (FunctionClassKind)Enum.valueOf(FunctionClassKind.class, s);
    }

    public static FunctionClassKind[] values() {
        return (FunctionClassKind[])FunctionClassKind.$VALUES.clone();
    }
}

