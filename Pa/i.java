package pa;

import Ib.z2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class i {
    public i(s s0) {
        super();
    }

    public final j create(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        z2 z20 = z2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(z20, "inflate(...)");
        return new j(z20, null);
    }
}

