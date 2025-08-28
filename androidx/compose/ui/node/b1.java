package androidx.compose.ui.node;

import androidx.compose.ui.layout.o0;
import kotlin.jvm.internal.A;

public final class b1 implements Y0 {
    public final o0 b;
    public final j0 c;

    public b1(o0 o00, j0 j00) {
        super();
        this.b = o00;
        this.c = j00;
    }

    public final o0 component1() {
        return this.b;
    }

    public final j0 component2() {
        return this.c;
    }

    public final b1 copy(o0 o00, j0 j00) {
        return new b1(o00, j00);
    }

    public static b1 copy$default(b1 b10, o0 o00, j0 j00, int v, Object object0) {
        if((v & 1) != 0) {
            o00 = b10.b;
        }
        if((v & 2) != 0) {
            j00 = b10.c;
        }
        return b10.copy(o00, j00);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof b1)) {
            return false;
        }
        return A.areEqual(this.b, ((b1)object0).b) ? A.areEqual(this.c, ((b1)object0).c) : false;
    }

    public final j0 getPlaceable() {
        return this.c;
    }

    public final o0 getResult() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + this.b.hashCode() * 0x1F;
    }

    @Override  // androidx.compose.ui.node.Y0
    public boolean isValidOwnerScope() {
        return this.c.getCoordinates().isAttached();
    }

    @Override
    public String toString() {
        return "PlaceableResult(result=" + this.b + ", placeable=" + this.c + ')';
    }
}

