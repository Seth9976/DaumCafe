package androidx.profileinstaller;

import V6.l;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer.FrameCallback;
import java.util.Random;

public final class h implements Choreographer.FrameCallback {
    public final ProfileInstallerInitializer b;
    public final Context c;

    public h(ProfileInstallerInitializer profileInstallerInitializer0, Context context0) {
        super();
        this.b = profileInstallerInitializer0;
        this.c = context0;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        this.b.getClass();
        Handler handler0 = i.createAsync(Looper.getMainLooper());
        int v1 = new Random().nextInt(1000);
        handler0.postDelayed(new l(this.c, 1), ((long)(v1 + 5000)));
    }
}

