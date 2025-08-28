package v8;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import kotlin.collections.S0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class i {
    public static final i INSTANCE;
    public static final d a;
    public static final a b;
    public static final g c;
    public static final g d;
    public static final Set e;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        i.a = d.INSTANCE;
        Object[] arr_object = Arrays.copyOf(new Object[]{"unknown class"}, 1);
        String s = String.format(ErrorEntity.ERROR_CLASS.getDebugText(), arr_object);
        A.checkNotNullExpressionValue(s, "format(this, *args)");
        kotlin.reflect.jvm.internal.impl.name.i i0 = kotlin.reflect.jvm.internal.impl.name.i.special(s);
        A.checkNotNullExpressionValue(i0, "special(ErrorEntity.ERRO….format(\"unknown class\"))");
        i.b = new a(i0);
        i.c = i.createErrorType(ErrorTypeKind.CYCLIC_SUPERTYPES, new String[0]);
        i.d = i.createErrorType(ErrorTypeKind.ERROR_PROPERTY_TYPE, new String[0]);
        i.e = S0.setOf(new e());
    }

    public static final f createErrorScope(ErrorScopeKind errorScopeKind0, boolean z, String[] arr_s) {
        A.checkNotNullParameter(errorScopeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        return z ? new j(errorScopeKind0, ((String[])Arrays.copyOf(arr_s, arr_s.length))) : new f(errorScopeKind0, ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public static final f createErrorScope(ErrorScopeKind errorScopeKind0, String[] arr_s) {
        A.checkNotNullParameter(errorScopeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        return i.createErrorScope(errorScopeKind0, false, ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public static final g createErrorType(ErrorTypeKind errorTypeKind0, String[] arr_s) {
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        String[] arr_s1 = (String[])Arrays.copyOf(arr_s, arr_s.length);
        return i.INSTANCE.createErrorTypeWithArguments(errorTypeKind0, h0.emptyList(), arr_s1);
    }

    public final g createErrorType(ErrorTypeKind errorTypeKind0, x0 x00, String[] arr_s) {
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(x00, "typeConstructor");
        A.checkNotNullParameter(arr_s, "formatParams");
        return this.createErrorTypeWithArguments(errorTypeKind0, h0.emptyList(), x00, ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final h createErrorTypeConstructor(ErrorTypeKind errorTypeKind0, String[] arr_s) {
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(arr_s, "formatParams");
        return new h(errorTypeKind0, ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final g createErrorTypeWithArguments(ErrorTypeKind errorTypeKind0, List list0, x0 x00, String[] arr_s) {
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(list0, "arguments");
        A.checkNotNullParameter(x00, "typeConstructor");
        A.checkNotNullParameter(arr_s, "formatParams");
        return new g(x00, i.createErrorScope(ErrorScopeKind.ERROR_TYPE_SCOPE, new String[]{x00.toString()}), errorTypeKind0, list0, false, ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final g createErrorTypeWithArguments(ErrorTypeKind errorTypeKind0, List list0, String[] arr_s) {
        A.checkNotNullParameter(errorTypeKind0, "kind");
        A.checkNotNullParameter(list0, "arguments");
        A.checkNotNullParameter(arr_s, "formatParams");
        return this.createErrorTypeWithArguments(errorTypeKind0, list0, this.createErrorTypeConstructor(errorTypeKind0, ((String[])Arrays.copyOf(arr_s, arr_s.length))), ((String[])Arrays.copyOf(arr_s, arr_s.length)));
    }

    public final a getErrorClass() {
        return i.b;
    }

    public final U getErrorModule() {
        return i.a;
    }

    public final Set getErrorPropertyGroup() {
        return i.e;
    }

    public final L getErrorPropertyType() {
        return i.d;
    }

    public final L getErrorTypeForLoopInSupertypes() {
        return i.c;
    }

    public static final boolean isError(m m0) {
        if(m0 != null) {
            i.INSTANCE.getClass();
            return m0 instanceof a || m0.getContainingDeclaration() instanceof a || m0 == i.a;
        }
        return false;
    }

    public static final boolean isUninferredTypeVariable(L l0) {
        if(l0 == null) {
            return false;
        }
        x0 x00 = l0.getConstructor();
        return x00 instanceof h && ((h)x00).getKind() == ErrorTypeKind.UNINFERRED_TYPE_VARIABLE;
    }

    public final String unresolvedTypeAsItIs(L l0) {
        A.checkNotNullParameter(l0, "type");
        TypeUtilsKt.isUnresolvedType(l0);
        x0 x00 = l0.getConstructor();
        A.checkNotNull(x00, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((h)x00).getParam(0);
    }
}

