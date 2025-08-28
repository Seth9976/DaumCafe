package M0;

import androidx.compose.ui.platform.z1;
import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class c {
    public final ArrayList a;

    public c() {
        super();
        this.a = new ArrayList();
    }

    public final void addListener(b b0) {
        A.checkNotNullParameter(b0, "listener");
        this.a.add(b0);
    }

    public final void onRelease() {
        ArrayList arrayList0 = this.a;
        for(int v = h0.getLastIndex(arrayList0); -1 < v; --v) {
            ((z1)(((b)arrayList0.get(v)))).onRelease();
        }
    }

    public final void removeListener(b b0) {
        A.checkNotNullParameter(b0, "listener");
        this.a.remove(b0);
    }
}

