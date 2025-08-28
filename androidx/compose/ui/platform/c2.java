package androidx.compose.ui.platform;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import kotlin.L;
import kotlinx.coroutines.channels.k;

public final class c2 extends ContentObserver {
    public final k a;

    public c2(k k0, Handler handler0) {
        this.a = k0;
        super(handler0);
    }

    @Override  // android.database.ContentObserver
    public void onChange(boolean z, Uri uri0) {
        this.a.trySend-JP2dKIU(L.INSTANCE);
    }
}

