package i2;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public final Bitmap a;
    public final Map b;

    public f(Bitmap bitmap0, Map map0) {
        super();
        this.a = bitmap0;
        this.b = map0;
    }

    public f(Bitmap bitmap0, Map map0, int v, s s0) {
        if((v & 2) != 0) {
            map0 = G0.emptyMap();
        }
        this(bitmap0, map0);
    }

    public final f copy(Bitmap bitmap0, Map map0) {
        return new f(bitmap0, map0);
    }

    public static f copy$default(f f0, Bitmap bitmap0, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            bitmap0 = f0.a;
        }
        if((v & 2) != 0) {
            map0 = f0.b;
        }
        return f0.copy(bitmap0, map0);
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f && A.areEqual(this.a, ((f)object0).a) && A.areEqual(this.b, ((f)object0).b);
    }

    public final Bitmap getBitmap() {
        return this.a;
    }

    public final Map getExtras() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Value(bitmap=" + this.a + ", extras=" + this.b + ')';
    }
}

