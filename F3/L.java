package f3;

import c3.c;
import c3.d;
import c3.f;

public final class l extends C {
    public final E a;
    public final String b;
    public final d c;
    public final f d;
    public final c e;

    public l(E e0, String s, d d0, f f0, c c0) {
        super();
        this.a = e0;
        this.b = s;
        this.c = d0;
        this.d = f0;
        this.e = c0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof C) {
            E e0 = ((C)object0).getTransportContext();
            if(this.a.equals(e0)) {
                String s = ((C)object0).getTransportName();
                if(this.b.equals(s) && this.c.equals(((l)(((C)object0))).c) && this.d.equals(((l)(((C)object0))).d)) {
                    c c0 = ((C)object0).getEncoding();
                    return this.e.equals(c0);
                }
            }
            return false;
        }
        return false;
    }

    @Override  // f3.C
    public c getEncoding() {
        return this.e;
    }

    @Override  // f3.C
    public E getTransportContext() {
        return this.a;
    }

    @Override  // f3.C
    public String getTransportName() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003 ^ this.d.hashCode()) * 1000003 ^ this.e.hashCode();
    }

    @Override
    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }
}

