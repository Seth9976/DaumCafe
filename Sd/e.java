package Sd;

import Gd.h;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.widget.list.DefaultPullDownRefreshHeader;
import net.daum.android.cafe.widget.webview.CafeWebContentView;

public final class e extends LinearLayout implements View.OnTouchListener {
    public static final int $stable = 8;
    public DefaultPullDownRefreshHeader b;
    public h c;
    public WebView d;
    public final int e;
    public float f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final int k;
    public int l;

    public e(Context context0) {
        this(context0, null, 2, null);
    }

    public e(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.g = true;
        this.setOrientation(1);
        this.k = 8;
        this.l = this.getResources().getDimensionPixelSize(R0.webview_pull_down_refresh_header_gap);
        Object object0 = this.getContext().getSystemService("window");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.WindowManager");
        this.e = ((WindowManager)object0).getDefaultDisplay().getHeight();
        View view0 = View.inflate(this.getContext(), V0.default_list_header, null);
        A.checkNotNull(view0, "null cannot be cast to non-null type net.daum.android.cafe.widget.list.DefaultPullDownRefreshHeader");
        this.setHeaderView(((DefaultPullDownRefreshHeader)view0));
    }

    public e(Context context0, AttributeSet attributeSet0, int v, s s0) {
        if((v & 2) != 0) {
            attributeSet0 = null;
        }
        this(context0, attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0) {
        A.checkNotNullParameter(view0, "child");
        super.addView(view0);
        if(view0 instanceof CafeWebContentView) {
            this.setWebView(((CafeWebContentView)view0).getWebView());
        }
    }

    public final void endLoading() {
        this.setHeaderViewHeight(0);
        this.j = false;
        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader0 = this.b;
        if(defaultPullDownRefreshHeader0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            defaultPullDownRefreshHeader0 = null;
        }
        defaultPullDownRefreshHeader0.onUpdated();
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        A.checkNotNullParameter(motionEvent0, "event");
        if(!this.g || this.j || this.d == null) {
            return false;
        }
        if(motionEvent0.getAction() == 0 && (this.d == null ? 0.0f : ((float)this.d.getScrollY())) <= 0.0f) {
            this.h = true;
            this.f = motionEvent0.getRawY();
        }
        return false;
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        A.checkNotNullParameter(view0, "v");
        A.checkNotNullParameter(motionEvent0, "event");
        if(!this.g || this.j || this.d == null) {
            return false;
        }
        int v = motionEvent0.getAction();
        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader0 = null;
        if(v == 1) {
            this.f = 0.0f;
            DefaultPullDownRefreshHeader defaultPullDownRefreshHeader7 = this.b;
            if(defaultPullDownRefreshHeader7 == null) {
                A.throwUninitializedPropertyAccessException("headerView");
                defaultPullDownRefreshHeader7 = null;
            }
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = defaultPullDownRefreshHeader7.getLayoutParams();
            if(this.i) {
                motionEvent0.setAction(3);
                if(this.h) {
                    WebView webView3 = this.d;
                    if(webView3 != null) {
                        webView3.dispatchTouchEvent(motionEvent0);
                    }
                    int v6 = this.l;
                    if(viewGroup$LayoutParams1.height > v6) {
                        viewGroup$LayoutParams1.height = v6;
                        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader8 = this.b;
                        if(defaultPullDownRefreshHeader8 == null) {
                            A.throwUninitializedPropertyAccessException("headerView");
                            defaultPullDownRefreshHeader8 = null;
                        }
                        defaultPullDownRefreshHeader8.setLayoutParams(viewGroup$LayoutParams1);
                        this.h = false;
                        this.i = false;
                        this.j = true;
                        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader9 = this.b;
                        if(defaultPullDownRefreshHeader9 == null) {
                            A.throwUninitializedPropertyAccessException("headerView");
                        }
                        else {
                            defaultPullDownRefreshHeader0 = defaultPullDownRefreshHeader9;
                        }
                        defaultPullDownRefreshHeader0.onLoading();
                        h h0 = this.c;
                        if(h0 != null) {
                            h0.refresh();
                        }
                        return true;
                    }
                    viewGroup$LayoutParams1.height = 0;
                }
            }
            else {
                viewGroup$LayoutParams1.height = 0;
            }
            this.h = false;
            this.i = false;
            DefaultPullDownRefreshHeader defaultPullDownRefreshHeader10 = this.b;
            if(defaultPullDownRefreshHeader10 == null) {
                A.throwUninitializedPropertyAccessException("headerView");
            }
            else {
                defaultPullDownRefreshHeader0 = defaultPullDownRefreshHeader10;
            }
            defaultPullDownRefreshHeader0.setLayoutParams(viewGroup$LayoutParams1);
        }
        else {
            switch(v) {
                case 2: {
                    goto label_12;
                }
                case 3: {
                    this.h = false;
                    this.i = false;
                    return false;
                }
            }
            return false;
        label_12:
            if(this.h) {
                int v1 = (int)(motionEvent0.getRawY() - this.f);
                if(this.i) {
                    DefaultPullDownRefreshHeader defaultPullDownRefreshHeader1 = this.b;
                    if(defaultPullDownRefreshHeader1 == null) {
                        A.throwUninitializedPropertyAccessException("headerView");
                        defaultPullDownRefreshHeader1 = null;
                    }
                    ViewGroup.LayoutParams viewGroup$LayoutParams0 = defaultPullDownRefreshHeader1.getLayoutParams();
                    if(v1 >= 0) {
                        float f = ((float)v1) / ((float)this.e);
                        float f1 = 1.0f;
                        int v2 = (int)((f - 2.0f) * (-((float)(this.e / 6)) * f) + 1.0f);
                        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader2 = this.b;
                        if(defaultPullDownRefreshHeader2 == null) {
                            A.throwUninitializedPropertyAccessException("headerView");
                            defaultPullDownRefreshHeader2 = null;
                        }
                        int v3 = this.l;
                        if(v2 < v3) {
                            f1 = ((float)v2) / ((float)v3);
                        }
                        defaultPullDownRefreshHeader2.onTouch(f1);
                        int v4 = viewGroup$LayoutParams0.height;
                        int v5 = this.l;
                        if(v4 < v5 && v2 >= v5) {
                            DefaultPullDownRefreshHeader defaultPullDownRefreshHeader3 = this.b;
                            if(defaultPullDownRefreshHeader3 == null) {
                                A.throwUninitializedPropertyAccessException("headerView");
                                defaultPullDownRefreshHeader3 = null;
                            }
                            defaultPullDownRefreshHeader3.onUpdateEnable();
                        }
                        else if(v4 > v5 && v2 <= v5) {
                            DefaultPullDownRefreshHeader defaultPullDownRefreshHeader4 = this.b;
                            if(defaultPullDownRefreshHeader4 == null) {
                                A.throwUninitializedPropertyAccessException("headerView");
                                defaultPullDownRefreshHeader4 = null;
                            }
                            defaultPullDownRefreshHeader4.onUpdateDisable();
                        }
                        viewGroup$LayoutParams0.height = v2;
                        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader5 = this.b;
                        if(defaultPullDownRefreshHeader5 == null) {
                            A.throwUninitializedPropertyAccessException("headerView");
                        }
                        else {
                            defaultPullDownRefreshHeader0 = defaultPullDownRefreshHeader5;
                        }
                        defaultPullDownRefreshHeader0.setLayoutParams(viewGroup$LayoutParams0);
                        return true;
                    }
                    viewGroup$LayoutParams0.height = 0;
                    DefaultPullDownRefreshHeader defaultPullDownRefreshHeader6 = this.b;
                    if(defaultPullDownRefreshHeader6 == null) {
                        A.throwUninitializedPropertyAccessException("headerView");
                    }
                    else {
                        defaultPullDownRefreshHeader0 = defaultPullDownRefreshHeader6;
                    }
                    defaultPullDownRefreshHeader0.setLayoutParams(viewGroup$LayoutParams0);
                    return true;
                }
                if(v1 > this.k) {
                    WebView webView0 = this.d;
                    if(webView0 != null) {
                        webView0.scrollBy(0, 0);
                    }
                    this.f += (float)this.k;
                    this.i = true;
                    WebView webView1 = this.d;
                    if(webView1 != null) {
                        webView1.dispatchTouchEvent(motionEvent0);
                    }
                    motionEvent0.setAction(3);
                    WebView webView2 = this.d;
                    if(webView2 != null) {
                        webView2.onTouchEvent(motionEvent0);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        this.g = z;
    }

    private final void setHeaderView(DefaultPullDownRefreshHeader defaultPullDownRefreshHeader0) {
        this.b = defaultPullDownRefreshHeader0;
        this.l = defaultPullDownRefreshHeader0.getGap();
        A.checkNotNull(defaultPullDownRefreshHeader0, "null cannot be cast to non-null type android.view.View");
        this.addView(defaultPullDownRefreshHeader0, 0, new LinearLayout.LayoutParams(-1, 0));
    }

    private final void setHeaderViewHeight(int v) {
        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader0 = this.b;
        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader1 = null;
        if(defaultPullDownRefreshHeader0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            defaultPullDownRefreshHeader0 = null;
        }
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = defaultPullDownRefreshHeader0.getLayoutParams();
        if(viewGroup$LayoutParams0 != null) {
            viewGroup$LayoutParams0.height = v;
        }
        DefaultPullDownRefreshHeader defaultPullDownRefreshHeader2 = this.b;
        if(defaultPullDownRefreshHeader2 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            defaultPullDownRefreshHeader1 = defaultPullDownRefreshHeader2;
        }
        defaultPullDownRefreshHeader1.setLayoutParams(viewGroup$LayoutParams0);
    }

    public final void setPullDownRefreshListListener(h h0) {
        this.c = h0;
    }

    private final void setWebView(WebView webView0) {
        if(webView0 == null) {
            return;
        }
        this.d = webView0;
        webView0.setOnTouchListener(this);
    }
}

