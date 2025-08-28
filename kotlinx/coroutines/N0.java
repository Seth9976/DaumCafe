package kotlinx.coroutines;

public final class n0 extends S0 {
    public final l0 e;

    public n0(l0 l00) {
        super();
        this.e = l00;
    }

    @Override  // kotlinx.coroutines.S0
    public void invoke(Throwable throwable0) {
        this.e.dispose();
    }
}

