package M0;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.ViewKt;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final int a;
    public static final int b;

    static {
        a.a = d.pooling_container_listener_holder_tag;
        a.b = d.is_pooling_container_tag;
    }

    public static final c a(View view0) {
        int v = a.a;
        c c0 = (c)view0.getTag(v);
        if(c0 == null) {
            c0 = new c();
            view0.setTag(v, c0);
        }
        return c0;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static final void addPoolingContainerListener(View view0, b b0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(b0, "listener");
        a.a(view0).addListener(b0);
    }

    public static final void callPoolingContainerOnRelease(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        for(Object object0: ViewKt.getAllViews(view0)) {
            a.a(((View)object0)).onRelease();
        }
    }

    public static final void callPoolingContainerOnReleaseForChildren(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "<this>");
        for(Object object0: ViewGroupKt.getChildren(viewGroup0)) {
            a.a(((View)object0)).onRelease();
        }
    }

    public static final boolean isPoolingContainer(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        Object object0 = view0.getTag(a.b);
        Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    public static final boolean isWithinPoolingContainer(View view0) {
        A.checkNotNullParameter(view0, "<this>");
        for(Object object0: ViewKt.getAncestors(view0)) {
            if(((ViewParent)object0) instanceof View && a.isPoolingContainer(((View)(((ViewParent)object0))))) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @SuppressLint({"ExecutorRegistration"})
    public static final void removePoolingContainerListener(View view0, b b0) {
        A.checkNotNullParameter(view0, "<this>");
        A.checkNotNullParameter(b0, "listener");
        a.a(view0).removeListener(b0);
    }

    public static final void setPoolingContainer(View view0, boolean z) {
        A.checkNotNullParameter(view0, "<this>");
        view0.setTag(a.b, Boolean.valueOf(z));
    }
}

