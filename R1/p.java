package r1;

import android.media.VolumeProvider;

public final class p extends VolumeProvider {
    public final r a;

    public p(r r0, int v, int v1, int v2) {
        this.a = r0;
        super(v, v1, v2);
    }

    @Override  // android.media.VolumeProvider
    public void onAdjustVolume(int v) {
        this.a.onAdjustVolume(v);
    }

    @Override  // android.media.VolumeProvider
    public void onSetVolumeTo(int v) {
        this.a.onSetVolumeTo(v);
    }
}

