package n3;

import I7.a;
import com.google.android.datatransport.runtime.dagger.internal.b;

public final class s implements b {
    public final a a;
    public final a b;
    public final a c;
    public final a d;
    public final a e;

    public s(a a0, a a1, a a2, a a3, a a4) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = a2;
        this.d = a3;
        this.e = a4;
    }

    public static s create(a a0, a a1, a a2, a a3, a a4) {
        return new s(a0, a1, a2, a3, a4);
    }

    @Override  // com.google.android.datatransport.runtime.dagger.internal.b
    public Object get() {
        return this.get();
    }

    public r get() {
        return s.newInstance(((p3.a)this.a.get()), ((p3.a)this.b.get()), this.c.get(), this.d.get(), this.e);
    }

    public static r newInstance(p3.a a0, p3.a a1, Object object0, Object object1, a a2) {
        return new r(a0, a1, ((e)object0), ((v)object1), a2);
    }
}

