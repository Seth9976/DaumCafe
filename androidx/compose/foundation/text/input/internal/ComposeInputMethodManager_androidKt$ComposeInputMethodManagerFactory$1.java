package androidx.compose.foundation.text.input.internal;

import U7.l;
import android.os.Build.VERSION;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "view", "Landroidx/compose/foundation/text/input/internal/r;", "invoke", "(Landroid/view/View;)Landroidx/compose/foundation/text/input/internal/r;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposeInputMethodManager_androidKt.ComposeInputMethodManagerFactory.1 extends Lambda implements l {
    public static final ComposeInputMethodManager_androidKt.ComposeInputMethodManagerFactory.1 INSTANCE;

    static {
        ComposeInputMethodManager_androidKt.ComposeInputMethodManagerFactory.1.INSTANCE = new ComposeInputMethodManager_androidKt.ComposeInputMethodManagerFactory.1();
    }

    public ComposeInputMethodManager_androidKt.ComposeInputMethodManagerFactory.1() {
        super(1);
    }

    public final r invoke(View view0) {
        return Build.VERSION.SDK_INT >= 34 ? new w(view0) : new u(view0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((View)object0));
    }
}

