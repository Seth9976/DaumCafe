package w2;

public final class h {
    public float a;
    public int b;

    public h() {
        super();
    }

    public void add(float f) {
        float f1 = this.a + f;
        this.a = f1;
        int v = this.b + 1;
        this.b = v;
        if(v == 0x7FFFFFFF) {
            this.a = f1 / 2.0f;
            this.b = 0x3FFFFFFF;
        }
    }

    public float getMean() {
        return this.b == 0 ? 0.0f : this.a / ((float)this.b);
    }
}

