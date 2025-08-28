package coil.request;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;

public final class s {
    public final Object a;
    public final String b;

    public s(Object object0, String s) {
        super();
        this.a = object0;
        this.b = s;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof s && A.areEqual(this.a, ((s)object0).a) && A.areEqual(this.b, ((s)object0).b);
    }

    public final String getMemoryCacheKey() {
        return this.b;
    }

    public final Object getValue() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        String s = this.b;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Entry(value=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", memoryCacheKey=");
        return j0.q(stringBuilder0, this.b, ')');
    }
}

