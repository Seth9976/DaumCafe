package t4;

import com.google.android.gms.common.api.h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import u4.A;
import u4.j;

public final class Q extends V {
    public final ArrayList c;
    public final W d;

    public Q(W w0, ArrayList arrayList0) {
        this.d = w0;
        super(w0);
        this.c = arrayList0;
    }

    @Override  // t4.V
    public final void zaa() {
        Set set0;
        W w0 = this.d;
        e0 e00 = w0.a.n;
        i0 i00 = w0.a;
        j j0 = w0.r;
        if(j0 == null) {
            set0 = Collections.emptySet();
        }
        else {
            HashSet hashSet0 = new HashSet(j0.getRequiredScopes());
            Map map0 = j0.zad();
            for(Object object0: map0.keySet()) {
                com.google.android.gms.common.api.j j1 = (com.google.android.gms.common.api.j)object0;
                if(!i00.g.containsKey(j1.zab())) {
                    hashSet0.addAll(((A)map0.get(j1)).zaa);
                }
            }
            set0 = hashSet0;
        }
        e00.p = set0;
        ArrayList arrayList0 = this.c;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((h)arrayList0.get(v1)).getRemoteService(w0.o, i00.n.p);
        }
    }
}

