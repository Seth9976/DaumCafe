package Q9;

import Ib.s1;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class w {
    public w(s s0) {
        super();
    }

    public final x create(ViewGroup viewGroup0) {
        s1 s10 = s1.inflate(LayoutInflater.from((viewGroup0 == null ? null : viewGroup0.getContext())), viewGroup0, false);
        A.checkNotNullExpressionValue(s10, "inflate(...)");
        return new x(s10, null);
    }
}

