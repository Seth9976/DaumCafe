package q2;

import androidx.core.util.g;

public final class i {
    public Object a;
    public Object b;

    public i() {
        super();
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof g)) {
            return false;
        }
        Object object1 = ((g)object0).first;
        if(object1 == this.a || object1 != null && object1.equals(this.a)) {
            Object object2 = ((g)object0).second;
            return object2 == this.b || object2 != null && object2.equals(this.b);
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        Object object0 = this.b;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v1 ^ v;
    }

    public void set(Object object0, Object object1) {
        this.a = object0;
        this.b = object1;
    }

    @Override
    public String toString() {
        return "Pair{" + this.a + " " + this.b + "}";
    }
}

