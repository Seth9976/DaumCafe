package androidx.savedstate;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.A;

public final class c implements g {
    public final LinkedHashSet a;

    public c(h h0) {
        A.checkNotNullParameter(h0, "registry");
        super();
        this.a = new LinkedHashSet();
        h0.registerSavedStateProvider("androidx.savedstate.Restarter", this);
    }

    public final void add(String s) {
        A.checkNotNullParameter(s, "className");
        this.a.add(s);
    }

    @Override  // androidx.savedstate.g
    public Bundle saveState() {
        Bundle bundle0 = new Bundle();
        bundle0.putStringArrayList("classes_to_restore", new ArrayList(this.a));
        return bundle0;
    }
}

