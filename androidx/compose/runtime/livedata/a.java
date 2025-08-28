package androidx.compose.runtime.livedata;

import androidx.compose.runtime.D0;
import androidx.lifecycle.Y;

public final class a implements Y {
    public final D0 b;

    public a(D0 d00) {
        super();
        this.b = d00;
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        LiveDataAdapterKt.observeAsState.1.1.invoke$lambda$0(this.b, object0);
    }
}

