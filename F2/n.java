package F2;

import android.content.Context;
import java.io.File;

public final class n implements i {
    public final Context a;
    public final String b;

    public n(Context context0, String s) {
        super();
        this.a = context0;
        this.b = s;
    }

    @Override  // F2.i
    public File getCacheDirectory() {
        File file0 = this.a.getCacheDir();
        if(file0 == null) {
            return null;
        }
        return this.b == null ? file0 : new File(file0, this.b);
    }
}

