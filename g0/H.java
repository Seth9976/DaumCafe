package G0;

import android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener;

public final class h implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final g a;

    public h(g g0) {
        super();
        this.a = g0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? this.a.equals(((h)object0).a) : false;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override  // android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean z) {
        this.a.onTouchExplorationStateChanged(z);
    }
}

