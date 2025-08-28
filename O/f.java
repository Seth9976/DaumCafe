package O;

public final class f {
    public static final int $stable = 8;
    public float a;
    public float b;
    public float c;
    public float d;

    public f(float f, float f1, float f2, float f3) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
    }

    public final boolean contains-k-4lQ0M(long v) {
        return i.getX-impl(v) >= this.a && i.getX-impl(v) < this.c && i.getY-impl(v) >= this.b && i.getY-impl(v) < this.d;
    }

    public final float getBottom() {
        return this.d;
    }

    public final float getHeight() {
        return this.getBottom() - this.getTop();
    }

    public final float getLeft() {
        return this.a;
    }

    public final float getRight() {
        return this.c;
    }

    public final long getSize-NH-jbRc() {
        return s.Size(this.getRight() - this.getLeft(), this.getBottom() - this.getTop());
    }

    public final float getTop() {
        return this.b;
    }

    public final float getWidth() {
        return this.getRight() - this.getLeft();
    }

    public final void intersect(float f, float f1, float f2, float f3) {
        this.a = Math.max(f, this.a);
        this.b = Math.max(f1, this.b);
        this.c = Math.min(f2, this.c);
        this.d = Math.min(f3, this.d);
    }

    public final boolean isEmpty() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final void set(float f, float f1, float f2, float f3) {
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
    }

    public final void setBottom(float f) {
        this.d = f;
    }

    public final void setLeft(float f) {
        this.a = f;
    }

    public final void setRight(float f) {
        this.c = f;
    }

    public final void setTop(float f) {
        this.b = f;
    }

    @Override
    public String toString() {
        return "MutableRect(" + d.toStringAsFixed(this.a, 1) + ", " + d.toStringAsFixed(this.b, 1) + ", " + d.toStringAsFixed(this.c, 1) + ", " + d.toStringAsFixed(this.d, 1) + ')';
    }
}

