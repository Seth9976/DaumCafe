package androidx.navigation.compose;

import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.navigation.s;
import java.util.List;

public final class i implements C {
    public final boolean b;
    public final List c;
    public final s d;

    public i(s s0, boolean z, List list0) {
        super();
        this.b = z;
        this.c = list0;
        this.d = s0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        androidx.navigation.compose.DialogHostKt.PopulateVisibleList.1.1.1.invoke$lambda$0(this.b, this.c, this.d, f0, lifecycle$Event0);
    }
}

