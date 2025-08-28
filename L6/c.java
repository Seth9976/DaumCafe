package l6;

public final class c {
    public b a;

    public c() {
        super();
        this.a = null;
    }

    public d build() {
        return new d(this.a);
    }

    public c setMessagingClientEvent(b b0) {
        this.a = b0;
        return this;
    }
}

