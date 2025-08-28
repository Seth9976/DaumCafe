package f1;

import B.e;
import android.content.Context;
import androidx.compose.ui.graphics.e0;

public final class k implements a {
    public static final int $stable;
    public final int a;

    public k(int v) {
        super();
        this.a = v;
    }

    public final int component1() {
        return this.a;
    }

    public final k copy(int v) {
        return new k(v);
    }

    public static k copy$default(k k0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = k0.a;
        }
        return k0.copy(v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k ? this.a == ((k)object0).a : false;
    }

    @Override  // f1.a
    public long getColor-vNxB06k(Context context0) {
        return e0.Color(b.INSTANCE.getColor(context0, this.a));
    }

    public final int getResId() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    @Override
    public String toString() {
        return e.r(new StringBuilder("ResourceColorProvider(resId="), this.a, ')');
    }
}

