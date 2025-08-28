package c3;

import com.google.android.datatransport.Priority;

public final class a extends d {
    public final Integer a;
    public final Object b;
    public final Priority c;
    public final e d;

    public a(Integer integer0, Object object0, Priority priority0, e e0) {
        super();
        this.a = integer0;
        if(object0 == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = object0;
        if(priority0 == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = priority0;
        this.d = e0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof d) {
            Integer integer0 = this.a;
            if(integer0 != null) {
                if(integer0.equals(((d)object0).getCode())) {
                label_8:
                    Object object1 = ((d)object0).getPayload();
                    if(this.b.equals(object1)) {
                        Priority priority0 = ((d)object0).getPriority();
                        if(this.c.equals(priority0)) {
                            return this.d == null ? ((d)object0).getProductData() == null : this.d.equals(((d)object0).getProductData());
                        }
                    }
                }
            }
            else if(((d)object0).getCode() == null) {
                goto label_8;
            }
            return false;
        }
        return false;
    }

    @Override  // c3.d
    public Integer getCode() {
        return this.a;
    }

    @Override  // c3.d
    public Object getPayload() {
        return this.b;
    }

    @Override  // c3.d
    public Priority getPriority() {
        return this.c;
    }

    @Override  // c3.d
    public e getProductData() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b.hashCode();
        int v3 = this.c.hashCode();
        e e0 = this.d;
        if(e0 != null) {
            v = e0.hashCode();
        }
        return v ^ (((v1 ^ 1000003) * 1000003 ^ v2) * 1000003 ^ v3) * 1000003;
    }

    @Override
    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + "}";
    }
}

