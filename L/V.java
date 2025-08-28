package l;

import android.content.Context;
import androidx.activity.contextaware.d;

public final class v implements d {
    public final w a;

    public v(w w0) {
        super();
        this.a = w0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        C c0 = this.a.getDelegate();
        c0.installViewFactory();
        c0.onCreate(this.a.getSavedStateRegistry().consumeRestoredStateForKey("androidx:appcompat"));
    }
}

