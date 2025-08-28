package net.daum.android.cafe.activity.cafe;

import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class z0 extends A0 {
    public static final int $stable = 8;
    public final ArrayList a;
    public final int b;

    public z0(ArrayList arrayList0, int v) {
        A.checkNotNullParameter(arrayList0, "images");
        super(null);
        this.a = arrayList0;
        this.b = v;
    }

    public final ArrayList component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final z0 copy(ArrayList arrayList0, int v) {
        A.checkNotNullParameter(arrayList0, "images");
        return new z0(arrayList0, v);
    }

    public static z0 copy$default(z0 z00, ArrayList arrayList0, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            arrayList0 = z00.a;
        }
        if((v1 & 2) != 0) {
            v = z00.b;
        }
        return z00.copy(arrayList0, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof z0)) {
            return false;
        }
        return A.areEqual(this.a, ((z0)object0).a) ? this.b == ((z0)object0).b : false;
    }

    public final ArrayList getImages() {
        return this.a;
    }

    public final int getPosition() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "OpenImageViewer(images=" + this.a + ", position=" + this.b + ")";
    }
}

