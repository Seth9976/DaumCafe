package Y5;

import V5.d;
import V5.h;
import com.google.firebase.encoders.EncodingException;

public final class j implements h {
    public boolean a;
    public boolean b;
    public d c;
    public final g d;

    public j(g g0) {
        super();
        this.a = false;
        this.b = false;
        this.d = g0;
    }

    public final void a() {
        if(this.a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    @Override  // V5.h
    public h add(double f) {
        this.a();
        this.d.b(this.c, f, this.b);
        return this;
    }

    @Override  // V5.h
    public h add(float f) {
        this.a();
        this.d.c(this.c, f, this.b);
        return this;
    }

    @Override  // V5.h
    public h add(int v) {
        this.a();
        this.d.d(this.c, v, this.b);
        return this;
    }

    @Override  // V5.h
    public h add(long v) {
        this.a();
        this.d.e(this.c, v, this.b);
        return this;
    }

    @Override  // V5.h
    public h add(String s) {
        this.a();
        this.d.a(this.c, s, this.b);
        return this;
    }

    @Override  // V5.h
    public h add(boolean z) {
        this.a();
        this.d.d(this.c, ((int)z), this.b);
        return this;
    }

    @Override  // V5.h
    public h add(byte[] arr_b) {
        this.a();
        this.d.a(this.c, arr_b, this.b);
        return this;
    }
}

