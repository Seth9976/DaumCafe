package H1;

public final class u implements H {
    public final Runnable b;

    public u(Runnable runnable0) {
        super();
        this.b = runnable0;
    }

    @Override  // H1.H
    public void onTransitionCancel(I i0) {
    }

    @Override  // H1.H
    public void onTransitionEnd(I i0) {
        this.b.run();
    }

    @Override  // H1.H
    public void onTransitionPause(I i0) {
    }

    @Override  // H1.H
    public void onTransitionResume(I i0) {
    }

    @Override  // H1.H
    public void onTransitionStart(I i0) {
    }
}

