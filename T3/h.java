package t3;

public final class H implements o {
    public final I a;

    public H(I i0) {
        super();
        this.a = i0;
    }

    @Override  // t3.o
    public void onAudioSessionId(int v) {
        this.a.x0.audioSessionId(v);
        this.a.getClass();
    }

    @Override  // t3.o
    public void onPositionDiscontinuity() {
        this.a.getClass();
        this.a.I0 = true;
    }

    @Override  // t3.o
    public void onUnderrun(int v, long v1, long v2) {
        this.a.x0.audioTrackUnderrun(v, v1, v2);
        this.a.getClass();
    }
}

