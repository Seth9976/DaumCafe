package coil.fetch;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.j0;
import coil.decode.DataSource;
import kotlin.jvm.internal.A;

public final class k extends l {
    public final Drawable a;
    public final boolean b;
    public final DataSource c;

    public k(Drawable drawable0, boolean z, DataSource dataSource0) {
        super(null);
        this.a = drawable0;
        this.b = z;
        this.c = dataSource0;
    }

    public final k copy(Drawable drawable0, boolean z, DataSource dataSource0) {
        return new k(drawable0, z, dataSource0);
    }

    public static k copy$default(k k0, Drawable drawable0, boolean z, DataSource dataSource0, int v, Object object0) {
        if((v & 1) != 0) {
            drawable0 = k0.a;
        }
        if((v & 2) != 0) {
            z = k0.b;
        }
        if((v & 4) != 0) {
            dataSource0 = k0.c;
        }
        return k0.copy(drawable0, z, dataSource0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof k && A.areEqual(this.a, ((k)object0).a) && this.b == ((k)object0).b && this.c == ((k)object0).c;
    }

    public final DataSource getDataSource() {
        return this.c;
    }

    public final Drawable getDrawable() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    public final boolean isSampled() {
        return this.b;
    }
}

