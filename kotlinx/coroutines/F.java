package kotlinx.coroutines;

public final class f implements p {
    public final e[] b;

    public f(g g0, e[] arr_e) {
        super();
        this.b = arr_e;
    }

    public final void disposeAll() {
        e[] arr_e = this.b;
        for(int v = 0; v < arr_e.length; ++v) {
            arr_e[v].getHandle().dispose();
        }
    }

    @Override  // kotlinx.coroutines.p
    public void invoke(Throwable throwable0) {
        this.disposeAll();
    }

    @Override
    public String toString() {
        return "DisposeHandlersOnCancel[" + this.b + ']';
    }
}

