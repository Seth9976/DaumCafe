package androidx.compose.ui.viewinterop;

import U7.l;
import android.view.View;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "Lkotlin/L;", "invoke", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidView_androidKt.NoOpUpdate.1 extends Lambda implements l {
    public static final AndroidView_androidKt.NoOpUpdate.1 INSTANCE;

    static {
        AndroidView_androidKt.NoOpUpdate.1.INSTANCE = new AndroidView_androidKt.NoOpUpdate.1();
    }

    public AndroidView_androidKt.NoOpUpdate.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((View)object0));
        return L.INSTANCE;
    }

    public final void invoke(View view0) {
    }
}

