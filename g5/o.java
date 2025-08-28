package G5;

public final class o {
    public final x a;
    public final boolean b;

    public o(x x0, boolean z) {
        super();
        this.a = x0;
        this.b = z;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof o && ((o)object0).a.equals(this.a) && ((o)object0).b == this.b;
    }

    @Override
    public int hashCode() {
        return (this.a.hashCode() ^ 1000003) * 1000003 ^ Boolean.valueOf(this.b).hashCode();
    }
}

