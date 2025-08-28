package kotlinx.serialization.descriptors;

import kotlin.jvm.internal.A;

public abstract class w {
    public static final Iterable getElementDescriptors(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        return new u(r0);
    }

    public static void getElementDescriptors$annotations(r r0) {
    }

    public static final Iterable getElementNames(r r0) {
        A.checkNotNullParameter(r0, "<this>");
        return new v(r0);
    }

    public static void getElementNames$annotations(r r0) {
    }
}

