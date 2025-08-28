package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.A;

public final class i extends m {
    public boolean b;

    public i(l l0, File file0) {
        A.checkNotNullParameter(file0, "rootFile");
        super(file0);
    }

    @Override  // kotlin.io.m
    public File step() {
        if(this.b) {
            return null;
        }
        this.b = true;
        return this.getRoot();
    }
}

