package x2;

import o2.f;

public class c {
    public final b a;
    public f b;
    public Object c;

    public c() {
        super();
        this.a = new b();
        this.c = null;
    }

    public c(Object object0) {
        super();
        this.a = new b();
        this.c = object0;
    }

    public Object getValue(b b0) {
        return this.c;
    }

    public final Object getValueInternal(float f, float f1, Object object0, Object object1, float f2, float f3, float f4) {
        return this.getValue(this.a.set(f, f1, object0, object1, f2, f3, f4));
    }

    public final void setAnimation(f f0) {
        this.b = f0;
    }

    public final void setValue(Object object0) {
        this.c = object0;
        f f0 = this.b;
        if(f0 != null) {
            f0.notifyListeners();
        }
    }
}

