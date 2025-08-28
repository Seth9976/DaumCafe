package kotlin.io;

import java.io.File;
import kotlin.jvm.internal.A;

public class r extends q {
    public r() {
        super();
    }

    public static final n walk(File file0, FileWalkDirection fileWalkDirection0) {
        A.checkNotNullParameter(file0, "<this>");
        A.checkNotNullParameter(fileWalkDirection0, "direction");
        return new n(file0, fileWalkDirection0);
    }

    public static n walk$default(File file0, FileWalkDirection fileWalkDirection0, int v, Object object0) {
        if((v & 1) != 0) {
            fileWalkDirection0 = FileWalkDirection.TOP_DOWN;
        }
        return r.walk(file0, fileWalkDirection0);
    }

    public static final n walkBottomUp(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        return r.walk(file0, FileWalkDirection.BOTTOM_UP);
    }

    public static final n walkTopDown(File file0) {
        A.checkNotNullParameter(file0, "<this>");
        return r.walk(file0, FileWalkDirection.TOP_DOWN);
    }
}

