package kotlin.reflect.jvm.internal.impl.util;

import U7.l;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.s;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import kotlin.reflect.jvm.internal.impl.resolve.h;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

final class OperatorChecks.checks.2 extends Lambda implements l {
    public static final OperatorChecks.checks.2 INSTANCE;

    static {
        OperatorChecks.checks.2.INSTANCE = new OperatorChecks.checks.2();
    }

    public OperatorChecks.checks.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((L)object0));
    }

    public final String invoke(L l0) {
        boolean z;
        A.checkNotNullParameter(l0, "$this$$receiver");
        m m0 = l0.getContainingDeclaration();
        A.checkNotNullExpressionValue(m0, "containingDeclaration");
        if(OperatorChecks.checks.2.invoke$isAny(m0)) {
            z = true;
        }
        else {
            Collection collection0 = l0.getOverriddenDescriptors();
            A.checkNotNullExpressionValue(collection0, "overriddenDescriptors");
            if(!collection0.isEmpty()) {
                for(Object object0: collection0) {
                    m m1 = ((L)object0).getContainingDeclaration();
                    A.checkNotNullExpressionValue(m1, "it.containingDeclaration");
                    if(!OperatorChecks.checks.2.invoke$isAny(m1)) {
                        continue;
                    }
                    z = true;
                    goto label_21;
                }
            }
            z = s.isTypedEqualsInValueClass(l0);
        }
    label_21:
        if(!z) {
            StringBuilder stringBuilder0 = new StringBuilder("must override \'\'equals()\'\' in Any");
            m m2 = l0.getContainingDeclaration();
            A.checkNotNullExpressionValue(m2, "containingDeclaration");
            if(h.isValueClass(m2)) {
                m m3 = l0.getContainingDeclaration();
                A.checkNotNull(m3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                T t0 = ((f)m3).getDefaultType();
                A.checkNotNullExpressionValue(t0, "containingDeclaration as…ssDescriptor).defaultType");
                kotlin.reflect.jvm.internal.impl.types.L l1 = TypeUtilsKt.replaceArgumentsWithStarProjections(t0);
                stringBuilder0.append(" or define \'\'equals(other: " + i.SHORT_NAMES_IN_TYPES.renderType(l1) + "): Boolean\'\'");
            }
            String s = stringBuilder0.toString();
            A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
            return s;
        }
        return null;
    }

    // 去混淆评级： 低(20)
    private static final boolean invoke$isAny(m m0) {
        return m0 instanceof f && n.isAny(((f)m0));
    }
}

