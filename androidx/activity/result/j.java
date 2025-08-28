package androidx.activity.result;

import androidx.lifecycle.C;
import androidx.lifecycle.y;
import java.util.ArrayList;
import kotlin.jvm.internal.A;

public final class j {
    public final y a;
    public final ArrayList b;

    public j(y y0) {
        A.checkNotNullParameter(y0, "lifecycle");
        super();
        this.a = y0;
        this.b = new ArrayList();
    }

    public final void addObserver(C c0) {
        A.checkNotNullParameter(c0, "observer");
        this.a.addObserver(c0);
        this.b.add(c0);
    }

    public final void clearObservers() {
        ArrayList arrayList0 = this.b;
        for(Object object0: arrayList0) {
            this.a.removeObserver(((C)object0));
        }
        arrayList0.clear();
    }

    public final y getLifecycle() {
        return this.a;
    }
}

