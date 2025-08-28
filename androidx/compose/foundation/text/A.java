package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.p;
import androidx.compose.runtime.a2;

public final class a implements p {
    public final int a;
    public final Object b;

    public a(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // androidx.compose.foundation.text.input.internal.p
    public final int transform(int v, int v1) {
        if(this.a != 0) {
            SecureTextFieldController secureTextFieldController0 = (SecureTextFieldController)this.b;
            return v == secureTextFieldController0.b.getRevealCodepointIndex$foundation_release() ? v1 : ((Character)secureTextFieldController0.a.getValue()).charValue();
        }
        return ((Character)((a2)this.b).getValue()).charValue();
    }
}

