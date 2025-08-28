package androidx.compose.runtime;

import java.util.List;
import kotlin.jvm.internal.s;

public final class c1 {
    public c1(s s0) {
        super();
    }

    public final void adoptAnchoredScopes$runtime_release(C1 c10, List list0, f1 f10) {
        if(!list0.isEmpty()) {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = c10.slot(((d)list0.get(v1)), 0);
                RecomposeScopeImpl recomposeScopeImpl0 = object0 instanceof RecomposeScopeImpl ? ((RecomposeScopeImpl)object0) : null;
                if(recomposeScopeImpl0 != null) {
                    recomposeScopeImpl0.adoptedBy(f10);
                }
            }
        }
    }

    public final boolean hasAnchoredRecomposeScopes$runtime_release(x1 x10, List list0) {
        if(!list0.isEmpty()) {
            int v = list0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                d d0 = (d)list0.get(v1);
                if(x10.ownsAnchor(d0) && x10.slot$runtime_release(x10.anchorIndex(d0), 0) instanceof RecomposeScopeImpl) {
                    return true;
                }
            }
        }
        return false;
    }
}

