package k6;

import V0.G;
import Z5.a;
import Z5.b;
import com.google.firebase.messaging.FirebaseMessaging;

public final class t implements b {
    public final G a;

    public t(G g0) {
        super();
        this.a = g0;
    }

    @Override  // Z5.b
    public final void handle(a a0) {
        G g0 = this.a;
        if(g0.e()) {
            ((FirebaseMessaging)g0.e).f();
        }
    }
}

