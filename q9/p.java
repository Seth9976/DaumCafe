package Q9;

import Ib.u1;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.A;

public final class p extends q {
    public static final int $stable;
    public static final o Companion;
    public final u1 b;

    static {
        p.Companion = new o(null);
        p.$stable = 8;
    }

    public p(u1 u10) {
        A.checkNotNullParameter(u10, "binding");
        ConstraintLayout constraintLayout0 = u10.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0, null);
        this.b = u10;
    }

    public final u1 getBinding() {
        return this.b;
    }
}

