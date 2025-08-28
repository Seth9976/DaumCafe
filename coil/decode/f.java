package coil.decode;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.A;

public final class f {
    public final Drawable a;
    public final boolean b;

    public f(Drawable drawable0, boolean z) {
        super();
        this.a = drawable0;
        this.b = z;
    }

    public final f copy(Drawable drawable0, boolean z) {
        return new f(drawable0, z);
    }

    public static f copy$default(f f0, Drawable drawable0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            drawable0 = f0.a;
        }
        if((v & 2) != 0) {
            z = f0.b;
        }
        return f0.copy(drawable0, z);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f && A.areEqual(this.a, ((f)object0).a) && this.b == ((f)object0).b;
    }

    public final Drawable getDrawable() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.b) + this.a.hashCode() * 0x1F;
    }

    public final boolean isSampled() {
        return this.b;
    }
}

