package kotlinx.serialization.internal;

import java.util.Set;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public abstract class T {
    public static final Set jsonCachedSerialNames(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        return s0.cachedSerialNames(r0);
    }
}

