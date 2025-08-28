package androidx.compose.ui.platform;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.sequences.t;

public final class w1 implements t {
    public static final int $stable = 8;
    public final ArrayList a;

    public w1() {
        super();
        this.a = new ArrayList();
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return this.a.iterator();
    }

    public final void set(String s, Object object0) {
        v1 v10 = new v1(s, object0);
        this.a.add(v10);
    }
}

