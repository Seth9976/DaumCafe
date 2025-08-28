package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class s {
    public static final d ANNOTATION_PACKAGE_FQ_NAME;
    public static final i BACKING_FIELD;
    public static final d BUILT_INS_PACKAGE_FQ_NAME;
    public static final Set BUILT_INS_PACKAGE_FQ_NAMES;
    public static final i BUILT_INS_PACKAGE_NAME;
    public static final i CHAR_CODE;
    public static final d COLLECTIONS_PACKAGE_FQ_NAME;
    public static final i CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME;
    public static final d CONTINUATION_INTERFACE_FQ_NAME;
    public static final d COROUTINES_INTRINSICS_PACKAGE_FQ_NAME;
    public static final d COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME;
    public static final d COROUTINES_PACKAGE_FQ_NAME;
    public static final String DATA_CLASS_COMPONENT_PREFIX;
    public static final i DATA_CLASS_COPY;
    public static final i DEFAULT_VALUE_PARAMETER;
    public static final d DYNAMIC_FQ_NAME;
    public static final i ENUM_ENTRIES;
    public static final i ENUM_VALUES;
    public static final i ENUM_VALUE_OF;
    public static final i HASHCODE_NAME;
    public static final s INSTANCE;
    public static final d KOTLIN_INTERNAL_FQ_NAME;
    public static final d KOTLIN_REFLECT_FQ_NAME;
    public static final i NEXT_CHAR;
    public static final List PREFIXES;
    public static final d RANGES_PACKAGE_FQ_NAME;
    public static final d RESULT_FQ_NAME;
    public static final d TEXT_PACKAGE_FQ_NAME;

    static {
        s.INSTANCE = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        i i0 = i.identifier("field");
        A.checkNotNullExpressionValue(i0, "identifier(\"field\")");
        s.BACKING_FIELD = i0;
        i i1 = i.identifier("value");
        A.checkNotNullExpressionValue(i1, "identifier(\"value\")");
        s.DEFAULT_VALUE_PARAMETER = i1;
        i i2 = i.identifier("values");
        A.checkNotNullExpressionValue(i2, "identifier(\"values\")");
        s.ENUM_VALUES = i2;
        i i3 = i.identifier("entries");
        A.checkNotNullExpressionValue(i3, "identifier(\"entries\")");
        s.ENUM_ENTRIES = i3;
        i i4 = i.identifier("valueOf");
        A.checkNotNullExpressionValue(i4, "identifier(\"valueOf\")");
        s.ENUM_VALUE_OF = i4;
        i i5 = i.identifier("copy");
        A.checkNotNullExpressionValue(i5, "identifier(\"copy\")");
        s.DATA_CLASS_COPY = i5;
        s.DATA_CLASS_COMPONENT_PREFIX = "component";
        i i6 = i.identifier("hashCode");
        A.checkNotNullExpressionValue(i6, "identifier(\"hashCode\")");
        s.HASHCODE_NAME = i6;
        i i7 = i.identifier("code");
        A.checkNotNullExpressionValue(i7, "identifier(\"code\")");
        s.CHAR_CODE = i7;
        i i8 = i.identifier("nextChar");
        A.checkNotNullExpressionValue(i8, "identifier(\"nextChar\")");
        s.NEXT_CHAR = i8;
        i i9 = i.identifier("count");
        A.checkNotNullExpressionValue(i9, "identifier(\"count\")");
        s.CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME = i9;
        s.DYNAMIC_FQ_NAME = new d("<dynamic>");
        d d0 = new d("kotlin.coroutines");
        s.COROUTINES_PACKAGE_FQ_NAME = d0;
        s.COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME = new d("kotlin.coroutines.jvm.internal");
        s.COROUTINES_INTRINSICS_PACKAGE_FQ_NAME = new d("kotlin.coroutines.intrinsics");
        d d1 = d0.child(i.identifier("Continuation"));
        A.checkNotNullExpressionValue(d1, "COROUTINES_PACKAGE_FQ_NA…entifier(\"Continuation\"))");
        s.CONTINUATION_INTERFACE_FQ_NAME = d1;
        s.RESULT_FQ_NAME = new d("kotlin.Result");
        d d2 = new d("kotlin.reflect");
        s.KOTLIN_REFLECT_FQ_NAME = d2;
        s.PREFIXES = h0.listOf(new String[]{"KProperty", "KMutableProperty", "KFunction", "KSuspendFunction"});
        i i10 = i.identifier("kotlin");
        A.checkNotNullExpressionValue(i10, "identifier(\"kotlin\")");
        s.BUILT_INS_PACKAGE_NAME = i10;
        d d3 = d.topLevel(i10);
        A.checkNotNullExpressionValue(d3, "topLevel(BUILT_INS_PACKAGE_NAME)");
        s.BUILT_INS_PACKAGE_FQ_NAME = d3;
        d d4 = d3.child(i.identifier("annotation"));
        A.checkNotNullExpressionValue(d4, "BUILT_INS_PACKAGE_FQ_NAM…identifier(\"annotation\"))");
        s.ANNOTATION_PACKAGE_FQ_NAME = d4;
        d d5 = d3.child(i.identifier("collections"));
        A.checkNotNullExpressionValue(d5, "BUILT_INS_PACKAGE_FQ_NAM…dentifier(\"collections\"))");
        s.COLLECTIONS_PACKAGE_FQ_NAME = d5;
        d d6 = d3.child(i.identifier("ranges"));
        A.checkNotNullExpressionValue(d6, "BUILT_INS_PACKAGE_FQ_NAM…ame.identifier(\"ranges\"))");
        s.RANGES_PACKAGE_FQ_NAME = d6;
        d d7 = d3.child(i.identifier("text"));
        A.checkNotNullExpressionValue(d7, "BUILT_INS_PACKAGE_FQ_NAM…(Name.identifier(\"text\"))");
        s.TEXT_PACKAGE_FQ_NAME = d7;
        d d8 = d3.child(i.identifier("internal"));
        A.checkNotNullExpressionValue(d8, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(\"internal\"))");
        s.KOTLIN_INTERNAL_FQ_NAME = d8;
        new d("error.NonExistentClass");
        s.BUILT_INS_PACKAGE_FQ_NAMES = T0.setOf(new d[]{d3, d5, d6, d4, d2, d8, d0});
    }

    public static final c getFunctionClassId(int v) {
        i i0 = i.identifier(s.getFunctionName(v));
        return new c(s.BUILT_INS_PACKAGE_FQ_NAME, i0);
    }

    public static final String getFunctionName(int v) {
        return "Function" + v;
    }

    public static final d getPrimitiveFqName(PrimitiveType primitiveType0) {
        A.checkNotNullParameter(primitiveType0, "primitiveType");
        d d0 = s.BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType0.getTypeName());
        A.checkNotNullExpressionValue(d0, "BUILT_INS_PACKAGE_FQ_NAM…d(primitiveType.typeName)");
        return d0;
    }

    public static final String getSuspendFunctionName(int v) {
        return FunctionClassKind.SuspendFunction.getClassNamePrefix() + v;
    }

    public static final boolean isPrimitiveArray(f f0) {
        A.checkNotNullParameter(f0, "arrayFqName");
        return r.arrayClassFqNameToPrimitiveType.get(f0) != null;
    }
}

