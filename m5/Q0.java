package M5;

public final class q0 extends r1 {
    public String a;

    @Override  // M5.r1
    public s1 build() {
        String s = this.a == null ? " content" : "";
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new r0(this.a);
    }

    @Override  // M5.r1
    public r1 setContent(String s) {
        if(s == null) {
            throw new NullPointerException("Null content");
        }
        this.a = s;
        return this;
    }
}

