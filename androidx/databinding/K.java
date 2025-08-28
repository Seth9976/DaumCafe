package androidx.databinding;

public final class k extends d {
    public void onNotifyCallback(v v0, w w0, int v1, l l0) {
        switch(v1) {
            case 1: {
                v0.onItemRangeChanged(w0, l0.start, l0.count);
                return;
            }
            case 2: {
                v0.onItemRangeInserted(w0, l0.start, l0.count);
                return;
            }
            case 3: {
                v0.onItemRangeMoved(w0, l0.start, l0.to, l0.count);
                return;
            }
            case 4: {
                v0.onItemRangeRemoved(w0, l0.start, l0.count);
                return;
            }
            default: {
                v0.onChanged(w0);
            }
        }
    }

    @Override  // androidx.databinding.d
    public void onNotifyCallback(Object object0, Object object1, int v, Object object2) {
        this.onNotifyCallback(((v)object0), ((w)object1), v, ((l)object2));
    }
}

