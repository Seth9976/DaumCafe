package androidx.activity.compose;

import androidx.activity.G;
import androidx.compose.runtime.a2;

public final class e extends G {
    public final a2 a;

    public e(boolean z, a2 a20) {
        this.a = a20;
        super(z);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        BackHandlerKt.access$BackHandler$lambda$0(this.a).invoke();
    }
}

