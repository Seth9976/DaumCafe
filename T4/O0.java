package t4;

public final class o0 implements Runnable {
    public final p0 b;

    public o0(p0 p00) {
        super();
        this.b = p00;
    }

    @Override
    public final void run() {
        String s = this.b.a.b.getClass().getName() + " disconnecting because it was signed out.";
        this.b.a.b.disconnect(s);
    }
}

