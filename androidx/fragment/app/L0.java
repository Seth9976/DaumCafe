package androidx.fragment.app;

public final class l0 implements G0 {
    public final J b;

    public l0(J j0) {
        super();
        this.b = j0;
    }

    @Override  // androidx.fragment.app.G0
    public void onAttachFragment(A0 a00, J j0) {
        this.b.onAttachFragment(j0);
    }
}

