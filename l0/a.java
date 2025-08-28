package L0;

import android.database.ContentObserver;
import android.os.Handler;

public final class a extends ContentObserver {
    public final c a;

    public a(c c0) {
        this.a = c0;
        super(new Handler());
    }

    @Override  // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return true;
    }

    @Override  // android.database.ContentObserver
    public void onChange(boolean z) {
        c c0 = this.a;
        if(c0.c && (c0.d != null && !c0.d.isClosed())) {
            c0.b = c0.d.requery();
        }
    }
}

