package r3;

public final class m implements l {
    public m() {
        super();
    }

    @Override  // r3.l
    public boolean dispatchSeekTo(T t0, int v, long v1) {
        t0.seekTo(v, v1);
        return true;
    }

    @Override  // r3.l
    public boolean dispatchSetPlayWhenReady(T t0, boolean z) {
        t0.setPlayWhenReady(z);
        return true;
    }

    @Override  // r3.l
    public boolean dispatchSetRepeatMode(T t0, int v) {
        t0.setRepeatMode(v);
        return true;
    }

    @Override  // r3.l
    public boolean dispatchSetShuffleModeEnabled(T t0, boolean z) {
        t0.setShuffleModeEnabled(z);
        return true;
    }

    @Override  // r3.l
    public boolean dispatchStop(T t0, boolean z) {
        t0.stop(z);
        return true;
    }
}

