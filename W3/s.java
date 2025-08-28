package w3;

import com.google.android.exoplayer2.drm.e;
import java.util.UUID;

public final class s implements x {
    public final e a;

    public s(e e0) {
        super();
        this.a = e0;
    }

    @Override  // w3.x
    public e acquireExoMediaDrm(UUID uUID0) {
        this.a.acquire();
        return this.a;
    }
}

