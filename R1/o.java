package r1;

import android.media.VolumeProvider;

public final class o extends VolumeProvider {
    public final r a;

    public o(r r0, int v, int v1, int v2, String s) {
        this.a = r0;
        super(v, v1, v2, s);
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

