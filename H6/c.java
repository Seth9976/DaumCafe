package H6;

import java.io.File;

public final class c {
    public final String a;
    public final long[] b;
    public final File[] c;
    public final File[] d;
    public boolean e;
    public b f;
    public long g;
    public final e h;

    public c(e e0, String s) {
        super();
        this.h = e0;
        this.a = s;
        this.b = new long[e0.h];
        this.c = new File[e0.h];
        this.d = new File[e0.h];
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append('.');
        int v = stringBuilder0.length();
        for(int v1 = 0; v1 < e0.h; ++v1) {
            stringBuilder0.append(v1);
            this.c[v1] = new File(e0.b, stringBuilder0.toString());
            stringBuilder0.append(".tmp");
            this.d[v1] = new File(e0.b, stringBuilder0.toString());
            stringBuilder0.setLength(v);
        }
    }

    public File getCleanFile(int v) {
        return this.c[v];
    }

    public File getDirtyFile(int v) {
        return this.d[v];
    }

    public String getLengths() {
        StringBuilder stringBuilder0 = new StringBuilder();
        long[] arr_v = this.b;
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            stringBuilder0.append(' ');
            stringBuilder0.append(v1);
        }
        return stringBuilder0.toString();
    }
}

