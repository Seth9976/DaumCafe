package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class BuiltinMethodsWithDifferentJvmName extends N {
    public static final BuiltinMethodsWithDifferentJvmName INSTANCE;

    static {
        BuiltinMethodsWithDifferentJvmName.INSTANCE = new BuiltinMethodsWithDifferentJvmName();  // 初始化器: Lkotlin/reflect/jvm/internal/impl/load/java/N;-><init>()V
    }

    public final i getJvmName(m0 m00) {
        A.checkNotNullParameter(m00, "functionDescriptor");
        Map map0 = N.Companion.getSIGNATURE_TO_JVM_REPRESENTATION_NAME();
        String s = Z.computeJvmSignature(m00);
        return s == null ? null : ((i)map0.get(s));
    }

    public final boolean isBuiltinFunctionWithDifferentNameInJvm(m0 m00) {
        A.checkNotNullParameter(m00, "functionDescriptor");
        return n.isBuiltIn(m00) && DescriptorUtilsKt.firstOverridden$default(m00, false, new l() {
            final m0 $functionDescriptor;

            {
                this.$functionDescriptor = m00;
                super(1);
            }

            public final Boolean invoke(c c0) {
                A.checkNotNullParameter(c0, "it");
                return Boolean.valueOf(N.Companion.getSIGNATURE_TO_JVM_REPRESENTATION_NAME().containsKey(Z.computeJvmSignature(this.$functionDescriptor)));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((c)object0));
            }
        }, 1, null) != null;
    }

    public final boolean isRemoveAtByIndex(m0 m00) {
        A.checkNotNullParameter(m00, "<this>");
        return A.areEqual(((r)m00).getName().asString(), "removeAt") && A.areEqual(Z.computeJvmSignature(m00), N.Companion.getREMOVE_AT_NAME_AND_SIGNATURE().getSignature());
    }
}

