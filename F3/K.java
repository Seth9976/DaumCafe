package f3;

import c3.c;
import c3.d;
import c3.f;

public final class k extends B {
    public E a;
    public String b;
    public d c;
    public f d;
    public c e;

    @Override  // f3.B
    public final k a(c c0) {
        if(c0 == null) {
            throw new NullPointerException("Null encoding");
        }
        this.e = c0;
        return this;
    }

    @Override  // f3.B
    public final k b(d d0) {
        if(d0 == null) {
            throw new NullPointerException("Null event");
        }
        this.c = d0;
        return this;
    }

    @Override  // f3.B
    public C build() {
        String s = this.a == null ? " transportContext" : "";
        if(this.b == null) {
            s = s + " transportName";
        }
        if(this.c == null) {
            s = s + " event";
        }
        if(this.d == null) {
            s = s + " transformer";
        }
        if(this.e == null) {
            s = s + " encoding";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new l(this.a, this.b, this.c, this.d, this.e);
    }

    @Override  // f3.B
    public final k c(f f0) {
        if(f0 == null) {
            throw new NullPointerException("Null transformer");
        }
        this.d = f0;
        return this;
    }

    @Override  // f3.B
    public B setTransportContext(E e0) {
        if(e0 == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.a = e0;
        return this;
    }

    @Override  // f3.B
    public B setTransportName(String s) {
        if(s == null) {
            throw new NullPointerException("Null transportName");
        }
        this.b = s;
        return this;
    }
}

