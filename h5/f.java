package H5;

import I5.g;
import N4.c;
import N4.j;

public final class f implements c {
    @Override  // N4.c
    public Object then(j j0) {
        if(!j0.isSuccessful()) {
            g.getLogger().e("Error fetching settings.", j0.getException());
        }
        return null;
    }
}

