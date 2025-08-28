package androidx.lifecycle;

public final class g0 implements j0 {
    public final h0 a;

    public g0(h0 h00) {
        super();
        this.a = h00;
    }

    @Override  // androidx.lifecycle.j0
    public void onCreate() {
    }

    @Override  // androidx.lifecycle.j0
    public void onResume() {
        this.a.activityResumed$lifecycle_process_release();
    }

    @Override  // androidx.lifecycle.j0
    public void onStart() {
        this.a.activityStarted$lifecycle_process_release();
    }
}

