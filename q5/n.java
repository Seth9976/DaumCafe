package q5;

public final class n {
    public d a;
    public d b;
    public d c;
    public d d;
    public c e;
    public c f;
    public c g;
    public c h;
    public f i;
    public f j;
    public f k;
    public f l;

    public n() {
        super();
        this.a = new m();
        this.b = new m();
        this.c = new m();
        this.d = new m();
        this.e = new a(0.0f);
        this.f = new a(0.0f);
        this.g = new a(0.0f);
        this.h = new a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
    }

    public n(p p0) {
        super();
        this.a = new m();
        this.b = new m();
        this.c = new m();
        this.d = new m();
        this.e = new a(0.0f);
        this.f = new a(0.0f);
        this.g = new a(0.0f);
        this.h = new a(0.0f);
        this.i = new f();
        this.j = new f();
        this.k = new f();
        this.l = new f();
        this.a = p0.a;
        this.b = p0.b;
        this.c = p0.c;
        this.d = p0.d;
        this.e = p0.e;
        this.f = p0.f;
        this.g = p0.g;
        this.h = p0.h;
        this.i = p0.i;
        this.j = p0.j;
        this.k = p0.k;
        this.l = p0.l;
    }

    public static float a(d d0) {
        if(d0 instanceof m) {
            return ((m)d0).a;
        }
        return d0 instanceof e ? ((e)d0).a : -1.0f;
    }

    public p build() {
        p p0 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        p0.a = this.a;
        p0.b = this.b;
        p0.c = this.c;
        p0.d = this.d;
        p0.e = this.e;
        p0.f = this.f;
        p0.g = this.g;
        p0.h = this.h;
        p0.i = this.i;
        p0.j = this.j;
        p0.k = this.k;
        p0.l = this.l;
        return p0;
    }

    public n setAllCornerSizes(float f) {
        return this.setTopLeftCornerSize(f).setTopRightCornerSize(f).setBottomRightCornerSize(f).setBottomLeftCornerSize(f);
    }

    public n setAllCornerSizes(c c0) {
        return this.setTopLeftCornerSize(c0).setTopRightCornerSize(c0).setBottomRightCornerSize(c0).setBottomLeftCornerSize(c0);
    }

    public n setAllCorners(int v, float f) {
        return this.setAllCorners(k.a(v)).setAllCornerSizes(f);
    }

    public n setAllCorners(d d0) {
        return this.setTopLeftCorner(d0).setTopRightCorner(d0).setBottomRightCorner(d0).setBottomLeftCorner(d0);
    }

    public n setAllEdges(f f0) {
        return this.setLeftEdge(f0).setTopEdge(f0).setRightEdge(f0).setBottomEdge(f0);
    }

    public n setBottomEdge(f f0) {
        this.k = f0;
        return this;
    }

    public n setBottomLeftCorner(int v, float f) {
        return this.setBottomLeftCorner(k.a(v)).setBottomLeftCornerSize(f);
    }

    public n setBottomLeftCorner(int v, c c0) {
        return this.setBottomLeftCorner(k.a(v)).setBottomLeftCornerSize(c0);
    }

    public n setBottomLeftCorner(d d0) {
        this.d = d0;
        float f = n.a(d0);
        if(f != -1.0f) {
            this.setBottomLeftCornerSize(f);
        }
        return this;
    }

    public n setBottomLeftCornerSize(float f) {
        this.h = new a(f);
        return this;
    }

    public n setBottomLeftCornerSize(c c0) {
        this.h = c0;
        return this;
    }

    public n setBottomRightCorner(int v, float f) {
        return this.setBottomRightCorner(k.a(v)).setBottomRightCornerSize(f);
    }

    public n setBottomRightCorner(int v, c c0) {
        return this.setBottomRightCorner(k.a(v)).setBottomRightCornerSize(c0);
    }

    public n setBottomRightCorner(d d0) {
        this.c = d0;
        float f = n.a(d0);
        if(f != -1.0f) {
            this.setBottomRightCornerSize(f);
        }
        return this;
    }

    public n setBottomRightCornerSize(float f) {
        this.g = new a(f);
        return this;
    }

    public n setBottomRightCornerSize(c c0) {
        this.g = c0;
        return this;
    }

    public n setLeftEdge(f f0) {
        this.l = f0;
        return this;
    }

    public n setRightEdge(f f0) {
        this.j = f0;
        return this;
    }

    public n setTopEdge(f f0) {
        this.i = f0;
        return this;
    }

    public n setTopLeftCorner(int v, float f) {
        return this.setTopLeftCorner(k.a(v)).setTopLeftCornerSize(f);
    }

    public n setTopLeftCorner(int v, c c0) {
        return this.setTopLeftCorner(k.a(v)).setTopLeftCornerSize(c0);
    }

    public n setTopLeftCorner(d d0) {
        this.a = d0;
        float f = n.a(d0);
        if(f != -1.0f) {
            this.setTopLeftCornerSize(f);
        }
        return this;
    }

    public n setTopLeftCornerSize(float f) {
        this.e = new a(f);
        return this;
    }

    public n setTopLeftCornerSize(c c0) {
        this.e = c0;
        return this;
    }

    public n setTopRightCorner(int v, float f) {
        return this.setTopRightCorner(k.a(v)).setTopRightCornerSize(f);
    }

    public n setTopRightCorner(int v, c c0) {
        return this.setTopRightCorner(k.a(v)).setTopRightCornerSize(c0);
    }

    public n setTopRightCorner(d d0) {
        this.b = d0;
        float f = n.a(d0);
        if(f != -1.0f) {
            this.setTopRightCornerSize(f);
        }
        return this;
    }

    public n setTopRightCornerSize(float f) {
        this.f = new a(f);
        return this;
    }

    public n setTopRightCornerSize(c c0) {
        this.f = c0;
        return this;
    }
}

