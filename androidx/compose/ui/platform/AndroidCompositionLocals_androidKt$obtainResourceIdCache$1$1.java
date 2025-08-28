package androidx.compose.ui.platform;

import U7.l;
import android.content.Context;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/a0;", "Landroidx/compose/runtime/Y;", "invoke", "(Landroidx/compose/runtime/a0;)Landroidx/compose/runtime/Y;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidCompositionLocals_androidKt.obtainResourceIdCache.1.1 extends Lambda implements l {
    final c0 $callbacks;
    final Context $context;

    public AndroidCompositionLocals_androidKt.obtainResourceIdCache.1.1(Context context0, c0 c00) {
        this.$context = context0;
        this.$callbacks = c00;
        super(1);
    }

    public final Y invoke(a0 a00) {
        this.$context.getApplicationContext().registerComponentCallbacks(this.$callbacks);
        return new b0(this.$context, this.$callbacks);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((a0)object0));
    }
}

