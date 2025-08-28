package androidx.navigation;

import U7.l;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/navigation/NavController;", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class Navigation.findViewNavController.2 extends Lambda implements l {
    public static final Navigation.findViewNavController.2 INSTANCE;

    static {
        Navigation.findViewNavController.2.INSTANCE = new Navigation.findViewNavController.2();
    }

    public Navigation.findViewNavController.2() {
        super(1);
    }

    public final NavController invoke(View view0) {
        A.checkNotNullParameter(view0, "it");
        return w0.access$getViewNavController(w0.INSTANCE, view0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((View)object0));
    }
}

