package M5;

import B.e;
import java.util.List;

public final class f0 extends d1 {
    public final String a;
    public final String b;
    public final List c;
    public final d1 d;
    public final int e;

    public f0(String s, String s1, List list0, d1 d10, int v) {
        super();
        this.a = s;
        this.b = s1;
        this.c = list0;
        this.d = d10;
        this.e = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof d1) {
            String s = ((d1)object0).getType();
            if(this.a.equals(s)) {
                String s1 = this.b;
                if(s1 != null) {
                    if(s1.equals(((d1)object0).getReason())) {
                    label_10:
                        List list0 = ((d1)object0).getFrames();
                        if(this.c.equals(list0)) {
                            d1 d10 = this.d;
                            if(d10 != null) {
                                if(d10.equals(((d1)object0).getCausedBy())) {
                                label_17:
                                    int v = ((d1)object0).getOverflowCount();
                                    return this.e == v;
                                }
                            }
                            else if(((d1)object0).getCausedBy() == null) {
                                goto label_17;
                            }
                        }
                    }
                }
                else if(((d1)object0).getReason() == null) {
                    goto label_10;
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.d1
    public d1 getCausedBy() {
        return this.d;
    }

    @Override  // M5.d1
    public List getFrames() {
        return this.c;
    }

    @Override  // M5.d1
    public int getOverflowCount() {
        return this.e;
    }

    @Override  // M5.d1
    public String getReason() {
        return this.b;
    }

    @Override  // M5.d1
    public String getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        int v1 = 0;
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c.hashCode();
        d1 d10 = this.d;
        if(d10 != null) {
            v1 = d10.hashCode();
        }
        return ((((v ^ 1000003) * 1000003 ^ v2) * 1000003 ^ v3) * 1000003 ^ v1) * 1000003 ^ this.e;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Exception{type=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", reason=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", frames=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", causedBy=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", overflowCount=");
        return e.l(this.e, "}", stringBuilder0);
    }
}

