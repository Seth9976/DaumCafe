package O0;

import G0.u;
import androidx.collection.A0;

public final class b implements f {
    public u get(A0 a00, int v) {
        return (u)a00.valueAt(v);
    }

    @Override  // O0.f
    public Object get(Object object0, int v) {
        return this.get(((A0)object0), v);
    }

    public int size(A0 a00) {
        return a00.size();
    }

    @Override  // O0.f
    public int size(Object object0) {
        return this.size(((A0)object0));
    }
}

