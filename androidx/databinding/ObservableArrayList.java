package androidx.databinding;

import java.util.ArrayList;
import java.util.Collection;

public class ObservableArrayList extends ArrayList implements w {
    private transient m mListeners;

    public ObservableArrayList() {
        super();
        this.mListeners = new m();
    }

    @Override
    public void add(int v, Object object0) {
        super.add(v, object0);
        this.notifyAdd(v, 1);
    }

    @Override
    public boolean add(Object object0) {
        super.add(object0);
        this.notifyAdd(this.size() - 1, 1);
        return true;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        boolean z = super.addAll(v, collection0);
        if(z) {
            this.notifyAdd(v, collection0.size());
        }
        return z;
    }

    @Override
    public boolean addAll(Collection collection0) {
        int v = this.size();
        boolean z = super.addAll(collection0);
        if(z) {
            this.notifyAdd(v, this.size() - v);
        }
        return z;
    }

    @Override  // androidx.databinding.w
    public void addOnListChangedCallback(v v0) {
        if(this.mListeners == null) {
            this.mListeners = new m();
        }
        this.mListeners.add(v0);
    }

    @Override
    public void clear() {
        int v = this.size();
        super.clear();
        if(v != 0) {
            this.notifyRemove(0, v);
        }
    }

    private void notifyAdd(int v, int v1) {
        m m0 = this.mListeners;
        if(m0 != null) {
            m0.notifyInserted(this, v, v1);
        }
    }

    private void notifyRemove(int v, int v1) {
        m m0 = this.mListeners;
        if(m0 != null) {
            m0.notifyRemoved(this, v, v1);
        }
    }

    @Override
    public Object remove(int v) {
        Object object0 = super.remove(v);
        this.notifyRemove(v, 1);
        return object0;
    }

    @Override
    public boolean remove(Object object0) {
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.remove(v);
            return true;
        }
        return false;
    }

    @Override  // androidx.databinding.w
    public void removeOnListChangedCallback(v v0) {
        m m0 = this.mListeners;
        if(m0 != null) {
            m0.remove(v0);
        }
    }

    @Override
    public void removeRange(int v, int v1) {
        super.removeRange(v, v1);
        this.notifyRemove(v, v1 - v);
    }

    @Override
    public Object set(int v, Object object0) {
        Object object1 = super.set(v, object0);
        m m0 = this.mListeners;
        if(m0 != null) {
            m0.notifyChanged(this, v, 1);
        }
        return object1;
    }
}

