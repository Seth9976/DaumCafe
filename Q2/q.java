package Q2;

import D0.c;
import W2.t;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import com.bumptech.glide.u;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class q implements x {
    public final A0 a;
    public final c b;

    public q(c c0, A0 a00) {
        super();
        this.b = c0;
        this.a = a00;
    }

    public final void a(A0 a00, HashSet hashSet0) {
        List list0 = a00.getFragments();
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            J j0 = (J)list0.get(v1);
            this.a(j0.getChildFragmentManager(), hashSet0);
            this.b.getClass();
            t.assertMainThread();
            u u0 = (u)((HashMap)this.b.a).get(j0.getLifecycle());
            if(u0 != null) {
                hashSet0.add(u0);
            }
        }
    }

    @Override  // Q2.x
    public Set getDescendants() {
        Set set0 = new HashSet();
        this.a(this.a, ((HashSet)set0));
        return set0;
    }
}

