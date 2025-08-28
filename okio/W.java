package okio;

import java.nio.file.FileSystem;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class w {
    public w(s s0) {
        super();
    }

    public final x get(FileSystem fileSystem0) {
        A.checkNotNullParameter(fileSystem0, "<this>");
        return new L(fileSystem0);
    }
}

