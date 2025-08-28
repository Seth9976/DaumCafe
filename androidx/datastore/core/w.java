package androidx.datastore.core;

import java.io.File;
import kotlin.jvm.internal.A;

public abstract class w {
    public static final u createSingleProcessCoordinator(File file0) {
        A.checkNotNullParameter(file0, "file");
        String s = file0.getCanonicalFile().getAbsolutePath();
        A.checkNotNullExpressionValue(s, "file.canonicalFile.absolutePath");
        return v.createSingleProcessCoordinator(s);
    }
}

