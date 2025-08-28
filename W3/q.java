package w3;

import com.google.android.exoplayer2.drm.DrmSession.DrmSessionException;
import j4.a;
import java.util.Map;

public final class q implements n {
    public final DrmSession.DrmSessionException a;

    public q(DrmSession.DrmSessionException drmSession$DrmSessionException0) {
        super();
        this.a = (DrmSession.DrmSessionException)a.checkNotNull(drmSession$DrmSessionException0);
    }

    @Override  // w3.n
    public void acquire() {
    }

    @Override  // w3.n
    public DrmSession.DrmSessionException getError() {
        return this.a;
    }

    @Override  // w3.n
    public r getMediaCrypto() {
        return null;
    }

    @Override  // w3.n
    public byte[] getOfflineLicenseKeySetId() {
        return null;
    }

    @Override  // w3.n
    public int getState() {
        return 1;
    }

    @Override  // w3.n
    public boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @Override  // w3.n
    public Map queryKeyStatus() {
        return null;
    }

    @Override  // w3.n
    public void release() {
    }
}

