package androidx.databinding;

public class a implements o {
    private transient F mCallbacks;

    public a() {
        super();
    }

    @Override  // androidx.databinding.o
    public void addOnPropertyChangedCallback(n n0) {
        __monitor_enter(this);
        try {
            if(this.mCallbacks == null) {
                this.mCallbacks = new F();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        this.mCallbacks.add(n0);
    }

    public void notifyChange() {
        __monitor_enter(this);
        F f0 = this.mCallbacks;
        if(f0 == null) {
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
        f0.notifyCallbacks(this, 0, null);
    }

    public void notifyPropertyChanged(int v) {
        __monitor_enter(this);
        F f0 = this.mCallbacks;
        if(f0 == null) {
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
        f0.notifyCallbacks(this, v, null);
    }

    @Override  // androidx.databinding.o
    public void removeOnPropertyChangedCallback(n n0) {
        __monitor_enter(this);
        F f0 = this.mCallbacks;
        if(f0 == null) {
            __monitor_exit(this);
            return;
        }
        __monitor_exit(this);
        f0.remove(n0);
    }
}

