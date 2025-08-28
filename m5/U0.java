package M5;

public final class u0 extends u1 {
    public String a;
    public String b;

    @Override  // M5.u1
    public v1 build() {
        String s = this.a == null ? " rolloutId" : "";
        if(this.b == null) {
            s = s + " variantId";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new v0(this.a, this.b);
    }

    @Override  // M5.u1
    public u1 setRolloutId(String s) {
        if(s == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.a = s;
        return this;
    }

    @Override  // M5.u1
    public u1 setVariantId(String s) {
        if(s == null) {
            throw new NullPointerException("Null variantId");
        }
        this.b = s;
        return this;
    }
}

