package androidx.compose.material3;

import androidx.compose.foundation.gestures.w;

public final class o2 implements w {
    public final SliderState a;

    public o2(SliderState sliderState0) {
        super();
        this.a = sliderState0;
    }

    @Override  // androidx.compose.foundation.gestures.w
    public void dragBy(float f) {
        this.a.dispatchRawDelta(f);
    }
}

