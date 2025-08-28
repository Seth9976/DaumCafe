package I2;

import java.util.HashMap;
import java.util.List;

public final class a0 {
    public final HashMap a;

    public a0() {
        super();
        this.a = new HashMap();
    }

    public void clear() {
        this.a.clear();
    }

    public List get(Class class0) {
        Z z0 = (Z)this.a.get(class0);
        return z0 == null ? null : z0.a;
    }

    public void put(Class class0, List list0) {
        Z z0 = new Z(list0);
        if(((Z)this.a.put(class0, z0)) != null) {
            throw new IllegalStateException("Already cached loaders for model: " + class0);
        }
    }
}

