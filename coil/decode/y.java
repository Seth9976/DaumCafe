package coil.decode;

import java.io.Closeable;
import kotlin.jvm.internal.s;
import okio.V;
import okio.n;
import okio.x;

public abstract class y implements Closeable {
    public y(s s0) {
        super();
    }

    public abstract V file();

    public abstract V fileOrNull();

    public abstract x getFileSystem();

    public abstract coil.decode.x getMetadata();

    public static void getMetadata$annotations() {
    }

    public abstract n source();

    public abstract n sourceOrNull();
}

