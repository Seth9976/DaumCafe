package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.s;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;

public final class d extends g {
    public d(f f0, m0 m00, m0 m01, h0 h00) {
        A.checkNotNullParameter(f0, "ownerDescriptor");
        A.checkNotNullParameter(m00, "getterMethod");
        A.checkNotNullParameter(h00, "overriddenProperty");
        Modality modality0 = ((F)m00).getModality();
        G g0 = ((F)m00).getVisibility();
        super(f0, i.Companion.getEMPTY(), modality0, g0, m01 != null, h00.getName(), ((s)m00).getSource(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
    }
}

