package p6;

import B.e;

public final class d extends g {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public d(String s, String s1, String s2, String s3, long v) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = s3;
        this.e = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof g) {
            String s = ((g)object0).getRolloutId();
            if(this.a.equals(s)) {
                String s1 = ((g)object0).getVariantId();
                if(this.b.equals(s1)) {
                    String s2 = ((g)object0).getParameterKey();
                    if(this.c.equals(s2)) {
                        String s3 = ((g)object0).getParameterValue();
                        if(this.d.equals(s3)) {
                            long v = ((g)object0).getTemplateVersion();
                            return this.e == v;
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // p6.g
    public String getParameterKey() {
        return this.c;
    }

    @Override  // p6.g
    public String getParameterValue() {
        return this.d;
    }

    @Override  // p6.g
    public String getRolloutId() {
        return this.a;
    }

    @Override  // p6.g
    public long getTemplateVersion() {
        return this.e;
    }

    @Override  // p6.g
    public String getVariantId() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003 ^ this.d.hashCode()) * 1000003 ^ ((int)(this.e >>> 0x20 ^ this.e));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RolloutAssignment{rolloutId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", variantId=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", parameterKey=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", parameterValue=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", templateVersion=");
        return e.n(this.e, "}", stringBuilder0);
    }
}

