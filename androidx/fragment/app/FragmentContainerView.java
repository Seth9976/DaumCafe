package androidx.fragment.app;

import Y0.b;
import Y0.c;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View.OnApplyWindowInsetsListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.G0;
import androidx.core.view.K1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001:B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u00A2\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\u0004\u0010\nB!\b\u0010\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\f\u001A\u00020\u000B\u00A2\u0006\u0004\b\u0004\u0010\rJ\u0019\u0010\u0011\u001A\u00020\u00102\b\u0010\u000F\u001A\u0004\u0018\u00010\u000EH\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001A\u00020\u00102\b\u0010\u0014\u001A\u0004\u0018\u00010\u0013H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0017H\u0017\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0017\u0010\u001B\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u0017H\u0017\u00A2\u0006\u0004\b\u001B\u0010\u001AJ\u0017\u0010\u001E\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0017\u0010 \u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b \u0010\u001FJ\u0017\u0010#\u001A\u00020\u00102\u0006\u0010\"\u001A\u00020!H\u0001\u00A2\u0006\u0004\b#\u0010$J)\u0010)\u001A\u00020\u00102\u0006\u0010%\u001A\u00020\u001C2\u0006\u0010&\u001A\u00020\b2\b\u0010(\u001A\u0004\u0018\u00010\'H\u0016\u00A2\u0006\u0004\b)\u0010*J\u0017\u0010+\u001A\u00020\u00102\u0006\u0010&\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b+\u0010,J\u0017\u0010-\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b-\u0010\u001FJ\u0017\u0010.\u001A\u00020\u00102\u0006\u0010\u001D\u001A\u00020\u001CH\u0016\u00A2\u0006\u0004\b.\u0010\u001FJ\u001F\u00101\u001A\u00020\u00102\u0006\u0010/\u001A\u00020\b2\u0006\u00100\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b1\u00102J\u001F\u00103\u001A\u00020\u00102\u0006\u0010/\u001A\u00020\b2\u0006\u00100\u001A\u00020\bH\u0016\u00A2\u0006\u0004\b3\u00102J\u000F\u00104\u001A\u00020\u0010H\u0016\u00A2\u0006\u0004\b4\u00105J\u0019\u00108\u001A\u00028\u0000\"\n\b\u0000\u00107*\u0004\u0018\u000106\u00A2\u0006\u0004\b8\u00109\u00A8\u0006;"}, d2 = {"Landroidx/fragment/app/FragmentContainerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/fragment/app/A0;", "fm", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroidx/fragment/app/A0;)V", "Landroid/animation/LayoutTransition;", "transition", "Lkotlin/L;", "setLayoutTransition", "(Landroid/animation/LayoutTransition;)V", "Landroid/view/View$OnApplyWindowInsetsListener;", "listener", "setOnApplyWindowInsetsListener", "(Landroid/view/View$OnApplyWindowInsetsListener;)V", "Landroid/view/WindowInsets;", "insets", "onApplyWindowInsets", "(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;", "dispatchApplyWindowInsets", "Landroid/view/View;", "view", "startViewTransition", "(Landroid/view/View;)V", "endViewTransition", "", "drawDisappearingViewsFirst", "setDrawDisappearingViewsLast", "(Z)V", "child", "index", "Landroid/view/ViewGroup$LayoutParams;", "params", "addView", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "removeViewAt", "(I)V", "removeViewInLayout", "removeView", "start", "count", "removeViews", "(II)V", "removeViewsInLayout", "removeAllViewsInLayout", "()V", "Landroidx/fragment/app/J;", "F", "getFragment", "()Landroidx/fragment/app/J;", "androidx/fragment/app/T", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class FragmentContainerView extends FrameLayout {
    public final ArrayList b;
    public final ArrayList c;
    public View.OnApplyWindowInsetsListener d;
    public boolean e;

    public FragmentContainerView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = true;
    }

    public FragmentContainerView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public FragmentContainerView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        String s1;
        super(context0, attributeSet0, v);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = true;
        if(attributeSet0 != null) {
            String s = attributeSet0.getClassAttribute();
            int[] arr_v = c.FragmentContainerView;
            A.checkNotNullExpressionValue(arr_v, "FragmentContainerView");
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, arr_v, 0, 0);
            if(s == null) {
                s = typedArray0.getString(c.FragmentContainerView_android_name);
                s1 = "android:name";
            }
            else {
                s1 = "class";
            }
            typedArray0.recycle();
            if(s != null && !this.isInEditMode()) {
                throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + s1 + "=\"" + s + '\"');
            }
        }
    }

    public FragmentContainerView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public FragmentContainerView(Context context0, AttributeSet attributeSet0, A0 a00) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(attributeSet0, "attrs");
        A.checkNotNullParameter(a00, "fm");
        super(context0, attributeSet0);
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.e = true;
        String s = attributeSet0.getClassAttribute();
        int[] arr_v = c.FragmentContainerView;
        A.checkNotNullExpressionValue(arr_v, "FragmentContainerView");
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, arr_v, 0, 0);
        if(s == null) {
            s = typedArray0.getString(c.FragmentContainerView_android_name);
        }
        String s1 = typedArray0.getString(c.FragmentContainerView_android_tag);
        typedArray0.recycle();
        int v = this.getId();
        if(s != null && a00.findFragmentById(v) == null) {
            if(v == -1) {
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + s + (s1 == null ? "" : " with tag " + s1));
            }
            J j0 = a00.getFragmentFactory().instantiate(context0.getClassLoader(), s);
            A.checkNotNullExpressionValue(j0, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            j0.mFragmentId = v;
            j0.mContainerId = v;
            j0.mTag = s1;
            j0.mFragmentManager = a00;
            j0.mHost = a00.getHost();
            j0.onInflate(context0, attributeSet0, null);
            a00.beginTransaction().setReorderingAllowed(true).add(this, j0, s1).commitNowAllowingStateLoss();
        }
        a00.onContainerAvailable(this);
    }

    public final void a(View view0) {
        if(this.c.contains(view0)) {
            this.b.add(view0);
        }
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        A.checkNotNullParameter(view0, "child");
        Object object0 = view0.getTag(b.fragment_container_view_tag);
        if((object0 instanceof J ? ((J)object0) : null) == null) {
            throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view0 + " is not associated with a Fragment.").toString());
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets0) {
        K1 k11;
        A.checkNotNullParameter(windowInsets0, "insets");
        K1 k10 = K1.toWindowInsetsCompat(windowInsets0);
        A.checkNotNullExpressionValue(k10, "toWindowInsetsCompat(insets)");
        View.OnApplyWindowInsetsListener view$OnApplyWindowInsetsListener0 = this.d;
        if(view$OnApplyWindowInsetsListener0 == null) {
            k11 = G0.onApplyWindowInsets(this, k10);
        }
        else {
            A.checkNotNull(view$OnApplyWindowInsetsListener0);
            k11 = K1.toWindowInsetsCompat(T.INSTANCE.onApplyWindowInsets(view$OnApplyWindowInsetsListener0, this, windowInsets0));
        }
        A.checkNotNullExpressionValue(k11, "if (applyWindowInsetsLis…, insetsCompat)\n        }");
        if(!k11.isConsumed()) {
            int v = this.getChildCount();
            for(int v1 = 0; v1 < v; ++v1) {
                G0.dispatchApplyWindowInsets(this.getChildAt(v1), k11);
            }
        }
        return windowInsets0;
    }

    @Override  // android.view.ViewGroup
    public final void dispatchDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        if(this.e) {
            for(Object object0: this.b) {
                super.drawChild(canvas0, ((View)object0), this.getDrawingTime());
            }
        }
        super.dispatchDraw(canvas0);
    }

    @Override  // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas0, View view0, long v) {
        A.checkNotNullParameter(canvas0, "canvas");
        A.checkNotNullParameter(view0, "child");
        return !this.e || (this.b.isEmpty() || !this.b.contains(view0)) ? super.drawChild(canvas0, view0, v) : false;
    }

    @Override  // android.view.ViewGroup
    public void endViewTransition(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.c.remove(view0);
        if(this.b.remove(view0)) {
            this.e = true;
        }
        super.endViewTransition(view0);
    }

    public final J getFragment() {
        return A0.findFragmentManager(this).findFragmentById(this.getId());
    }

    @Override  // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets0) {
        A.checkNotNullParameter(windowInsets0, "insets");
        return windowInsets0;
    }

    @Override  // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for(int v = this.getChildCount() - 1; -1 < v; --v) {
            View view0 = this.getChildAt(v);
            A.checkNotNullExpressionValue(view0, "view");
            this.a(view0);
        }
        super.removeAllViewsInLayout();
    }

    @Override  // android.view.ViewGroup
    public void removeView(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.a(view0);
        super.removeView(view0);
    }

    @Override  // android.view.ViewGroup
    public void removeViewAt(int v) {
        View view0 = this.getChildAt(v);
        A.checkNotNullExpressionValue(view0, "view");
        this.a(view0);
        super.removeViewAt(v);
    }

    @Override  // android.view.ViewGroup
    public void removeViewInLayout(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.a(view0);
        super.removeViewInLayout(view0);
    }

    @Override  // android.view.ViewGroup
    public void removeViews(int v, int v1) {
        for(int v2 = v; v2 < v + v1; ++v2) {
            View view0 = this.getChildAt(v2);
            A.checkNotNullExpressionValue(view0, "view");
            this.a(view0);
        }
        super.removeViews(v, v1);
    }

    @Override  // android.view.ViewGroup
    public void removeViewsInLayout(int v, int v1) {
        for(int v2 = v; v2 < v + v1; ++v2) {
            View view0 = this.getChildAt(v2);
            A.checkNotNullExpressionValue(view0, "view");
            this.a(view0);
        }
        super.removeViewsInLayout(v, v1);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.e = z;
    }

    @Override  // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition0) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override  // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener view$OnApplyWindowInsetsListener0) {
        this.d = view$OnApplyWindowInsetsListener0;
    }

    @Override  // android.view.ViewGroup
    public void startViewTransition(View view0) {
        A.checkNotNullParameter(view0, "view");
        if(view0.getParent() == this) {
            this.c.add(view0);
        }
        super.startViewTransition(view0);
    }
}

