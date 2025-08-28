package x2;

public final class b {
    public float a;
    public float b;
    public Object c;
    public Object d;
    public float e;
    public float f;
    public float g;

    public b() {
        super();
    }

    public float getEndFrame() {
        return this.b;
    }

    public Object getEndValue() {
        return this.d;
    }

    public float getInterpolatedKeyframeProgress() {
        return this.f;
    }

    public float getLinearKeyframeProgress() {
        return this.e;
    }

    public float getOverallProgress() {
        return this.g;
    }

    public float getStartFrame() {
        return this.a;
    }

    public Object getStartValue() {
        return this.c;
    }

    public b set(float f, float f1, Object object0, Object object1, float f2, float f3, float f4) {
        this.a = f;
        this.b = f1;
        this.c = object0;
        this.d = object1;
        this.e = f2;
        this.f = f3;
        this.g = f4;
        return this;
    }
}

