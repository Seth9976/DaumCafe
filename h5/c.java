package H5;

import C5.b;
import I5.g;
import android.os.Bundle;

public final class c implements b {
    public J5.b a;
    public J5.b b;

    @Override  // C5.b
    public void onMessageTriggered(int v, Bundle bundle0) {
        g.getLogger().v("Analytics listener received message. ID: " + v + ", Extras: " + bundle0);
        if(bundle0 == null) {
            return;
        }
        String s = bundle0.getString("name");
        if(s != null) {
            Bundle bundle1 = bundle0.getBundle("params");
            if(bundle1 == null) {
                bundle1 = new Bundle();
            }
            J5.b b0 = "clx".equals(bundle1.getString("_o")) ? this.a : this.b;
            if(b0 != null) {
                b0.onEvent(s, bundle1);
            }
        }
    }

    public void setBreadcrumbEventReceiver(J5.b b0) {
        this.b = b0;
    }

    public void setCrashlyticsOriginEventReceiver(J5.b b0) {
        this.a = b0;
    }
}

