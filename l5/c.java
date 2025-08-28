package L5;

import B.e;

public final class c extends r {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;

    public c(String s, String s1, String s2, String s3, long v) {
        super();
        if(s == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.a = s;
        if(s1 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.b = s1;
        if(s2 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.c = s2;
        if(s3 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.d = s3;
        this.e = v;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof r) {
            String s = ((r)object0).getRolloutId();
            if(this.a.equals(s)) {
                String s1 = ((r)object0).getParameterKey();
                if(this.b.equals(s1)) {
                    String s2 = ((r)object0).getParameterValue();
                    if(this.c.equals(s2)) {
                        String s3 = ((r)object0).getVariantId();
                        if(this.d.equals(s3)) {
                            long v = ((r)object0).getTemplateVersion();
                            return this.e == v;
                        }
                    }
                }
            }
            return false;
        }
        return false;
    }

    @Override  // L5.r
    public String getParameterKey() {
        return this.b;
    }

    @Override  // L5.r
    public String getParameterValue() {
        return this.c;
    }

    @Override  // L5.r
    public String getRolloutId() {
        return this.a;
    }

    @Override  // L5.r
    public long getTemplateVersion() {
        return this.e;
    }

    @Override  // L5.r
    public String getVariantId() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ this.c.hashCode()) * 1000003 ^ this.d.hashCode()) * 1000003 ^ ((int)(this.e >>> 0x20 ^ this.e));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RolloutAssignment{rolloutId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", parameterKey=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", parameterValue=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", variantId=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", templateVersion=");
        return e.n(this.e, "}", stringBuilder0);
    }
}

