package H5;

import C5.d;
import C5.f;
import I5.g;
import J5.e;
import K5.b;
import android.os.Bundle;
import c6.c;
import java.util.concurrent.TimeUnit;

public final class a implements J5.a, b, c6.a {
    public final H5.b b;

    public a(H5.b b0) {
        this.b = b0;
        super();
    }

    @Override  // c6.a
    public void handle(c c0) {
        H5.b b0 = this.b;
        b0.getClass();
        g.getLogger().d("AnalyticsConnector now available.");
        d d0 = (d)c0.get();
        e e0 = new e(d0);
        H5.c c1 = new H5.c();  // 初始化器: Ljava/lang/Object;-><init>()V
        C5.a a0 = ((f)d0).registerAnalyticsConnectorListener("clx", c1);
        if(a0 == null) {
            g.getLogger().d("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            a0 = ((f)d0).registerAnalyticsConnectorListener("crash", c1);
            if(a0 != null) {
                g.getLogger().w("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        if(a0 != null) {
            g.getLogger().d("Registered Firebase Analytics listener.");
            J5.d d1 = new J5.d();
            J5.c c2 = new J5.c(e0, 500, TimeUnit.MILLISECONDS);
            __monitor_enter(b0);
            try {
                for(Object object0: b0.c) {
                    d1.registerBreadcrumbHandler(((K5.a)object0));
                }
                c1.setBreadcrumbEventReceiver(d1);
                c1.setCrashlyticsOriginEventReceiver(c2);
                b0.b = d1;
                b0.a = c2;
            }
            catch(Throwable throwable0) {
                __monitor_exit(b0);
                throw throwable0;
            }
            __monitor_exit(b0);
            return;
        }
        g.getLogger().w("Could not register Firebase Analytics listener; a listener is already registered.");
    }

    @Override  // J5.a
    public void logEvent(String s, Bundle bundle0) {
        this.b.a.logEvent(s, bundle0);
    }

    @Override  // K5.b
    public void registerBreadcrumbHandler(K5.a a0) {
        H5.b b0 = this.b;
        __monitor_enter(b0);
        try {
            if(b0.b instanceof K5.c) {
                b0.c.add(a0);
            }
            b0.b.registerBreadcrumbHandler(a0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(b0);
            throw throwable0;
        }
        __monitor_exit(b0);
    }
}

