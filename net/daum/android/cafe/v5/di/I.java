package net.daum.android.cafe.v5.di;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;

public final class i implements b {
    public final e a;

    public i(e e0) {
        super();
        this.a = e0;
    }

    public static i create(e e0) {
        return new i(e0);
    }

    public InputMethodManager get() {
        return i.provideInputMethodManager(((Context)this.a.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static InputMethodManager provideInputMethodManager(Context context0) {
        return (InputMethodManager)d.checkNotNullFromProvides(h.INSTANCE.provideInputMethodManager(context0));
    }
}

