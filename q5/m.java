package q5;

public final class m extends d {
    public final float a;

    public m() {
        super();
        this.a = -1.0f;
    }

    @Deprecated
    public m(float f) {
        super();
        this.a = f;
    }

    @Override  // q5.d
    public void getCornerPath(D d0, float f, float f1, float f2) {
        d0.reset(0.0f, f2 * f1, 180.0f, 180.0f - f);
        float f3 = f2 * 2.0f * f1;
        d0.addArc(0.0f, 0.0f, f3, f3, 180.0f, f);
    }
}

