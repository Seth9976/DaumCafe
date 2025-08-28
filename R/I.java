package r;

import androidx.appcompat.widget.ActionBarOverlayLayout;

public final class i implements Runnable {
    public final ActionBarOverlayLayout b;

    public i(ActionBarOverlayLayout actionBarOverlayLayout0) {
        super();
        this.b = actionBarOverlayLayout0;
    }

    @Override
    public void run() {
        this.b.b();
        this.b.x = this.b.e.animate().translationY(0.0f).setListener(this.b.y);
    }
}

