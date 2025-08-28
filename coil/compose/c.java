package coil.compose;

import androidx.compose.ui.graphics.painter.Painter;
import coil.request.e;
import kotlin.jvm.internal.A;

public final class c extends f {
    public static final int $stable = 8;
    public final Painter a;
    public final e b;

    public c(Painter painter0, e e0) {
        super(null);
        this.a = painter0;
        this.b = e0;
    }

    public final Painter component1() {
        return this.a;
    }

    public final e component2() {
        return this.b;
    }

    public final c copy(Painter painter0, e e0) {
        return new c(painter0, e0);
    }

    public static c copy$default(c c0, Painter painter0, e e0, int v, Object object0) {
        if((v & 1) != 0) {
            painter0 = c0.a;
        }
        if((v & 2) != 0) {
            e0 = c0.b;
        }
        return c0.copy(painter0, e0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        return A.areEqual(this.a, ((c)object0).a) ? A.areEqual(this.b, ((c)object0).b) : false;
    }

    @Override  // coil.compose.f
    public Painter getPainter() {
        return this.a;
    }

    public final e getResult() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.b.hashCode() : this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ')';
    }
}

