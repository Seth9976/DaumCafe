package kotlinx.coroutines.flow;

public final class d0 implements c0 {
    public d0() {
        super();
    }

    @Override  // kotlinx.coroutines.flow.c0
    public h command(e0 e00) {
        return j.flowOf(SharingCommand.START);
    }

    @Override
    public String toString() {
        return "SharingStarted.Eagerly";
    }
}

