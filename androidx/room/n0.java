package androidx.room;

import Ab.k;
import java.util.Set;
import kotlin.jvm.internal.A;
import s.a;

public final class n0 extends x {
    public final o0 b;

    public n0(String[] arr_s, o0 o00) {
        this.b = o00;
        super(arr_s);
    }

    @Override  // androidx.room.x
    public void onInvalidated(Set set0) {
        A.checkNotNullParameter(set0, "tables");
        a.getInstance().executeOnMainThread(new k(this.b, 15));
    }
}

