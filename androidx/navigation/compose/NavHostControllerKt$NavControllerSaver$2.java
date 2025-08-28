package androidx.navigation.compose;

import U7.l;
import android.content.Context;
import android.os.Bundle;
import androidx.navigation.Q;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/os/Bundle;", "it", "Landroidx/navigation/Q;", "invoke", "(Landroid/os/Bundle;)Landroidx/navigation/Q;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavHostControllerKt.NavControllerSaver.2 extends Lambda implements l {
    final Context $context;

    public NavHostControllerKt.NavControllerSaver.2(Context context0) {
        this.$context = context0;
        super(1);
    }

    public final Q invoke(Bundle bundle0) {
        Q q0 = NavHostControllerKt.access$createNavController(this.$context);
        q0.restoreState(bundle0);
        return q0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Bundle)object0));
    }
}

