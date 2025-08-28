package coil.compose;

import androidx.compose.ui.graphics.painter.Painter;
import coil.request.w;
import kotlin.jvm.internal.A;

public final class e extends f {
    public static final int $stable = 8;
    public final Painter a;
    public final w b;

    public e(Painter painter0, w w0) {
        super(null);
        this.a = painter0;
        this.b = w0;
    }

    public final Painter component1() {
        return this.a;
    }

    public final w component2() {
        return this.b;
    }

    public final e copy(Painter painter0, w w0) {
        return new e(painter0, w0);
    }

    public static e copy$default(e e0, Painter painter0, w w0, int v, Object object0) {
        if((v & 1) != 0) {
            painter0 = e0.a;
        }
        if((v & 2) != 0) {
            w0 = e0.b;
        }
        return e0.copy(painter0, w0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        return A.areEqual(this.a, ((e)object0).a) ? A.areEqual(this.b, ((e)object0).b) : false;
    }

    @Override  // coil.compose.f
    public Painter getPainter() {
        return this.a;
    }

    public final w getResult() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Success(painter=" + this.a + ", result=" + this.b + ')';
    }
}

