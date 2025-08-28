package q5;

public final class h implements o {
    public final float a;

    public h(float f) {
        super();
        this.a = f;
    }

    @Override  // q5.o
    public c apply(c c0) {
        return !(c0 instanceof l) ? new b(this.a, c0) : c0;
    }
}

