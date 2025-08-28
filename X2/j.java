package X2;

public final class j extends k {
    public volatile boolean a;

    @Override  // X2.k
    public void setRecycled(boolean z) {
        this.a = z;
    }

    @Override  // X2.k
    public void throwIfRecycled() {
        if(this.a) {
            throw new IllegalStateException("Already released");
        }
    }
}

