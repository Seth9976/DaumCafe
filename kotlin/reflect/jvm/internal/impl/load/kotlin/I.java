package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Property;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmMethodSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf.JvmPropertySignature;
import m8.g;
import m8.j;
import m8.l;
import n8.n;
import o8.d;

public abstract class i {
    public static final X getPropertySignature(ProtoBuf.Property protoBuf$Property0, g g0, l l0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(protoBuf$Property0, "proto");
        A.checkNotNullParameter(g0, "nameResolver");
        A.checkNotNullParameter(l0, "typeTable");
        A.checkNotNullExpressionValue(n.propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmProtoBuf$JvmPropertySignature0 = (JvmProtoBuf.JvmPropertySignature)j.getExtensionOrNull(protoBuf$Property0, n.propertySignature);
        if(jvmProtoBuf$JvmPropertySignature0 == null) {
            return null;
        }
        if(z) {
            d d0 = o8.n.INSTANCE.getJvmFieldSignature(protoBuf$Property0, g0, l0, z2);
            return d0 == null ? null : X.Companion.fromJvmMemberSignature(d0);
        }
        if(z1 && jvmProtoBuf$JvmPropertySignature0.hasSyntheticMethod()) {
            JvmProtoBuf.JvmMethodSignature jvmProtoBuf$JvmMethodSignature0 = jvmProtoBuf$JvmPropertySignature0.getSyntheticMethod();
            A.checkNotNullExpressionValue(jvmProtoBuf$JvmMethodSignature0, "signature.syntheticMethod");
            return X.Companion.fromMethod(g0, jvmProtoBuf$JvmMethodSignature0);
        }
        return null;
    }

    public static X getPropertySignature$default(ProtoBuf.Property protoBuf$Property0, g g0, l l0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 0x20) != 0) {
            z2 = true;
        }
        return i.getPropertySignature(protoBuf$Property0, g0, l0, ((v & 8) == 0 ? z : false), ((v & 16) == 0 ? z1 : false), z2);
    }
}

