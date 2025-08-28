package androidx.navigation.compose;

import U7.a;
import android.content.Context;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.i;
import androidx.compose.runtime.saveable.k;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.navigation.NavController;
import androidx.navigation.Navigator;
import androidx.navigation.Q;
import java.util.Arrays;

public abstract class NavHostControllerKt {
    public static final Q access$createNavController(Context context0) {
        Q q0 = new Q(context0);
        q0.getNavigatorProvider().addNavigator(new e(q0.getNavigatorProvider()));
        q0.getNavigatorProvider().addNavigator(new g());
        q0.getNavigatorProvider().addNavigator(new m());
        return q0;
    }

    public static final a2 currentBackStackEntryAsState(NavController navController0, o o0, int v) {
        return N1.collectAsState(navController0.getCurrentBackStackEntryFlow(), null, null, o0, 0x30, 2);
    }

    public static final Q rememberNavController(Navigator[] arr_navigator, o o0, int v) {
        Context context0 = (Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        Object[] arr_object = Arrays.copyOf(arr_navigator, arr_navigator.length);
        NavHostControllerKt.NavControllerSaver.2 navHostControllerKt$NavControllerSaver$20 = new NavHostControllerKt.NavControllerSaver.2(context0);
        i i0 = k.Saver(NavHostControllerKt.NavControllerSaver.1.INSTANCE, navHostControllerKt$NavControllerSaver$20);
        boolean z = ((s)o0).changedInstance(context0);
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = new a(context0) {
                final Context $context;

                {
                    this.$context = context0;
                    super(0);
                }

                public final Q invoke() {
                    return NavHostControllerKt.access$createNavController(this.$context);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }
            };
            ((s)o0).updateRememberedValue(object0);
        }
        Q q0 = (Q)RememberSaveableKt.rememberSaveable(arr_object, i0, null, ((a)object0), ((s)o0), 0, 4);
        for(int v1 = 0; v1 < arr_navigator.length; ++v1) {
            q0.getNavigatorProvider().addNavigator(arr_navigator[v1]);
        }
        return q0;
    }
}

