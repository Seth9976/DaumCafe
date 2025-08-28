package r3;

public final class s implements h {
    public final int b;
    public final L c;

    public s(L l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // r3.h
    public final void invokeListener(O o0) {
        if(this.b != 0) {
            o0.onPlaybackParametersChanged(this.c);
            return;
        }
        o0.onPlaybackParametersChanged(this.c);
    }
}

