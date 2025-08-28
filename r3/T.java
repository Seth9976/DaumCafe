package r3;

public final class t implements h {
    public final boolean b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final boolean h;

    public t(boolean z, boolean z1, int v, boolean z2, int v1, boolean z3, boolean z4) {
        super();
        this.b = z;
        this.c = z1;
        this.d = v;
        this.e = z2;
        this.f = v1;
        this.g = z3;
        this.h = z4;
    }

    @Override  // r3.h
    public final void invokeListener(O o0) {
        if(this.b) {
            o0.onPlayerStateChanged(this.c, this.d);
        }
        if(this.e) {
            o0.onPlaybackSuppressionReasonChanged(this.f);
        }
        if(this.g) {
            o0.onIsPlayingChanged(this.h);
        }
    }
}

