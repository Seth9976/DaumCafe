package q5;

public final class e extends d {
    public final float a;

    public e() {
        super();
        this.a = -1.0f;
    }

    @Deprecated
    public e(float f) {
        super();
        this.a = f;
    }

    @Override  // q5.d
    public void getCornerPath(D d0, float f, float f1, float f2) {
        d0.reset(0.0f, f2 * f1, 180.0f, 180.0f - f);
        d0.lineTo(((float)(Math.sin(Math.toRadians(f)) * ((double)f2) * ((double)f1))), ((float)(Math.sin(Math.toRadians(90.0f - f)) * ((double)f2) * ((double)f1))));
    }
}

