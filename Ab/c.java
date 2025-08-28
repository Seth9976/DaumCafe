package ab;

import Ib.o2;
import Wa.f;
import Ya.a;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public final class c extends z1 implements f {
    public static final int $stable = 8;
    public final o2 b;

    public c(o2 o20) {
        A.checkNotNullParameter(o20, "binding");
        super(o20.getRoot());
        this.b = o20;
    }

    @Override  // Wa.f
    public void render(int v, a a0) {
        A.checkNotNullParameter(a0, "adapter");
        this.b.vLine.setVisibility((v == 0 ? 8 : 0));
    }
}

