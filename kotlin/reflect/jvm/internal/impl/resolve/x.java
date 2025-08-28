package kotlin.reflect.jvm.internal.impl.resolve;

import com.google.common.base.z;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.S;
import kotlin.reflect.jvm.internal.impl.descriptors.U;

public abstract class x {
    public static final S a;

    static {
        x.a = new S("ResolutionAnchorProvider");
    }

    public static final U getResolutionAnchorIfAny(U u0) {
        A.checkNotNullParameter(u0, "<this>");
        z.y(u0.getCapability(x.a));
        return null;
    }
}

