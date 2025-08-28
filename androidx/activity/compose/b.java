package androidx.activity.compose;

import androidx.activity.result.c;
import androidx.compose.runtime.a2;

public final class b implements c {
    public final a2 b;

    public b(a2 a20) {
        super();
        this.b = a20;
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        androidx.activity.compose.ActivityResultRegistryKt.rememberLauncherForActivityResult.1.1.invoke$lambda$0(this.b, object0);
    }
}

