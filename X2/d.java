package x2;

public final class d {
    public float a;
    public float b;

    public d() {
        this(1.0f, 1.0f);
    }

    public d(float f, float f1) {
        super();
        this.a = f;
        this.b = f1;
    }

    public boolean equals(float f, float f1) {
        return this.a == f && this.b == f1;
    }

    public float getScaleX() {
        return this.a;
    }

    public float getScaleY() {
        return this.b;
    }

    public void set(float f, float f1) {
        this.a = f;
        this.b = f1;
    }

    @Override
    public String toString() {
        return this.getScaleX() + "x" + this.getScaleY();
    }
}

