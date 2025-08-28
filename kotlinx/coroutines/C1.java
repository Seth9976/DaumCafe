package kotlinx.coroutines;

import kotlinx.coroutines.internal.t;

public abstract class c1 extends L {
    public c1() {
        super();
    }

    public abstract c1 getImmediate();

    @Override  // kotlinx.coroutines.L
    public L limitedParallelism(int v) {
        t.checkParallelism(v);
        return this;
    }

    @Override  // kotlinx.coroutines.L
    public String toString() {
        c1 c11;
        c1 c10 = j0.getMain();
        if(this == c10) {
            return "Dispatchers.Main";
        }
        try {
            c11 = null;
            c11 = c10.getImmediate();
        }
        catch(UnsupportedOperationException unused_ex) {
        }
        String s = this == c11 ? "Dispatchers.Main.immediate" : null;
        return s == null ? Y.getClassSimpleName(this) + '@' + Y.getHexAddress(this) : s;
    }
}

