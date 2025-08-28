package l;

import android.os.Bundle;
import androidx.savedstate.g;

public final class u implements g {
    public final w a;

    public u(w w0) {
        super();
        this.a = w0;
    }

    @Override  // androidx.savedstate.g
    public Bundle saveState() {
        Bundle bundle0 = new Bundle();
        this.a.getDelegate().onSaveInstanceState(bundle0);
        return bundle0;
    }
}

