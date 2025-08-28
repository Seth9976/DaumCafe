package net.daum.android.cafe.v5.di;

import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import dagger.internal.b;
import dagger.internal.e;

public final class d implements b {
    public final e a;

    public d(e e0) {
        super();
        this.a = e0;
    }

    public static d create(e e0) {
        return new d(e0);
    }

    public LifecycleCoroutineScope get() {
        return d.provideLifecycleScope(((Activity)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static LifecycleCoroutineScope provideLifecycleScope(Activity activity0) {
        return (LifecycleCoroutineScope)dagger.internal.d.checkNotNullFromProvides(a.INSTANCE.provideLifecycleScope(activity0));
    }
}

