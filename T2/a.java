package t2;

public final class a implements o2.a {
    public final c a;

    public a(c c0) {
        super();
        this.a = c0;
    }

    @Override  // o2.a
    public final void onValueChanged() {
        c c0 = this.a;
        boolean z = c0.s.getFloatValue() == 1.0f;
        if(z != c0.x) {
            c0.x = z;
            c0.p.invalidateSelf();
        }
    }
}

