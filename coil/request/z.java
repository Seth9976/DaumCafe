package coil.request;

import android.view.View;
import coil.util.q;
import kotlinx.coroutines.b0;

public final class z implements d {
    public final View a;
    public volatile b0 b;

    public z(View view0, b0 b00) {
        super();
        this.a = view0;
        this.b = b00;
    }

    @Override  // coil.request.d
    public void dispose() {
        if(this.isDisposed()) {
            return;
        }
        q.getRequestManager(this.a).dispose();
    }

    @Override  // coil.request.d
    public b0 getJob() {
        return this.b;
    }

    @Override  // coil.request.d
    public boolean isDisposed() {
        return q.getRequestManager(this.a).isDisposed(this);
    }

    public void setJob(b0 b00) {
        this.b = b00;
    }
}

