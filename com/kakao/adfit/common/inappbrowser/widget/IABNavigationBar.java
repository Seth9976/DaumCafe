package com.kakao.adfit.common.inappbrowser.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.MeasureSpec;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.kakao.adfit.ads.R.dimen;
import com.kakao.adfit.ads.R.drawable;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import u0.h;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000FB\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u00062\u0006\u0010\u000E\u001A\u00020\rH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u000F\u0010\u000F\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000F\u0010\fJ\u0017\u0010\u000F\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u0011H\u0002\u00A2\u0006\u0004\b\u000F\u0010\u0013J\u0017\u0010\u0016\u001A\u00020\n2\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001A\u001A\u00020\n2\u0006\u0010\u0019\u001A\u00020\u0018H\u0014\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0015\u0010\u000B\u001A\u00020\n2\u0006\u0010\u001C\u001A\u00020\u0011\u00A2\u0006\u0004\b\u000B\u0010\u001DJ\u0015\u0010\u001E\u001A\u00020\n2\u0006\u0010\u0012\u001A\u00020\u0011\u00A2\u0006\u0004\b\u001E\u0010\u001DJ\r\u0010\u001E\u001A\u00020\n\u00A2\u0006\u0004\b\u001E\u0010\fJ\u0015\u0010\u000F\u001A\u00020\n2\u0006\u0010 \u001A\u00020\u001F\u00A2\u0006\u0004\b\u000F\u0010!R\u0016\u0010#\u001A\u00020\r8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u000F\u0010\"R\u0016\u0010&\u001A\u00020$8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u001E\u0010%R\u0016\u0010\'\u001A\u00020$8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u000B\u0010%R\u0016\u0010)\u001A\u00020\r8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b(\u0010\"R\u0016\u0010+\u001A\u00020\r8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b*\u0010\"R\u0016\u0010-\u001A\u00020\r8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b,\u0010\"R\u0018\u00100\u001A\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001A\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b2\u00103\u00A8\u00065"}, d2 = {"Lcom/kakao/adfit/common/inappbrowser/widget/IABNavigationBar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "c", "()V", "Landroid/view/View;", "menuLayout", "a", "(Landroid/view/View;)I", "", "url", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/kakao/adfit/common/inappbrowser/widget/IABNavigationBar$a;", "listener", "setOnItemClickListener", "(Lcom/kakao/adfit/common/inappbrowser/widget/IABNavigationBar$a;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "title", "(Ljava/lang/String;)V", "b", "Landroid/webkit/WebView;", "webView", "(Landroid/webkit/WebView;)V", "Landroid/view/View;", "closeButton", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "titleView", "addressView", "d", "backButton", "e", "forwardButton", "f", "moreButton", "g", "Lcom/kakao/adfit/common/inappbrowser/widget/IABNavigationBar$a;", "itemClickListener", "Landroid/widget/PopupWindow;", "h", "Landroid/widget/PopupWindow;", "popupView", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class IABNavigationBar extends LinearLayout {
    public interface a {
        void a();

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();
    }

    private View a;
    private TextView b;
    private TextView c;
    private View d;
    private View e;
    private View f;
    private a g;
    private PopupWindow h;

    public IABNavigationBar(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public IABNavigationBar(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public IABNavigationBar(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        LayoutInflater.from(context0).inflate(layout.adfit_web_layout_navigation, this, true);
        View view0 = this.findViewById(id.webview_navi_close_button);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.webview_navi_close_button)");
        this.a = view0;
        View view1 = this.findViewById(id.webview_navi_title);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.webview_navi_title)");
        this.b = (TextView)view1;
        View view2 = this.findViewById(id.webview_navi_address);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.webview_navi_address)");
        this.c = (TextView)view2;
        View view3 = this.findViewById(id.webview_navi_back_button);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.webview_navi_back_button)");
        this.d = view3;
        View view4 = this.findViewById(id.webview_navi_forward_button);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.webview_navi_forward_button)");
        this.e = view4;
        View view5 = this.findViewById(id.webview_navi_more_button);
        A.checkNotNullExpressionValue(view5, "findViewById(R.id.webview_navi_more_button)");
        this.f = view5;
        this.a.setOnClickListener(new b(this, 4));
        this.d.setOnClickListener(new b(this, 5));
        this.d.setEnabled(false);
        this.e.setOnClickListener(new b(this, 6));
        this.e.setEnabled(false);
        this.f.setOnClickListener(new b(this, 7));
    }

    public IABNavigationBar(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final int a(View view0) {
        view0.measure(View.MeasureSpec.makeMeasureSpec(view0.getResources().getDimensionPixelSize(dimen.adfit_webview_menu_max_width), 0x80000000), 0);
        return view0.getMeasuredWidth();
    }

    private final String a(String s) {
        try {
            String s1 = new URL(s).getHost();
            A.checkNotNullExpressionValue(s1, "URL(url).host");
            return s1;
        }
        catch(MalformedURLException unused_ex) {
            int v = T.indexOf$default(s, "://", 0, false, 6, null);
            if(v > 0) {
                s = s.substring(v + 3);
                A.checkNotNullExpressionValue(s, "this as java.lang.String).substring(startIndex)");
            }
            int v1 = T.indexOf$default(s, "/", 0, false, 6, null);
            if(v1 > 0) {
                s = s.substring(0, v1);
                A.checkNotNullExpressionValue(s, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            return s;
        }
    }

    private final void a() {
        PopupWindow popupWindow0 = this.h;
        if(popupWindow0 != null) {
            popupWindow0.dismiss();
        }
    }

    private static final void a(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.g();
        }
    }

    public final void a(WebView webView0) {
        A.checkNotNullParameter(webView0, "webView");
        this.d.setEnabled(webView0.canGoBack());
        this.e.setEnabled(webView0.canGoForward());
    }

    private static final void b(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.d();
        }
    }

    public final void b() {
        this.c.setVisibility(8);
    }

    public final void b(String s) {
        A.checkNotNullParameter(s, "url");
        this.c.setVisibility(0);
        this.c.setText(this.a(s));
    }

    private final void c() {
        PopupWindow popupWindow0 = this.h;
        if(popupWindow0 == null) {
            View view0 = LayoutInflater.from(this.getContext()).inflate(layout.adfit_web_popup_layout, null);
            A.checkNotNullExpressionValue(view0, "from(context).inflate(R.…t_web_popup_layout, null)");
            view0.findViewById(id.menu_copy).setOnClickListener(new b(this, 0));
            view0.findViewById(id.menu_share).setOnClickListener(new b(this, 1));
            view0.findViewById(id.menu_open_web).setOnClickListener(new b(this, 2));
            view0.findViewById(id.menu_reload).setOnClickListener(new b(this, 3));
            PopupWindow popupWindow1 = new PopupWindow(this.getContext());
            popupWindow1.setElevation(this.getResources().getDimension(dimen.adfit_webview_menu_popup_elevation));
            popupWindow1.setBackgroundDrawable(h.getDrawable(this.getContext(), drawable.adfit_inapp_popup_window_bg));
            int v = this.a(view0);
            popupWindow1.setWidth(this.getResources().getDimensionPixelSize(dimen.adfit_webview_menu_popup_bg_padding) + v);
            popupWindow1.setHeight(-2);
            popupWindow1.setContentView(view0);
            popupWindow1.setFocusable(true);
            popupWindow1.setOutsideTouchable(true);
            this.h = popupWindow1;
            popupWindow0 = popupWindow1;
        }
        Rect rect0 = new Rect();
        this.getWindowVisibleDisplayFrame(rect0);
        int v1 = rect0.width();
        int v2 = popupWindow0.getWidth();
        popupWindow0.showAsDropDown(this, v1 - (this.getResources().getDimensionPixelSize(dimen.adfit_webview_menu_popup_offset_x) + v2), this.getResources().getDimensionPixelOffset(dimen.adfit_webview_menu_popup_offset_y));
    }

    private static final void c(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.b();
        }
    }

    public final void c(String s) {
        A.checkNotNullParameter(s, "title");
        this.b.setText(s);
    }

    private static final void d(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        iABNavigationBar0.c();
    }

    private static final void e(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        iABNavigationBar0.a();
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.c();
        }
    }

    private static final void f(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        iABNavigationBar0.a();
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.e();
        }
    }

    private static final void g(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        iABNavigationBar0.a();
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.f();
        }
    }

    private static final void h(IABNavigationBar iABNavigationBar0, View view0) {
        A.checkNotNullParameter(iABNavigationBar0, "this$0");
        iABNavigationBar0.a();
        a iABNavigationBar$a0 = iABNavigationBar0.g;
        if(iABNavigationBar$a0 != null) {
            iABNavigationBar$a0.a();
        }
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        this.a();
        this.h = null;
    }

    public final void setOnItemClickListener(a iABNavigationBar$a0) {
        this.g = iABNavigationBar$a0;
    }
}

