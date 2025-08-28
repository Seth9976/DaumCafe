package fe;

import java.io.File;
import okio.e0;
import okio.g0;

public interface c {
    public static final b Companion;
    public static final c SYSTEM;

    static {
        c.Companion = b.a;
        c.SYSTEM = new a();
    }

    e0 appendingSink(File arg1);

    void delete(File arg1);

    void deleteContents(File arg1);

    boolean exists(File arg1);

    void rename(File arg1, File arg2);

    e0 sink(File arg1);

    long size(File arg1);

    g0 source(File arg1);
}

