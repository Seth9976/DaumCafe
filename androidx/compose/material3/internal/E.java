package androidx.compose.material3.internal;

import androidx.compose.ui.f;
import androidx.compose.ui.k;
import g0.x;
import kotlin.jvm.internal.A;

public final class e implements I {
    public static final int $stable;
    public final f a;
    public final f b;
    public final int c;

    public e(f f0, f f1, int v) {
        super();
        this.a = f0;
        this.b = f1;
        this.c = v;
    }

    public final e copy(f f0, f f1, int v) {
        return new e(f0, f1, v);
    }

    public static e copy$default(e e0, f f0, f f1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            f0 = e0.a;
        }
        if((v1 & 2) != 0) {
            f1 = e0.b;
        }
        if((v1 & 4) != 0) {
            v = e0.c;
        }
        return e0.copy(f0, f1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        if(!A.areEqual(this.a, ((e)object0).a)) {
            return false;
        }
        return A.areEqual(this.b, ((e)object0).b) ? this.c == ((e)object0).c : false;
    }

    @Override
    public int hashCode() {
        return this.c + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.material3.internal.I
    public int position-JVtK1S4(x x0, long v, int v1) {
        return x0.getTop() + ((k)this.b).align(0, x0.getHeight()) - ((k)this.a).align(0, v1) + this.c;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Vertical(menuAlignment=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", anchorAlignment=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", offset=");
        return B.e.r(stringBuilder0, this.c, ')');
    }
}

