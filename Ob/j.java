package ob;

import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    public final m getInstance(O o0, k k0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(k0, "onActionListener");
        return new m(o0, k0, null);
    }
}

