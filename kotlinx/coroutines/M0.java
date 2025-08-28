package kotlinx.coroutines;

public final class m0 implements p {
    public final l0 b;

    public m0(l0 l00) {
        super();
        this.b = l00;
    }

    @Override  // kotlinx.coroutines.p
    public void invoke(Throwable throwable0) {
        this.b.dispose();
    }

    @Override
    public String toString() {
        return "DisposeOnCancel[" + this.b + ']';
    }
}

