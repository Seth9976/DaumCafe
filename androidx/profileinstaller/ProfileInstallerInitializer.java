package androidx.profileinstaller;

import F1.b;
import android.content.Context;
import android.view.Choreographer;
import java.util.Collections;
import java.util.List;

public class ProfileInstallerInitializer implements b {
    public ProfileInstallerInitializer() {
        super();
    }

    public j create(Context context0) {
        Context context1 = context0.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new h(this, context1));
        return new j();
    }

    @Override  // F1.b
    public Object create(Context context0) {
        return this.create(context0);
    }

    @Override  // F1.b
    public List dependencies() {
        return Collections.emptyList();
    }
}

