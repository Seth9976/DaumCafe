package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.m0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import v8.i;

public final class x extends g {
    public static final t Companion;

    static {
        x.Companion = new t(null);
    }

    public x(c c0, int v) {
        A.checkNotNullParameter(c0, "classId");
        this(new f(c0, v));
    }

    public x(f f0) {
        A.checkNotNullParameter(f0, "value");
        this(new v(f0));
    }

    public x(w w0) {
        A.checkNotNullParameter(w0, "value");
        super(w0);
    }

    public final L getArgumentType(U u0) {
        A.checkNotNullParameter(u0, "module");
        w w0 = (w)this.getValue();
        if(w0 instanceof u) {
            return ((u)this.getValue()).getType();
        }
        if(!(w0 instanceof v)) {
            throw new NoWhenBranchMatchedException();
        }
        f f0 = ((v)this.getValue()).getValue();
        c c0 = f0.component1();
        int v = f0.component2();
        kotlin.reflect.jvm.internal.impl.descriptors.f f1 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, c0);
        if(f1 == null) {
            String s = c0.toString();
            A.checkNotNullExpressionValue(s, "classId.toString()");
            return i.createErrorType(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, new String[]{s, String.valueOf(v)});
        }
        T t0 = f1.getDefaultType();
        A.checkNotNullExpressionValue(t0, "descriptor.defaultType");
        L l0 = TypeUtilsKt.replaceArgumentsWithStarProjections(t0);
        for(int v1 = 0; v1 < v; ++v1) {
            l0 = u0.getBuiltIns().getArrayType(Variance.INVARIANT, l0);
            A.checkNotNullExpressionValue(l0, "module.builtIns.getArray…Variance.INVARIANT, type)");
        }
        return l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        m0 m00 = m0.Companion.getEmpty();
        kotlin.reflect.jvm.internal.impl.descriptors.f f0 = u0.getBuiltIns().getKClass();
        A.checkNotNullExpressionValue(f0, "module.builtIns.kClass");
        return KotlinTypeFactory.simpleNotNullType(m00, f0, f0.listOf(new G0(this.getArgumentType(u0))));
    }
}

