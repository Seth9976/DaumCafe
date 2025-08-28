package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.m0;

public final class q {
    public q(s s0) {
        super();
    }

    public final L createKPropertyStarType(U u0) {
        A.checkNotNullParameter(u0, "module");
        f f0 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, r.kProperty);
        if(f0 == null) {
            return null;
        }
        m0 m00 = m0.Companion.getEmpty();
        List list0 = f0.getTypeConstructor().getParameters();
        A.checkNotNullExpressionValue(list0, "kPropertyClass.typeConstructor.parameters");
        Object object0 = s0.single(list0);
        A.checkNotNullExpressionValue(object0, "kPropertyClass.typeConstructor.parameters.single()");
        return KotlinTypeFactory.simpleNotNullType(m00, f0, f0.listOf(new StarProjectionImpl(((v0)object0))));
    }
}

