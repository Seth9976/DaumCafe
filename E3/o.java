package e3;

public final class o extends y {
    public Long a;
    public Integer b;
    public Long c;
    public byte[] d;
    public String e;
    public Long f;
    public E g;

    @Override  // e3.y
    public z build() {
        String s = this.a == null ? " eventTimeMs" : "";
        if(this.c == null) {
            s = s + " eventUptimeMs";
        }
        if(this.f == null) {
            s = s + " timezoneOffsetSeconds";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new p(((long)this.a), this.b, ((long)this.c), this.d, this.e, ((long)this.f), this.g);
    }

    @Override  // e3.y
    public y setEventCode(Integer integer0) {
        this.b = integer0;
        return this;
    }

    @Override  // e3.y
    public y setEventTimeMs(long v) {
        this.a = v;
        return this;
    }

    @Override  // e3.y
    public y setEventUptimeMs(long v) {
        this.c = v;
        return this;
    }

    @Override  // e3.y
    public y setNetworkConnectionInfo(E e0) {
        this.g = e0;
        return this;
    }

    @Override  // e3.y
    public y setTimezoneOffsetSeconds(long v) {
        this.f = v;
        return this;
    }
}

