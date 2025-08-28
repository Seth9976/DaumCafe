package androidx.navigation;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle.State;
import java.util.UUID;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class p {
    public p(s s0) {
        super();
    }

    public final androidx.navigation.s create(Context context0, NavDestination navDestination0, Bundle bundle0, Lifecycle.State lifecycle$State0, u0 u00, String s, Bundle bundle1) {
        A.checkNotNullParameter(navDestination0, "destination");
        A.checkNotNullParameter(lifecycle$State0, "hostLifecycleState");
        A.checkNotNullParameter(s, "id");
        return new androidx.navigation.s(context0, navDestination0, bundle0, lifecycle$State0, u00, s, bundle1, null);
    }

    public static androidx.navigation.s create$default(p p0, Context context0, NavDestination navDestination0, Bundle bundle0, Lifecycle.State lifecycle$State0, u0 u00, String s, Bundle bundle1, int v, Object object0) {
        Bundle bundle2 = (v & 4) == 0 ? bundle0 : null;
        Lifecycle.State lifecycle$State1 = (v & 8) == 0 ? lifecycle$State0 : Lifecycle.State.CREATED;
        u0 u01 = (v & 16) == 0 ? u00 : null;
        if((v & 0x20) != 0) {
            String s1 = UUID.randomUUID().toString();
            A.checkNotNullExpressionValue(s1, "randomUUID().toString()");
            return (v & 0x40) == 0 ? p0.create(context0, navDestination0, bundle2, lifecycle$State1, u01, s1, bundle1) : p0.create(context0, navDestination0, bundle2, lifecycle$State1, u01, s1, null);
        }
        return (v & 0x40) == 0 ? p0.create(context0, navDestination0, bundle2, lifecycle$State1, u01, s, bundle1) : p0.create(context0, navDestination0, bundle2, lifecycle$State1, u01, s, null);
    }
}

