package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.l;
import androidx.compose.foundation.text.input.s;

public final class d implements s {
    public final r a;

    public d(r r0) {
        super();
        this.a = r0;
    }

    @Override  // androidx.compose.foundation.text.input.s
    public final void onChange(l l0, l l1, boolean z) {
        androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt.platformSpecificTextInputSession.3.1.invokeSuspend$lambda$0(this.a, l0, l1, z);
    }
}

