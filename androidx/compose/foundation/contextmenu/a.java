package androidx.compose.foundation.contextmenu;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class a {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public a(long v, long v1, long v2, long v3, long v4, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof a) || !b0.equals-impl0(this.a, ((a)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((a)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((a)object0).c)) {
            return false;
        }
        return b0.equals-impl0(this.d, ((a)object0).d) ? b0.equals-impl0(this.e, ((a)object0).e) : false;
    }

    public final long getBackgroundColor-0d7_KjU() {
        return this.a;
    }

    public final long getDisabledIconColor-0d7_KjU() {
        return this.e;
    }

    public final long getDisabledTextColor-0d7_KjU() {
        return this.d;
    }

    public final long getIconColor-0d7_KjU() {
        return this.c;
    }

    public final long getTextColor-0d7_KjU() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.e) + j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ContextMenuColors(backgroundColor=");
        j0.z(this.a, ", textColor=", stringBuilder0);
        j0.z(this.b, ", iconColor=", stringBuilder0);
        j0.z(this.c, ", disabledTextColor=", stringBuilder0);
        j0.z(this.d, ", disabledIconColor=", stringBuilder0);
        stringBuilder0.append(b0.toString-impl(this.e));
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }
}

