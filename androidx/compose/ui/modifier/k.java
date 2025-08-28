package androidx.compose.ui.modifier;

import androidx.compose.runtime.N1;
import androidx.compose.runtime.snapshots.B;
import kotlin.Pair;
import kotlin.collections.G0;

public final class k extends f {
    public static final int $stable;
    public final B a;

    public k(Pair pair0, Pair[] arr_pair) {
        super(null);
        B b0 = N1.mutableStateMapOf();
        this.a = b0;
        b0.put(pair0.getFirst(), pair0.getSecond());
        b0.putAll(G0.toMap(arr_pair));
    }

    @Override  // androidx.compose.ui.modifier.f
    public boolean contains$ui_release(c c0) {
        return this.a.containsKey(c0);
    }

    @Override  // androidx.compose.ui.modifier.f
    public Object get$ui_release(c c0) {
        Object object0 = this.a.get(c0);
        return object0 == null ? null : object0;
    }

    @Override  // androidx.compose.ui.modifier.f
    public void set$ui_release(c c0, Object object0) {
        this.a.put(c0, object0);
    }
}

