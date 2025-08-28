package Tc;

import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class r extends v {
    public static final int $stable;
    public final ErrorLayoutType a;

    public r(ErrorLayoutType errorLayoutType0) {
        super(null);
        this.a = errorLayoutType0;
    }

    public final ErrorLayoutType component1() {
        return this.a;
    }

    public final r copy(ErrorLayoutType errorLayoutType0) {
        return new r(errorLayoutType0);
    }

    public static r copy$default(r r0, ErrorLayoutType errorLayoutType0, int v, Object object0) {
        if((v & 1) != 0) {
            errorLayoutType0 = r0.a;
        }
        return r0.copy(errorLayoutType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof r ? this.a == ((r)object0).a : false;
    }

    public final ErrorLayoutType getErrorLayoutType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Error(errorLayoutType=" + this.a + ")";
    }
}

