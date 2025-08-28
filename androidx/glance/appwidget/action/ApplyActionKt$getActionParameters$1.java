package androidx.glance.appwidget.action;

import U7.l;
import a1.f;
import a1.j;
import android.os.Build.VERSION;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"La1/f;", "params", "invoke", "(La1/f;)La1/f;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ApplyActionKt.getActionParameters.1 extends Lambda implements l {
    final g $this_getActionParameters;

    public ApplyActionKt.getActionParameters.1(g g0) {
        this.$this_getActionParameters = g0;
        super(1);
    }

    public final f invoke(f f0) {
        if(Build.VERSION.SDK_INT < 0x1F) {
            f0 = a1.g.toMutableParameters(f0);
            ((j)f0).set(x.getToggleableStateKey(), Boolean.valueOf(!this.$this_getActionParameters.getChecked()));
        }
        return f0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((f)object0));
    }
}

