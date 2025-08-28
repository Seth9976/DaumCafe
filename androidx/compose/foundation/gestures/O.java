package androidx.compose.foundation.gestures;

import androidx.compose.runtime.D0;

public final class o implements J {
    public final DefaultScrollableState a;

    public o(DefaultScrollableState defaultScrollableState0) {
        super();
        this.a = defaultScrollableState0;
    }

    @Override  // androidx.compose.foundation.gestures.J
    public float scrollBy(float f) {
        if(Float.isNaN(f)) {
            return 0.0f;
        }
        float f1 = ((Number)this.a.getOnDelta().invoke(f)).floatValue();
        boolean z = false;
        this.a.e.setValue(Boolean.valueOf(Float.compare(f1, 0.0f) > 0));
        D0 d00 = this.a.f;
        if(f1 < 0.0f) {
            z = true;
        }
        d00.setValue(Boolean.valueOf(z));
        return f1;
    }
}

