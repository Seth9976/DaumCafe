package J5;

import I5.g;
import android.os.Bundle;

public final class f implements a {
    public f() {
        super();
    }

    @Override  // J5.a
    public void logEvent(String s, Bundle bundle0) {
        g.getLogger().d("Skipping logging Crashlytics event to Firebase, no Firebase Analytics");
    }
}

