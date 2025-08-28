package g7;

import dagger.internal.b;
import java.io.File;
import kotlin.jvm.internal.A;

public final class d implements b {
    public final g7.b a;

    public d(g7.b b0) {
        super();
        this.a = b0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        File file0 = this.a.a.getCacheDir();
        A.checkNotNullExpressionValue(file0, "getCacheDir(...)");
        return (File)dagger.internal.d.checkNotNullFromProvides(file0);
    }
}

