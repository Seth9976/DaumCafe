package g2;

import coil.request.p;
import java.io.File;

public final class a implements b {
    public final boolean a;

    public a(boolean z) {
        super();
        this.a = z;
    }

    // 去混淆评级： 低(20)
    public String key(File file0, p p0) {
        return this.a ? file0.getPath() + ':' + file0.lastModified() : file0.getPath();
    }

    @Override  // g2.b
    public String key(Object object0, p p0) {
        return this.key(((File)object0), p0);
    }
}

