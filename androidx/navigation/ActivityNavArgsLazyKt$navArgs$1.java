package androidx.navigation;

import U7.a;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "Args", "Landroid/os/Bundle;", "invoke", "()Landroid/os/Bundle;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ActivityNavArgsLazyKt.navArgs.1 extends Lambda implements a {
    final Activity $this_navArgs;

    public ActivityNavArgsLazyKt.navArgs.1(Activity activity0) {
        this.$this_navArgs = activity0;
        super(0);
    }

    public final Bundle invoke() {
        Bundle bundle0;
        Intent intent0 = this.$this_navArgs.getIntent();
        if(intent0 == null) {
            bundle0 = null;
        }
        else {
            Activity activity0 = this.$this_navArgs;
            bundle0 = intent0.getExtras();
            if(bundle0 == null) {
                throw new IllegalStateException("Activity " + activity0 + " has null extras in " + intent0);
            }
        }
        if(bundle0 == null) {
            throw new IllegalStateException("Activity " + this.$this_navArgs + " has a null Intent");
        }
        return bundle0;
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

