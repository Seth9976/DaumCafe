package androidx.compose.ui.text.style;

public final class v {
    public static final int $stable;
    public static final s Companion;
    public final float a;
    public final int b;
    public static final v c;

    static {
        v.Companion = new s(null);
        v.c = new v(r.Companion.getProportional-PIaL0Z0(), u.Companion.getBoth-EVpEnUU(), null);
    }

    public v(float f, int v, kotlin.jvm.internal.s s0) {
        super();
        this.a = f;
        this.b = v;
    }

    public static final v access$getDefault$cp() {
        return v.c;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        return r.equals-impl0(this.a, ((v)object0).a) ? u.equals-impl0(this.b, ((v)object0).b) : false;
    }

    public final float getAlignment-PIaL0Z0() {
        return this.a;
    }

    public final int getTrim-EVpEnUU() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return u.hashCode-impl(this.b) + r.hashCode-impl(this.a) * 0x1F;
    }

    @Override
    public String toString() {
        return "LineHeightStyle(alignment=" + r.toString-impl(this.a) + ", trim=" + u.toString-impl(this.b) + ')';
    }
}

