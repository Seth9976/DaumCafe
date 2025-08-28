package Tc;

import java.util.List;

public final class o implements q {
    public final boolean b;
    public final List c;

    public o(boolean z, List list0) {
        super();
        this.b = z;
        this.c = list0;
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.b;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.c;
    }
}

