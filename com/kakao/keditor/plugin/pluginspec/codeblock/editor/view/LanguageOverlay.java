package com.kakao.keditor.plugin.pluginspec.codeblock.editor.view;

import U7.a;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.kakao.common.view.SoftInputInfo;
import com.kakao.common.view.SoftInputWindowFrameDetector;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\u001F\u0010\u0010\u001A\u00020\u000B2\u0010\b\u0002\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u000E¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\b\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u001B\u0010\u001A\u001A\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001B\u001A\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u001B\u0010\u0014R\"\u0010\u001D\u001A\u00020\u001C8\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001D\u0010\u001F\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/LanguageOverlay;", "", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "frameDetector", "Landroid/view/View;", "rootView", "Landroid/view/ViewGroup;", "overlayFrameView", "content", "<init>", "(Lcom/kakao/common/view/SoftInputWindowFrameDetector;Landroid/view/View;Landroid/view/ViewGroup;Landroid/view/View;)V", "Lkotlin/L;", "show", "()V", "Lkotlin/Function0;", "block", "dismiss", "(LU7/a;)V", "Lcom/kakao/common/view/SoftInputWindowFrameDetector;", "Landroid/view/View;", "Landroid/view/ViewGroup;", "Landroid/widget/PopupWindow;", "window$delegate", "Lkotlin/l;", "getWindow", "()Landroid/widget/PopupWindow;", "window", "contentHolder", "", "isShowing", "Z", "()Z", "setShowing", "(Z)V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class LanguageOverlay {
    private final View content;
    private ViewGroup contentHolder;
    private final SoftInputWindowFrameDetector frameDetector;
    private boolean isShowing;
    private final ViewGroup overlayFrameView;
    private final View rootView;
    private final l window$delegate;

    public LanguageOverlay(SoftInputWindowFrameDetector softInputWindowFrameDetector0, View view0, ViewGroup viewGroup0, View view1) {
        A.checkNotNullParameter(softInputWindowFrameDetector0, "frameDetector");
        A.checkNotNullParameter(view0, "rootView");
        A.checkNotNullParameter(viewGroup0, "overlayFrameView");
        A.checkNotNullParameter(view1, "content");
        super();
        this.frameDetector = softInputWindowFrameDetector0;
        this.rootView = view0;
        this.overlayFrameView = viewGroup0;
        this.content = view1;
        this.window$delegate = n.lazy(com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay.window.2.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/PopupWindow;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay.window.2 extends Lambda implements a {
            public static final com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay.window.2 INSTANCE;

            static {
                com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay.window.2.INSTANCE = new com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay.window.2();
            }

            public com.kakao.keditor.plugin.pluginspec.codeblock.editor.view.LanguageOverlay.window.2() {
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

    public static void dismiss$default(LanguageOverlay languageOverlay0, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = null;
        }
        languageOverlay0.dismiss(a0);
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

    public final void show() {
        ViewGroup viewGroup0 = this.contentHolder;
        if(viewGroup0 == null) {
            this.contentHolder = new FrameLayout(this.content.getContext());
        }
        else if(viewGroup0 != null) {
            viewGroup0.removeAllViews();
        }
        ViewGroup viewGroup1 = this.contentHolder;
        if(viewGroup1 != null) {
            viewGroup1.addView(this.content);
        }
        if(!this.isShowing) {
            if(SoftInputInfo.INSTANCE.useInsetListenerMethod() || !this.frameDetector.getHasValidFrame()) {
                Object object0 = this.rootView.getContext().getSystemService("window");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.WindowManager");
                Rect rect0 = ((WindowManager)object0).getCurrentWindowMetrics().getBounds();
                A.checkNotNullExpressionValue(rect0, "getBounds(...)");
                Point point0 = new Point();
                point0.x = rect0.width();
                point0.y = rect0.height();
                this.overlayFrameView.addView(this.contentHolder);
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.overlayFrameView.getLayoutParams();
                viewGroup$LayoutParams0.width = point0.x;
                viewGroup$LayoutParams0.height = this.frameDetector.getKeyboardHeight();
            }
            else {
                this.getWindow().setContentView(this.contentHolder);
                this.getWindow().setWidth(this.frameDetector.getRight() - this.frameDetector.getLeft());
                this.getWindow().setHeight(this.frameDetector.getKeyboardHeight());
                this.getWindow().showAtLocation(this.rootView, 0, this.frameDetector.getLeft(), this.frameDetector.getTop());
            }
        }
        else if(!SoftInputInfo.INSTANCE.useInsetListenerMethod() && this.frameDetector.getHasValidFrame()) {
            this.getWindow().setContentView(this.contentHolder);
        }
        else {
            this.overlayFrameView.removeAllViews();
            this.overlayFrameView.addView(this.contentHolder);
        }
        this.isShowing = true;
    }
}

