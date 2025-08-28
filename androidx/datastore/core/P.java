package androidx.datastore.core;

import java.io.File;
import kotlin.jvm.internal.A;

public abstract class p {
    public static final boolean atomicMoveTo(File file0, File file1) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(file1, "toFile");
        return b.INSTANCE.move(file0, file1);
    }
}

