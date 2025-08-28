package f4;

import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;

public final class b implements Runnable {
    public boolean b;
    public final AspectRatioFrameLayout c;

    public b(AspectRatioFrameLayout aspectRatioFrameLayout0) {
        super();
        this.c = aspectRatioFrameLayout0;
    }

    @Override
    public void run() {
        this.b = false;
        this.c.getClass();
    }

    public void scheduleUpdate(float f, float f1, boolean z) {
        if(!this.b) {
            this.b = true;
            this.c.post(this);
        }
    }
}

