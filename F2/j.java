package F2;

import java.io.File;

public class j implements a {
    public final long a;
    public final i b;

    public j(i i0, long v) {
        super();
        this.a = v;
        this.b = i0;
    }

    public j(String s, long v) {
        this(new g(s), v);
    }

    public j(String s, String s1, long v) {
        this(new h(s, s1), v);
    }

    @Override  // F2.a
    public c build() {
        File file0 = this.b.getCacheDirectory();
        if(file0 == null) {
            return null;
        }
        return file0.isDirectory() || file0.mkdirs() ? k.create(file0, this.a) : null;
    }
}

