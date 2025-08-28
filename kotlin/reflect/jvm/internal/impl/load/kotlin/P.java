package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.storage.E;
import o8.h;

public abstract class p {
    public static final o createBinaryClassAnnotationAndConstantLoader(U u0, NotFoundClasses notFoundClasses0, E e0, L l0, h h0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(l0, "kotlinClassFinder");
        A.checkNotNullParameter(h0, "jvmMetadataVersion");
        o o0 = new o(u0, notFoundClasses0, e0, l0);
        o0.setJvmMetadataVersion(h0);
        return o0;
    }
}

