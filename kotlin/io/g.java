package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.A;

public abstract class g extends m {
    public g(File file0) {
        A.checkNotNullParameter(file0, "rootDir");
        super(file0);
    }
}

