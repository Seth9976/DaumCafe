package coil.compose;

import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.A;

public final class d extends f {
    public static final int $stable = 8;
    public final Painter a;

    public d(Painter painter0) {
        super(null);
        this.a = painter0;
    }

    public final Painter component1() {
        return this.a;
    }

    public final d copy(Painter painter0) {
        return new d(painter0);
    }

    public static d copy$default(d d0, Painter painter0, int v, Object object0) {
        if((v & 1) != 0) {
            painter0 = d0.a;
        }
        return d0.copy(painter0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof d ? A.areEqual(this.a, ((d)object0).a) : false;
    }

    @Override  // coil.compose.f
    public Painter getPainter() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Loading(painter=" + this.a + ')';
    }
}

