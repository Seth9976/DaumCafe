package m0;

public final class x extends A {
    public String f;

    @Override  // m0.A
    public void setProperty(M m0, float f) {
        m0.setValue(m0.getId(this.f), this.get(f));
    }
}

