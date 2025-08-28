package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.collection.e;

public final class m {
    public static final int $stable;
    public final e a;

    static {
        m.$stable = e.$stable;
    }

    public m() {
        super();
        this.a = new e(new l[16], 0);
    }

    public final l addInterval(int v, int v1) {
        l l0 = new l(v, v1);
        this.a.add(l0);
        return l0;
    }

    public final int getEnd() {
        e e0 = this.a;
        int v = ((l)e0.first()).getEnd();
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            int v2 = 0;
            while(true) {
                l l0 = (l)arr_object[v2];
                if(l0.getEnd() > v) {
                    v = l0.getEnd();
                }
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
        return v;
    }

    public final int getStart() {
        e e0 = this.a;
        int v = ((l)e0.first()).getStart();
        int v1 = e0.getSize();
        if(v1 > 0) {
            Object[] arr_object = e0.getContent();
            int v2 = 0;
            while(true) {
                l l0 = (l)arr_object[v2];
                if(l0.getStart() < v) {
                    v = l0.getStart();
                }
                ++v2;
                if(v2 >= v1) {
                    break;
                }
            }
        }
        if(v < 0) {
            throw new IllegalArgumentException("negative minIndex");
        }
        return v;
    }

    public final boolean hasIntervals() {
        return this.a.isNotEmpty();
    }

    public final void removeInterval(l l0) {
        this.a.remove(l0);
    }
}

