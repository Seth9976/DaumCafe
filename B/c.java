package B;

import androidx.compose.ui.platform.L0;
import g0.e;
import kotlin.sequences.t;

public final class c implements b, L0 {
    @Override  // androidx.compose.ui.platform.L0
    public t getInspectableElements() {
        return L0.super.getInspectableElements();
    }

    @Override  // androidx.compose.ui.platform.L0
    public String getNameFallback() {
        return L0.super.getNameFallback();
    }

    @Override  // androidx.compose.ui.platform.L0
    public Object getValueOverride() {
        return "ZeroCornerSize";
    }

    public String getValueOverride() [...] // Inlined contents

    @Override  // B.b
    public float toPx-TmRCtEA(long v, e e0) {
        return 0.0f;
    }

    @Override
    public String toString() {
        return "ZeroCornerSize";
    }
}

