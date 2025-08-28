package F2;

import java.io.File;

public final class h implements i {
    public final String a;
    public final String b;

    public h(String s, String s1) {
        super();
        this.a = s;
        this.b = s1;
    }

    @Override  // F2.i
    public File getCacheDirectory() {
        return new File(this.a, this.b);
    }
}

