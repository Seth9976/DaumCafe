package ab;

import Ib.p2;
import Wa.f;
import Ya.a;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;

public final class b extends z1 implements f {
    public static final int $stable = 8;
    public final p2 b;

    public b(p2 p20) {
        A.checkNotNullParameter(p20, "binding");
        super(p20.getRoot());
        this.b = p20;
    }

    @Override  // Wa.f
    public void render(int v, a a0) {
        A.checkNotNullParameter(a0, "adapter");
        boolean z = a0.isFiltered();
        p2 p20 = this.b;
        if(z) {
            p20.llWrapper.setVisibility(8);
            return;
        }
        if(a0.getHeaderCount() == 0) {
            p20.llWrapper.setVisibility(8);
            return;
        }
        p20.llWrapper.setVisibility(0);
    }
}

