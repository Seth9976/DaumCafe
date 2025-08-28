package F2;

import java.io.File;

public final class g implements i {
    public final String a;

    public g(String s) {
        super();
        this.a = s;
    }

    @Override  // F2.i
    public File getCacheDirectory() {
        return new File(this.a);
    }
}

