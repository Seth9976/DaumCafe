package p6;

public final class c extends f {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public byte f;

    @Override  // p6.f
    public g build() {
        if(this.f == 1 && this.a != null && this.b != null && this.c != null && this.d != null) {
            return new d(this.a, this.b, this.c, this.d, this.e);
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        if(this.a == null) {
            stringBuilder0.append(" rolloutId");
        }
        if(this.b == null) {
            stringBuilder0.append(" variantId");
        }
        if(this.c == null) {
            stringBuilder0.append(" parameterKey");
        }
        if(this.d == null) {
            stringBuilder0.append(" parameterValue");
        }
        if((1 & this.f) == 0) {
            stringBuilder0.append(" templateVersion");
        }
        throw new IllegalStateException("Missing required properties:" + stringBuilder0);
    }

    @Override  // p6.f
    public f setParameterKey(String s) {
        if(s == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.c = s;
        return this;
    }

    @Override  // p6.f
    public f setParameterValue(String s) {
        if(s == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.d = s;
        return this;
    }

    @Override  // p6.f
    public f setRolloutId(String s) {
        if(s == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.a = s;
        return this;
    }

    @Override  // p6.f
    public f setTemplateVersion(long v) {
        this.e = v;
        this.f = (byte)(this.f | 1);
        return this;
    }

    @Override  // p6.f
    public f setVariantId(String s) {
        if(s == null) {
            throw new NullPointerException("Null variantId");
        }
        this.b = s;
        return this;
    }
}

