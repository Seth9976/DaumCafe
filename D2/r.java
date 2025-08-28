package D2;

import W2.d;
import java.security.MessageDigest;

public final class r implements m {
    public final d a;

    public r() {
        super();
        this.a = new d();
    }

    // 去混淆评级： 低(20)
    @Override  // D2.m
    public boolean equals(Object object0) {
        return object0 instanceof r ? this.a.equals(((r)object0).a) : false;
    }

    // 去混淆评级： 低(20)
    public Object get(q q0) {
        return this.a.containsKey(q0) ? this.a.get(q0) : q0.getDefaultValue();
    }

    @Override  // D2.m
    public int hashCode() {
        return this.a.hashCode();
    }

    public void putAll(r r0) {
        this.a.putAll(r0.a);
    }

    public r remove(q q0) {
        this.a.remove(q0);
        return this;
    }

    public r set(q q0, Object object0) {
        this.a.put(q0, object0);
        return this;
    }

    @Override
    public String toString() {
        return "Options{values=" + this.a + '}';
    }

    @Override  // D2.m
    public void updateDiskCacheKey(MessageDigest messageDigest0) {
        for(int v = 0; true; ++v) {
            d d0 = this.a;
            if(v >= d0.size()) {
                break;
            }
            ((q)d0.keyAt(v)).update(d0.valueAt(v), messageDigest0);
        }
    }
}

