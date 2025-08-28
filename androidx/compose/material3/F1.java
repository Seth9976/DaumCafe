package androidx.compose.material3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

public final class f1 extends ViewOutlineProvider {
    @Override  // android.view.ViewOutlineProvider
    public void getOutline(View view0, Outline outline0) {
        outline0.setRect(0, 0, view0.getWidth(), view0.getHeight());
        outline0.setAlpha(0.0f);
    }
}

