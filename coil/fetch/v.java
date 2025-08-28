package coil.fetch;

import coil.decode.DataSource;
import coil.decode.y;
import kotlin.jvm.internal.A;

public final class v extends l {
    public final y a;
    public final String b;
    public final DataSource c;

    public v(y y0, String s, DataSource dataSource0) {
        super(null);
        this.a = y0;
        this.b = s;
        this.c = dataSource0;
    }

    public final v copy(y y0, String s, DataSource dataSource0) {
        return new v(y0, s, dataSource0);
    }

    public static v copy$default(v v0, y y0, String s, DataSource dataSource0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            y0 = v0.a;
        }
        if((v1 & 2) != 0) {
            s = v0.b;
        }
        if((v1 & 4) != 0) {
            dataSource0 = v0.c;
        }
        return v0.copy(y0, s, dataSource0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof v && A.areEqual(this.a, ((v)object0).a) && A.areEqual(this.b, ((v)object0).b) && this.c == ((v)object0).c;
    }

    public final DataSource getDataSource() {
        return this.c;
    }

    public final String getMimeType() {
        return this.b;
    }

    public final y getSource() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? this.c.hashCode() + v * 961 : this.c.hashCode() + (v * 0x1F + this.b.hashCode()) * 0x1F;
    }
}

