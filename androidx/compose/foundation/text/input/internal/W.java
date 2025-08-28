package androidx.compose.foundation.text.input.internal;

import A6.a;
import android.view.View;

public final class w extends u {
    public w(View view0) {
        super(view0);
    }

    @Override  // androidx.compose.foundation.text.input.internal.s
    public void acceptStylusHandwritingDelegation() {
        this.a().acceptStylusHandwritingDelegation(this.a);
    }

    @Override  // androidx.compose.foundation.text.input.internal.s
    public void prepareStylusHandwritingDelegation() {
        this.a().prepareStylusHandwritingDelegation(this.a);
    }

    @Override  // androidx.compose.foundation.text.input.internal.s
    public void startStylusHandwriting() {
        a.y(this.a(), this.a);
    }
}

