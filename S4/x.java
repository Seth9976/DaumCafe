package s4;

public final class x extends y {
    public final o e;

    public x(o o0) {
        super(false, null, null);
        this.e = o0;
    }

    @Override  // s4.y
    public final String a() {
        try {
            return (String)this.e.call();
        }
        catch(Exception exception0) {
            throw new RuntimeException(exception0);
        }
    }
}

