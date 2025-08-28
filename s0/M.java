package s0;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;

public final class m extends r {
    public final ActivityOptions a;

    public m(ActivityOptions activityOptions0) {
        super();
        this.a = activityOptions0;
    }

    @Override  // s0.r
    public Rect getLaunchBounds() {
        return p.a(this.a);
    }

    @Override  // s0.r
    public void requestUsageTimeReport(PendingIntent pendingIntent0) {
        o.c(this.a, pendingIntent0);
    }

    @Override  // s0.r
    public r setLaunchBounds(Rect rect0) {
        return new m(p.b(this.a, rect0));
    }

    @Override  // s0.r
    public r setShareIdentityEnabled(boolean z) {
        return Build.VERSION.SDK_INT >= 34 ? new m(q.a(this.a, z)) : this;
    }

    @Override  // s0.r
    public Bundle toBundle() {
        return this.a.toBundle();
    }

    @Override  // s0.r
    public void update(r r0) {
        if(r0 instanceof m) {
            this.a.update(((m)r0).a);
        }
    }
}

