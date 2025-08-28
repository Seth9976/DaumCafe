package w3;

import com.google.android.exoplayer2.drm.a;

public final class l implements b {
    public final com.google.android.exoplayer2.drm.b a;

    public l(com.google.android.exoplayer2.drm.b b0) {
        super();
        this.a = b0;
    }

    @Override  // w3.b
    public void onProvisionCompleted() {
        com.google.android.exoplayer2.drm.b b0 = this.a;
        for(Object object0: b0.l) {
            ((a)object0).onProvisionCompleted();
        }
        b0.l.clear();
    }

    @Override  // w3.b
    public void onProvisionError(Exception exception0) {
        com.google.android.exoplayer2.drm.b b0 = this.a;
        for(Object object0: b0.l) {
            ((a)object0).onProvisionError(exception0);
        }
        b0.l.clear();
    }

    @Override  // w3.b
    public void provisionRequired(a a0) {
        com.google.android.exoplayer2.drm.b b0 = this.a;
        if(b0.l.contains(a0)) {
            return;
        }
        b0.l.add(a0);
        if(b0.l.size() == 1) {
            a0.provision();
        }
    }
}

