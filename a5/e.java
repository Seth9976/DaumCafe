package A5;

import a6.c;

public final class e implements f {
    public final i a;

    public e(i i0) {
        super();
        this.a = i0;
    }

    @Override  // A5.f
    public final void onBackgroundStateChanged(boolean z) {
        i i0 = this.a;
        if(!z) {
            ((c)i0.h.get()).registerHeartBeat();
            return;
        }
        i0.getClass();
    }
}

