package dev.chrisbanes.haze;

import androidx.compose.runtime.N1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import kotlin.jvm.internal.A;

public final class h {
    public static final int $stable;
    public final SnapshotStateList a;

    public h() {
        super();
        this.a = N1.mutableStateListOf();
    }

    public final List getAreas() {
        return this.a.toList();
    }

    public final void registerArea(c c0) {
        A.checkNotNullParameter(c0, "area");
        this.a.add(c0);
    }

    public final void unregisterArea(c c0) {
        A.checkNotNullParameter(c0, "area");
        this.a.remove(c0);
    }
}

