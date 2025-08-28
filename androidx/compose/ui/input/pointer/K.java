package androidx.compose.ui.input.pointer;

import androidx.collection.G;
import androidx.collection.c0;
import androidx.compose.runtime.collection.e;
import androidx.compose.ui.layout.N;

public class k {
    public static final int $stable;
    public final e a;

    static {
        k.$stable = e.$stable;
    }

    public k() {
        super();
        this.a = new e(new j[16], 0);
    }

    public boolean buildCache(G g0, N n0, g g1, boolean z) {
        e e0 = this.a;
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            boolean z1 = false;
            do {
                z1 = ((j)arr_object[v1]).buildCache(g0, n0, g1, z) || z1;
                ++v1;
            }
            while(v1 < v);
            return z1;
        }
        return false;
    }

    public void cleanUpHits(g g0) {
        e e0 = this.a;
        for(int v = e0.getSize() - 1; -1 < v; --v) {
            if(((j)e0.getContent()[v]).getPointerIds().isEmpty()) {
                e0.removeAt(v);
            }
        }
    }

    public final void clear() {
        this.a.clear();
    }

    public void dispatchCancel() {
        e e0 = this.a;
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            while(true) {
                ((j)arr_object[v1]).dispatchCancel();
                ++v1;
                if(v1 >= v) {
                    break;
                }
            }
        }
    }

    public boolean dispatchFinalEventPass(g g0) {
        e e0 = this.a;
        int v = e0.getSize();
        boolean z = false;
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            boolean z1 = false;
            do {
                z1 = ((j)arr_object[v1]).dispatchFinalEventPass(g0) || z1;
                ++v1;
            }
            while(v1 < v);
            z = z1;
        }
        this.cleanUpHits(g0);
        return z;
    }

    public boolean dispatchMainEventPass(G g0, N n0, g g1, boolean z) {
        e e0 = this.a;
        int v = e0.getSize();
        if(v > 0) {
            Object[] arr_object = e0.getContent();
            int v1 = 0;
            boolean z1 = false;
            do {
                z1 = ((j)arr_object[v1]).dispatchMainEventPass(g0, n0, g1, z) || z1;
                ++v1;
            }
            while(v1 < v);
            return z1;
        }
        return false;
    }

    public final e getChildren() {
        return this.a;
    }

    public final void removeDetachedPointerInputModifierNodes() {
        int v = 0;
        while(true) {
            e e0 = this.a;
            if(v >= e0.getSize()) {
                break;
            }
            j j0 = (j)e0.getContent()[v];
            if(j0.getModifierNode().isAttached()) {
                ++v;
                j0.removeDetachedPointerInputModifierNodes();
            }
            else {
                j0.dispatchCancel();
                e0.removeAt(v);
            }
        }
    }

    public void removeInvalidPointerIdsAndChanges(long v, c0 c00) {
        e e0 = this.a;
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            int v2 = 0;
            while(true) {
                ((j)arr_object[v2]).removeInvalidPointerIdsAndChanges(v, c00);
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
    }
}

