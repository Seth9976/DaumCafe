package V4;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

public final class h implements b {
    public final MaterialButtonToggleGroup a;

    public h(MaterialButtonToggleGroup materialButtonToggleGroup0) {
        super();
        this.a = materialButtonToggleGroup0;
    }

    @Override  // V4.b
    public void onPressedChanged(MaterialButton materialButton0, boolean z) {
        this.a.invalidate();
    }
}

