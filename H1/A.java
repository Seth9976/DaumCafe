package h1;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.navigation.s;
import kotlin.jvm.internal.A;
import o7.i;

public abstract class a {
    public static final J0 create(Context context0, J0 j00) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(j00, "delegateFactory");
        while(context0 instanceof ContextWrapper) {
            if(context0 instanceof ComponentActivity) {
                J0 j01 = i.createInternal(((ComponentActivity)context0), j00);
                A.checkNotNullExpressionValue(j01, "createInternal(\n        … */ delegateFactory\n    )");
                return j01;
            }
            context0 = ((ContextWrapper)context0).getBaseContext();
            A.checkNotNullExpressionValue(context0, "ctx.baseContext");
        }
        throw new IllegalStateException("Expected an activity context for creating a HiltViewModelFactory but instead found: " + context0);
    }

    public static final J0 create(Context context0, s s0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s0, "navBackStackEntry");
        return a.create(context0, s0.getDefaultViewModelProviderFactory());
    }
}

