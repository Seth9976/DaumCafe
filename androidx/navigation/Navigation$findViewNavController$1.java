package androidx.navigation;

import U7.l;
import android.view.View;
import android.view.ViewParent;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/view/View;", "it", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class Navigation.findViewNavController.1 extends Lambda implements l {
    public static final Navigation.findViewNavController.1 INSTANCE;

    static {
        Navigation.findViewNavController.1.INSTANCE = new Navigation.findViewNavController.1();
    }

    public Navigation.findViewNavController.1() {
        super(1);
    }

    public final View invoke(View view0) {
        A.checkNotNullParameter(view0, "it");
        ViewParent viewParent0 = view0.getParent();
        return viewParent0 instanceof View ? ((View)viewParent0) : null;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((View)object0));
    }
}

