package H6;

import java.io.File;
import java.io.FileInputStream;

public final class d {
    public final String a;
    public final long b;
    public final long[] c;
    public final File[] d;
    public final e e;

    public d(e e0, String s, long v, File[] arr_file, long[] arr_v) {
        super();
        this.e = e0;
        this.a = s;
        this.b = v;
        this.d = arr_file;
        this.c = arr_v;
    }

    public b edit() {
        return this.e.d(this.b, this.a);
    }

    public File getFile(int v) {
        return this.d[v];
    }

    public long getLength(int v) {
        return this.c[v];
    }

    public String getString(int v) {
        return e.a(new FileInputStream(this.d[v]));
    }
}

