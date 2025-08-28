package m3;

import java.util.HashMap;
import java.util.Map;
import p3.a;

public final class b extends i {
    public final a a;
    public final HashMap b;

    public b(a a0, HashMap hashMap0) {
        super();
        if(a0 == null) {
            throw new NullPointerException("Null clock");
        }
        this.a = a0;
        if(hashMap0 == null) {
            throw new NullPointerException("Null values");
        }
        this.b = hashMap0;
    }

    @Override  // m3.i
    public final a a() {
        return this.a;
    }

    @Override  // m3.i
    public final Map b() {
        return this.b;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof i) {
            a a0 = ((i)object0).a();
            if(this.a.equals(a0)) {
                Map map0 = ((i)object0).b();
                return this.b.equals(map0);
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode();
    }

    @Override
    public String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}

