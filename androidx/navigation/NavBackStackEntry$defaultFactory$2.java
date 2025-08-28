package androidx.navigation;

import U7.a;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0;", "invoke", "()Landroidx/lifecycle/x0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavBackStackEntry.defaultFactory.2 extends Lambda implements a {
    public NavBackStackEntry.defaultFactory.2(s s0) {
        s.this = s0;
        super(0);
    }

    public final x0 invoke() {
        Context context0 = s.access$getContext$p(s.this);
        Application application0 = null;
        Context context1 = context0 == null ? null : context0.getApplicationContext();
        if(context1 instanceof Application) {
            application0 = (Application)context1;
        }
        Bundle bundle0 = s.this.getArguments();
        return new x0(application0, s.this, bundle0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

