package M5;

import androidx.compose.animation.j0;

public final class d0 extends a1 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;

    public d0(String s, String s1, long v, long v1) {
        super();
        this.a = v;
        this.b = v1;
        this.c = s;
        this.d = s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof a1) {
            long v = ((a1)object0).getBaseAddress();
            if(this.a == v) {
                long v1 = ((a1)object0).getSize();
                if(this.b == v1) {
                    String s = ((a1)object0).getName();
                    if(this.c.equals(s)) {
                        return this.d == null ? ((a1)object0).getUuid() == null : this.d.equals(((a1)object0).getUuid());
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.a1
    public long getBaseAddress() {
        return this.a;
    }

    @Override  // M5.a1
    public String getName() {
        return this.c;
    }

    @Override  // M5.a1
    public long getSize() {
        return this.b;
    }

    @Override  // M5.a1
    public String getUuid() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = (((((int)(this.a ^ this.a >>> 0x20)) ^ 1000003) * 1000003 ^ ((int)(this.b >>> 0x20 ^ this.b))) * 1000003 ^ this.c.hashCode()) * 1000003;
        return this.d == null ? v : v ^ this.d.hashCode();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BinaryImage{baseAddress=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", size=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", name=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", uuid=");
        return j0.r(stringBuilder0, this.d, "}");
    }
}

