package g3;

public final class a extends g {
    public Iterable a;
    public byte[] b;

    @Override  // g3.g
    public h build() {
        String s = this.a == null ? " events" : "";
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new b(this.b, this.a);
    }

    @Override  // g3.g
    public g setEvents(Iterable iterable0) {
        if(iterable0 == null) {
            throw new NullPointerException("Null events");
        }
        this.a = iterable0;
        return this;
    }

    @Override  // g3.g
    public g setExtras(byte[] arr_b) {
        this.b = arr_b;
        return this;
    }
}

