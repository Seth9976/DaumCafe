package androidx.activity.result;

import android.os.Bundle;
import androidx.core.os.e;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import j.b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.A;

public final class g implements C {
    public final m b;
    public final String c;
    public final c d;
    public final b e;

    public g(m m0, String s, c c0, b b0) {
        super();
        this.b = m0;
        this.c = s;
        this.d = c0;
        this.e = b0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        m m0 = this.b;
        A.checkNotNullParameter(m0, "this$0");
        String s = this.c;
        A.checkNotNullParameter(s, "$key");
        c c0 = this.d;
        A.checkNotNullParameter(c0, "$callback");
        b b0 = this.e;
        A.checkNotNullParameter(b0, "$contract");
        A.checkNotNullParameter(f0, "<anonymous parameter 0>");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(Lifecycle.Event.ON_START == lifecycle$Event0) {
            h h0 = new h(c0, b0);
            m0.e.put(s, h0);
            LinkedHashMap linkedHashMap0 = m0.f;
            if(linkedHashMap0.containsKey(s)) {
                Object object0 = linkedHashMap0.get(s);
                linkedHashMap0.remove(s);
                c0.onActivityResult(object0);
            }
            Bundle bundle0 = m0.g;
            ActivityResult activityResult0 = (ActivityResult)e.getParcelable(bundle0, s, ActivityResult.class);
            if(activityResult0 != null) {
                bundle0.remove(s);
                c0.onActivityResult(b0.parseResult(activityResult0.getResultCode(), activityResult0.getData()));
            }
        }
        else {
            if(Lifecycle.Event.ON_STOP == lifecycle$Event0) {
                m0.e.remove(s);
                return;
            }
            if(Lifecycle.Event.ON_DESTROY == lifecycle$Event0) {
                m0.unregister$activity_release(s);
            }
        }
    }
}

