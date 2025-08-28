package k5;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.activity.d;

public final class e implements OnBackAnimationCallback {
    public final b a;
    public final f b;

    public e(f f0, b b0) {
        super();
        this.b = f0;
        this.a = b0;
    }

    @Override  // android.window.OnBackAnimationCallback
    public void onBackCancelled() {
        if(this.b.a != null) {
            this.a.cancelBackProgress();
        }
    }

    @Override  // android.window.OnBackInvokedCallback
    public void onBackInvoked() {
        this.a.handleBackInvoked();
    }

    @Override  // android.window.OnBackAnimationCallback
    public void onBackProgressed(BackEvent backEvent0) {
        if(this.b.a != null) {
            d d0 = new d(backEvent0);
            this.a.updateBackProgress(d0);
        }
    }

    @Override  // android.window.OnBackAnimationCallback
    public void onBackStarted(BackEvent backEvent0) {
        if(this.b.a != null) {
            d d0 = new d(backEvent0);
            this.a.startBackProgress(d0);
        }
    }
}

