package J5;

import I5.g;
import K5.a;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.common.C;
import org.json.JSONException;
import org.json.JSONObject;

public final class d implements b, K5.b {
    public a b;

    public d() {
        super();
    }

    public static String a(Bundle bundle0, String s) {
        JSONObject jSONObject0 = new JSONObject();
        JSONObject jSONObject1 = new JSONObject();
        for(Object object0: bundle0.keySet()) {
            jSONObject1.put(((String)object0), bundle0.get(((String)object0)));
        }
        jSONObject0.put("name", s);
        jSONObject0.put("parameters", jSONObject1);
        return jSONObject0.toString();
    }

    @Override  // J5.b
    public void onEvent(String s, Bundle bundle0) {
        a a0 = this.b;
        if(a0 != null) {
            try {
                ((C)a0).handleBreadcrumb("$A$:" + d.a(bundle0, s));
            }
            catch(JSONException unused_ex) {
                g.getLogger().w("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }

    @Override  // K5.b
    public void registerBreadcrumbHandler(a a0) {
        this.b = a0;
        g.getLogger().d("Registered Firebase Analytics event receiver for breadcrumbs");
    }
}

