package androidx.navigation.fragment;

import U7.a;
import android.os.Bundle;
import androidx.fragment.app.J;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Args", "Landroid/os/Bundle;", "invoke", "()Landroid/os/Bundle;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class FragmentNavArgsLazyKt.navArgs.1 extends Lambda implements a {
    final J $this_navArgs;

    public FragmentNavArgsLazyKt.navArgs.1(J j0) {
        this.$this_navArgs = j0;
        super(0);
    }

    public final Bundle invoke() {
        Bundle bundle0 = this.$this_navArgs.getArguments();
        if(bundle0 == null) {
            throw new IllegalStateException("Fragment " + this.$this_navArgs + " has null arguments");
        }
        return bundle0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

