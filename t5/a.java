package T5;

import G5.d;
import G5.i;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import java.util.concurrent.ScheduledExecutorService;
import n6.b;
import n6.c;
import n6.e;

public final class a implements i {
    public final int a;

    public a(int v) {
        this.a = v;
        super();
    }

    @Override  // G5.i
    public final Object create(d d0) {
        switch(this.a) {
            case 0: {
                return TransportRegistrar.a(d0);
            }
            case 1: {
                return (ScheduledExecutorService)ExecutorsRegistrar.a.get();
            }
            case 2: {
                return (ScheduledExecutorService)ExecutorsRegistrar.c.get();
            }
            case 3: {
                return (ScheduledExecutorService)ExecutorsRegistrar.b.get();
            }
            case 4: {
                return UiExecutor.INSTANCE;
            }
            case 5: {
                return FirebaseInstallationsRegistrar.a(d0);
            }
            case 6: {
                return FirebaseMessagingRegistrar.a(d0);
            }
            default: {
                return new b(d0.setOf(e.class), c.getInstance());
            }
        }
    }
}

