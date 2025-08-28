package androidx.activity.compose;

import androidx.compose.runtime.Y;

public final class n implements Y {
    public final ReportDrawnComposition a;

    public n(ReportDrawnComposition reportDrawnComposition0) {
        this.a = reportDrawnComposition0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.removeReporter();
    }
}

