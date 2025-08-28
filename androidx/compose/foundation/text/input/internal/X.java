package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.view.View;

public abstract class x {
    public static l a;

    static {
        x.a = ComposeInputMethodManager_androidKt.ComposeInputMethodManagerFactory.1.INSTANCE;
    }

    public static final r ComposeInputMethodManager(View view0) {
        return (r)x.a.invoke(view0);
    }

    public static final l overrideComposeInputMethodManagerFactoryForTests(l l0) {
        l l1 = x.a;
        x.a = l0;
        return l1;
    }
}

