package a3;

public final class a implements d {
    public final h a;

    public a(h h0) {
        super();
        this.a = h0;
    }

    @Override  // a3.d
    public void onHandleGrabbed() {
        this.a.show();
    }

    @Override  // a3.d
    public void onHandleReleased() {
        this.a.hide();
    }

    @Override  // a3.d
    public void onScrollFinished() {
    }

    @Override  // a3.d
    public void onScrollStarted() {
    }
}

