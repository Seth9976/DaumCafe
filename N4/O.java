package N4;

import java.util.ArrayList;
import java.util.Collection;

public final class o implements c {
    public final Collection b;

    public o(Collection collection0) {
        super();
        this.b = collection0;
    }

    @Override  // N4.c
    public final Object then(j j0) {
        Object object0 = new ArrayList();
        for(Object object1: this.b) {
            ((ArrayList)object0).add(((j)object1).getResult());
        }
        return object0;
    }
}

