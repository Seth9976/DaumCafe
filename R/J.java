package r;

import androidx.appcompat.widget.ActionBarOverlayLayout;

public final class j implements Runnable {
    public final ActionBarOverlayLayout b;

    public j(ActionBarOverlayLayout actionBarOverlayLayout0) {
        super();
        this.b = actionBarOverlayLayout0;
    }

    @Override
    public void run() {
        this.b.b();
        this.b.x = this.b.e.animate().translationY(((float)(-this.b.e.getHeight()))).setListener(this.b.y);
    }
}

