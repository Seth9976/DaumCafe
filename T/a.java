package t;

import java.util.HashMap;
import java.util.Map.Entry;

public final class a extends g {
    public final HashMap f;

    public a() {
        super();
        this.f = new HashMap();
    }

    @Override  // t.g
    public final c a(Object object0) {
        return (c)this.f.get(object0);
    }

    public Map.Entry ceil(Object object0) {
        return this.contains(object0) ? ((c)this.f.get(object0)).e : null;
    }

    public boolean contains(Object object0) {
        return this.f.containsKey(object0);
    }

    @Override  // t.g
    public Object putIfAbsent(Object object0, Object object1) {
        c c0 = this.a(object0);
        if(c0 != null) {
            return c0.c;
        }
        HashMap hashMap0 = this.f;
        c c1 = new c(object0, object1);
        ++this.e;
        c c2 = this.c;
        if(c2 == null) {
            this.b = c1;
        }
        else {
            c2.d = c1;
            c1.e = c2;
        }
        this.c = c1;
        hashMap0.put(object0, c1);
        return null;
    }

    @Override  // t.g
    public Object remove(Object object0) {
        Object object1 = super.remove(object0);
        this.f.remove(object0);
        return object1;
    }
}

