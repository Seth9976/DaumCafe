package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.A;

public abstract class m {
    public final File a;

    public m(File file0) {
        A.checkNotNullParameter(file0, "root");
        super();
        this.a = file0;
    }

    public final File getRoot() {
        return this.a;
    }

    public abstract File step();
}

