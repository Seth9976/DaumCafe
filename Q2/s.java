package Q2;

import java.util.HashSet;
import java.util.Set;

public final class s implements x {
    public final t a;

    public s(t t0) {
        super();
        this.a = t0;
    }

    @Override  // Q2.x
    public Set getDescendants() {
        Set set0 = this.a.a();
        Set set1 = new HashSet(set0.size());
        for(Object object0: set0) {
            t t0 = (t)object0;
            if(t0.getRequestManager() != null) {
                ((HashSet)set1).add(t0.getRequestManager());
            }
        }
        return set1;
    }

    @Override
    public String toString() {
        return super.toString() + "{fragment=" + this.a + "}";
    }
}

