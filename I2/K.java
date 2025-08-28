package i2;

import android.graphics.Bitmap;
import java.util.Map;

public final class k {
    public final Bitmap a;
    public final Map b;
    public final int c;

    public k(Bitmap bitmap0, Map map0, int v) {
        super();
        this.a = bitmap0;
        this.b = map0;
        this.c = v;
    }

    public final Bitmap getBitmap() {
        return this.a;
    }

    public final Map getExtras() {
        return this.b;
    }

    public final int getSize() {
        return this.c;
    }
}

