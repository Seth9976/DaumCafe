package M2;

public final class h extends f {
    @Override  // M2.f
    public Class getResourceClass() {
        return this.b.getClass();
    }

    @Override  // M2.f
    public int getSize() {
        int v = this.b.getIntrinsicWidth();
        return Math.max(1, this.b.getIntrinsicHeight() * v * 4);
    }

    @Override  // M2.f
    public void recycle() {
    }
}

