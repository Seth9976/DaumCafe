package n2;

import android.graphics.Path;
import java.util.ArrayList;
import w2.j;

public final class c {
    public final ArrayList a;

    public c() {
        super();
        this.a = new ArrayList();
    }

    public void apply(Path path0) {
        ArrayList arrayList0 = this.a;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            j.applyTrimPathIfNeeded(path0, ((x)arrayList0.get(v)));
        }
    }
}

