package r3;

public final class v implements h {
    public final int b;
    public final w c;

    public v(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // r3.h
    public final void invokeListener(O o0) {
        switch(this.b) {
            case 0: {
                o0.onTimelineChanged(this.c.b.timeline, this.c.g);
                return;
            }
            case 1: {
                o0.onPositionDiscontinuity(this.c.f);
                return;
            }
            case 2: {
                o0.onPlayerError(this.c.b.playbackError);
                return;
            }
            case 3: {
                o0.onTracksChanged(this.c.b.trackGroups, this.c.b.trackSelectorResult.selections);
                return;
            }
            case 4: {
                o0.onLoadingChanged(this.c.b.isLoading);
                return;
            }
            case 5: {
                o0.onPlayerStateChanged(this.c.n, this.c.b.playbackState);
                return;
            }
            default: {
                o0.onIsPlayingChanged(this.c.b.playbackState == 3);
            }
        }
    }
}

