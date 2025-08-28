package w3;

import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession.DrmSessionException;
import com.google.android.exoplayer2.drm.UnsupportedDrmException;

public final class o implements p {
    @Override  // w3.p
    public n acquirePlaceholderSession(Looper looper0, int v) {
        return p.super.acquirePlaceholderSession(looper0, v);
    }

    @Override  // w3.p
    public n acquireSession(Looper looper0, DrmInitData drmInitData0) {
        return new q(new DrmSession.DrmSessionException(new UnsupportedDrmException(1)));
    }

    @Override  // w3.p
    public boolean canAcquireSession(DrmInitData drmInitData0) {
        return false;
    }

    @Override  // w3.p
    public Class getExoMediaCryptoType(DrmInitData drmInitData0) {
        return null;
    }

    @Override  // w3.p
    public void prepare() {
        p.super.prepare();
    }

    @Override  // w3.p
    public void release() {
        p.super.release();
    }
}

