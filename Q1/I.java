package Q1;

import android.os.Build.VERSION;

public abstract class i extends j {
    @Override  // Q1.j
    public final boolean isSupportedByFramework() {
        return Build.VERSION.SDK_INT >= 33;
    }
}

