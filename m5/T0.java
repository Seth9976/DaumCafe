package M5;

import B.e;

public final class t0 extends w1 {
    public final v1 a;
    public final String b;
    public final String c;
    public final long d;

    public t0(v1 v10, String s, String s1, long v) {
        super();
        this.a = v10;
        this.b = s;
        this.c = s1;
        this.d = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof w1) {
            v1 v10 = ((w1)object0).getRolloutVariant();
            if(this.a.equals(v10)) {
                String s = ((w1)object0).getParameterKey();
                if(this.b.equals(s)) {
                    String s1 = ((w1)object0).getParameterValue();
                    if(this.c.equals(s1)) {
                        long v = ((w1)object0).getTemplateVersion();
                        return this.d == v;
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // M5.w1
    public String getParameterKey() {
        return this.b;
    }

    @Override  // M5.w1
    public String getParameterValue() {
        return this.c;
    }

    @Override  // M5.w1
    public v1 getRolloutVariant() {
        return this.a;
    }

    @Override  // M5.w1
    public long getTemplateVersion() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return (((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003 ^ ((int)(this.d >>> 0x20 ^ this.d));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", parameterKey=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", parameterValue=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", templateVersion=");
        return e.n(this.d, "}", stringBuilder0);
    }
}

