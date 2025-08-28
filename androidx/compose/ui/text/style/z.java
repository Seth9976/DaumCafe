package androidx.compose.ui.text.style;

import androidx.compose.animation.j0;
import i0.a;
import java.util.ArrayList;

public final class z {
    public static final int $stable;
    public static final y Companion;
    public final int a;
    public static final z b;
    public static final z c;
    public static final z d;

    static {
        z.Companion = new y(null);
        z.b = new z(0);
        z.c = new z(1);
        z.d = new z(2);
    }

    public z(int v) {
        super();
        this.a = v;
    }

    public static final z access$getLineThrough$cp() {
        return z.d;
    }

    public static final z access$getNone$cp() {
        return z.b;
    }

    public static final z access$getUnderline$cp() {
        return z.c;
    }

    public final boolean contains(z z0) {
        return (z0.a | this.a) == this.a;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof z ? this.a == ((z)object0).a : false;
    }

    public final int getMask() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a;
    }

    public final z plus(z z0) {
        return new z(z0.a | this.a);
    }

    @Override
    public String toString() {
        int v = this.a;
        if(v == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList0 = new ArrayList();
        if((z.c.a & v) != 0) {
            arrayList0.add("Underline");
        }
        if((v & z.d.a) != 0) {
            arrayList0.add("LineThrough");
        }
        return arrayList0.size() == 1 ? "TextDecoration." + ((String)arrayList0.get(0)) : j0.q(new StringBuilder("TextDecoration["), a.fastJoinToString$default(arrayList0, ", ", null, null, 0, null, null, 62, null), ']');
    }
}

