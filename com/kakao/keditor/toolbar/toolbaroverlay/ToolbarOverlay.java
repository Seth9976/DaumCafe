package com.kakao.keditor.toolbar.toolbaroverlay;

import U7.a;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.kakao.common.view.ScreenKt;
import com.kakao.common.view.SoftInputInfo;
import com.kakao.common.view.SoftInputWindowFrameDetector;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\f\u001A\u00020\u000B2\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b2\u0006\u0010\n\u001A\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001F\u0010\u0010\u001A\u00020\u000B2\u0010\b\u0002\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u000E¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001B\u0010\u0018\u001A\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001A\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0019\u0010\u001AR\"\u0010\u001C\u001A\u00020\u001B8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001C\u0010\u001D\u001A\u0004\b\u001C\u0010\u001E\"\u0004\b\u001F\u0010 ¨\u0006!"}, d2 = {"Lcom/kakao/keditor/toolbar/toolbaroverlay/ToolbarOverlay;", "", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "frameDetector", "<init>", "(Lcom/kakao/common/view/SoftInputWindowFrameDetector;)V", "Landroid/view/View;", "onVisibleSoftInput", "Landroid/view/ViewGroup;", "onInVisibleSoftInput", "content", "Lkotlin/L;", "show", "(Landroid/view/View;Landroid/view/ViewGroup;Landroid/view/View;)V", "Lkotlin/Function0;", "block", "dismiss", "(LU7/a;)V", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "Landroid/widget/PopupWindow;", "window$delegate", "Lkotlin/l;", "getWindow", "()Landroid/widget/PopupWindow;", "window", "contentHolder", "Landroid/view/ViewGroup;", "", "isShowing", "Z", "()Z", "setShowing", "(Z)V", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public class ToolbarOverlay {
    private ViewGroup contentHolder;
    private final SoftInputWindowFrameDetector frameDetector;
    private boolean isShowing;
    private final l window$delegate;

    public ToolbarOverlay(SoftInputWindowFrameDetector softInputWindowFrameDetector0) {
        A.checkNotNullParameter(softInputWindowFrameDetector0, "frameDetector");
        super();
        this.frameDetector = softInputWindowFrameDetector0;
        this.window$delegate = n.lazy(com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay.window.2.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/PopupWindow;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay.window.2 extends Lambda implements a {
            public static final com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay.window.2 INSTANCE;

            static {
                com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay.window.2.INSTANCE = new com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay.window.2();
            }

            public com.kakao.keditor.toolbar.toolbaroverlay.ToolbarOverlay.window.2() {
                super(0);
            }

            public final PopupWindow invoke() {
                return new PopupWindow(0, 0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final void dismiss(a a0) {
        this.getWindow().dismiss();
        ViewGroup viewGroup0 = this.contentHolder;
        if(viewGroup0 != null) {
            ViewParent viewParent0 = viewGroup0.getParent();
            if(viewParent0 != null) {
                A.checkNotNull(viewParent0);
                if(viewParent0 instanceof ViewGroup) {
                    ((ViewGroup)viewParent0).removeView(this.contentHolder);
                    ViewGroup.LayoutParams viewGroup$LayoutParams0 = ((ViewGroup)viewParent0).getLayoutParams();
                    viewGroup$LayoutParams0.width = 0;
                    viewGroup$LayoutParams0.height = 0;
                }
            }
            viewGroup0.removeAllViews();
        }
        this.contentHolder = null;
        this.isShowing = false;
        if(a0 != null) {
            a0.invoke();
        }
    }

    public static void dismiss$default(ToolbarOverlay toolbarOverlay0, a a0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
        }
        if((v & 1) != 0) {
            a0 = null;
        }
        toolbarOverlay0.dismiss(a0);
    }

    private final PopupWindow getWindow() {
        return (PopupWindow)this.window$delegate.getValue();
    }

    public final boolean isShowing() {
        return this.isShowing;
    }

    public final void setShowing(boolean z) {
        this.isShowing = z;
    }

    public final void show(View view0, ViewGroup viewGroup0, View view1) {
        A.checkNotNullParameter(view0, "onVisibleSoftInput");
        A.checkNotNullParameter(viewGroup0, "onInVisibleSoftInput");
        A.checkNotNullParameter(view1, "content");
        ViewGroup viewGroup1 = this.contentHolder;
        if(viewGroup1 == null) {
            this.contentHolder = new FrameLayout(view1.getContext());
        }
        else if(viewGroup1 != null) {
            viewGroup1.removeAllViews();
        }
        ViewGroup viewGroup2 = this.contentHolder;
        if(viewGroup2 != null) {
            viewGroup2.addView(view1);
        }
        if(!this.isShowing) {
            if(SoftInputInfo.INSTANCE.useInsetListenerMethod() || !this.frameDetector.getHasValidFrame()) {
                Point point0 = new Point();
                Context context0 = view0.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                point0.x = ScreenKt.getScreenWidth(context0);
                Context context1 = view0.getContext();
                A.checkNotNullExpressionValue(context1, "getContext(...)");
                point0.y = ScreenKt.getScreenHeight(context1);
                viewGroup0.addView(this.contentHolder);
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = viewGroup0.getLayoutParams();
                viewGroup$LayoutParams0.width = point0.x;
                viewGroup$LayoutParams0.height = this.frameDetector.getKeyboardHeight();
            }
            else {
                this.getWindow().setContentView(this.contentHolder);
                this.getWindow().setWidth(this.frameDetector.getRight() - this.frameDetector.getLeft());
                this.getWindow().setHeight(this.frameDetector.getKeyboardHeight());
                this.getWindow().showAtLocation(view0, 0, this.frameDetector.getLeft(), this.frameDetector.getTop());
            }
        }
        else if(!SoftInputInfo.INSTANCE.useInsetListenerMethod() && this.frameDetector.getHasValidFrame()) {
            this.getWindow().setContentView(this.contentHolder);
        }
        else {
            viewGroup0.removeAllViews();
            viewGroup0.addView(this.contentHolder);
        }
        this.isShowing = true;
    }
}

