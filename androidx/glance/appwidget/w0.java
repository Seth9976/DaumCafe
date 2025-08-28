package androidx.glance.appwidget;

import B.e;
import androidx.compose.animation.j0;

public final class w0 {
    public static final int $stable;
    public final LayoutType a;
    public final boolean b;
    public final boolean c;

    public w0(LayoutType layoutType0, boolean z, boolean z1) {
        super();
        this.a = layoutType0;
        this.b = z;
        this.c = z1;
    }

    public final LayoutType component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final w0 copy(LayoutType layoutType0, boolean z, boolean z1) {
        return new w0(layoutType0, z, z1);
    }

    public static w0 copy$default(w0 w00, LayoutType layoutType0, boolean z, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            layoutType0 = w00.a;
        }
        if((v & 2) != 0) {
            z = w00.b;
        }
        if((v & 4) != 0) {
            z1 = w00.c;
        }
        return w00.copy(layoutType0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w0)) {
            return false;
        }
        if(this.a != ((w0)object0).a) {
            return false;
        }
        return this.b == ((w0)object0).b ? this.c == ((w0)object0).c : false;
    }

    public final boolean getExpandHeight() {
        return this.c;
    }

    public final boolean getExpandWidth() {
        return this.b;
    }

    public final LayoutType getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RowColumnChildSelector(type=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", expandWidth=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", expandHeight=");
        return e.s(stringBuilder0, this.c, ')');
    }
}

