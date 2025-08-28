package coil.intercept;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;

public final class b {
    public final Drawable a;
    public final boolean b;
    public final DataSource c;
    public final String d;

    public b(Drawable drawable0, boolean z, DataSource dataSource0, String s) {
        super();
        this.a = drawable0;
        this.b = z;
        this.c = dataSource0;
        this.d = s;
    }

    public final b copy(Drawable drawable0, boolean z, DataSource dataSource0, String s) {
        return new b(drawable0, z, dataSource0, s);
    }

    public static b copy$default(b b0, Drawable drawable0, boolean z, DataSource dataSource0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            drawable0 = b0.a;
        }
        if((v & 2) != 0) {
            z = b0.b;
        }
        if((v & 4) != 0) {
            dataSource0 = b0.c;
        }
        if((v & 8) != 0) {
            s = b0.d;
        }
        return b0.copy(drawable0, z, dataSource0, s);
    }

    public final DataSource getDataSource() {
        return this.c;
    }

    public final String getDiskCacheKey() {
        return this.d;
    }

    public final Drawable getDrawable() {
        return this.a;
    }

    public final boolean isSampled() {
        return this.b;
    }
}

