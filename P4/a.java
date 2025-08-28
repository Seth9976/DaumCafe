package p4;

public final class a {
    public int a;

    public a() {
        super();
        this.a = 1;
    }

    public a addObject(Object object0) {
        this.a = 0x1F * this.a + (object0 == null ? 0 : object0.hashCode());
        return this;
    }

    public int hash() {
        return this.a;
    }

    public final a zaa(boolean z) {
        this.a = 0x1F * this.a + ((int)z);
        return this;
    }
}

