package b5;

public final class i {
    public static final float INVALID_RADIUS = 3.402823E+38f;
    public float centerX;
    public float centerY;
    public float radius;

    public i(float f, float f1, float f2) {
        super();
        this.centerX = f;
        this.centerY = f1;
        this.radius = f2;
    }

    public i(i i0) {
        this(i0.centerX, i0.centerY, i0.radius);
    }

    public boolean isInvalid() {
        return this.radius == 3.402823E+38f;
    }

    public void set(float f, float f1, float f2) {
        this.centerX = f;
        this.centerY = f1;
        this.radius = f2;
    }

    public void set(i i0) {
        this.set(i0.centerX, i0.centerY, i0.radius);
    }
}

