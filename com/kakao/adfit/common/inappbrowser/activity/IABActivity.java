package com.kakao.adfit.common.inappbrowser.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.O;
import com.kakao.adfit.ads.R.anim;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.common.inappbrowser.widget.IABLayout.d;
import com.kakao.adfit.common.inappbrowser.widget.IABLayout;
import com.kakao.adfit.n.f;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000BJ\u0013\u0010\n\u001A\u00020\t*\u00020\fH\u0003¢\u0006\u0004\b\n\u0010\rJ\u0013\u0010\u0007\u001A\u00020\t*\u00020\fH\u0003¢\u0006\u0004\b\u0007\u0010\rJ\u001B\u0010\u0007\u001A\u00020\t*\u00020\f2\u0006\u0010\u000E\u001A\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\u000FJ\u0019\u0010\u0012\u001A\u00020\t2\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0014\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0015\u001A\u00020\t2\u0006\u0010\u0005\u001A\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u000BJ\u000F\u0010\u0016\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000F\u0010\u0017\u001A\u00020\tH\u0014¢\u0006\u0004\b\u0017\u0010\u0003J\u000F\u0010\u0018\u001A\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000F\u0010\u0019\u001A\u00020\tH\u0014¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001C\u001A\u00020\u001A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u001BR\u0016\u0010\u001F\u001A\u00020\u001D8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\n\u0010\u001ER\u0018\u0010#\u001A\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lcom/kakao/adfit/common/inappbrowser/activity/IABActivity;", "Landroidx/fragment/app/O;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "a", "(Landroid/content/Intent;)Z", "Lkotlin/L;", "b", "(Landroid/content/Intent;)V", "Landroid/view/Window;", "(Landroid/view/Window;)V", "toLightColor", "(Landroid/view/Window;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "onNewIntent", "onBackPressed", "onPause", "onResume", "onDestroy", "Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout;", "Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout;", "webLayout", "", "J", "startTime", "", "c", "Ljava/lang/String;", "landingUrl", "d", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class IABActivity extends O {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        public final Intent a(Context context0, String s) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "url");
            Intent intent0 = new Intent(context0, IABActivity.class);
            intent0.addFlags(0x34000000);
            intent0.putExtra("inAppBrowserUrl", s);
            return intent0;
        }
    }

    private IABLayout a;
    private long b;
    private String c;
    public static final a d;

    static {
        IABActivity.d = new a(null);
    }

    public IABActivity() {
        super();
    }

    public static final Intent a(Context context0, String s) {
        return IABActivity.d.a(context0, s);
    }

    private final void a(Window window0) {
        this.a(window0, false);
    }

    private final void a(Window window0, boolean z) {
        window0.clearFlags(0x4000000);
        window0.addFlags(0x80000000);
        if(z) {
            window0.setStatusBarColor(-1);
            View view0 = window0.getDecorView();
            view0.setSystemUiVisibility(view0.getSystemUiVisibility() | 0x2000);
            return;
        }
        window0.setStatusBarColor(0xFF000000);
        View view1 = window0.getDecorView();
        view1.setSystemUiVisibility(view1.getSystemUiVisibility() & 0xFFFFDFFF);
    }

    private final boolean a(Intent intent0) {
        String s = intent0.getStringExtra("inAppBrowserUrl");
        return s != null && !T.isBlank(s) && (!A.areEqual(s, this.c) || SystemClock.elapsedRealtime() - this.b > 1000L);
    }

    private final void b(Intent intent0) {
        this.c = intent0.getStringExtra("inAppBrowserUrl");
        this.b = SystemClock.elapsedRealtime();
        IABLayout iABLayout0 = this.a;
        if(iABLayout0 == null) {
            A.throwUninitializedPropertyAccessException("webLayout");
            iABLayout0 = null;
        }
        iABLayout0.c(this.c);
    }

    private final void b(Window window0) {
        this.a(window0, true);
    }

    @Override  // android.app.Activity
    public void finish() {
        super.finish();
        this.overridePendingTransition(anim.adfit_activity_hold, anim.adfit_activity_slide_out_to_bottom);
    }

    @Override  // androidx.activity.ComponentActivity
    public void onBackPressed() {
        IABLayout iABLayout0 = this.a;
        if(iABLayout0 == null) {
            A.throwUninitializedPropertyAccessException("webLayout");
            iABLayout0 = null;
        }
        if(iABLayout0.d()) {
            return;
        }
        super.onBackPressed();
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        public static final class b implements d {
            final IABActivity a;

            public b(IABActivity iABActivity0) {
                this.a = iABActivity0;
                super();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABLayout$d
            public void a() {
                this.a.finish();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABLayout$d
            public void b() {
                Window window0 = this.a.getWindow();
                if(window0 != null) {
                    this.a.b(window0);
                }
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABLayout$d
            public void c() {
                Window window0 = this.a.getWindow();
                if(window0 != null) {
                    this.a.a(window0);
                }
            }
        }

        super.onCreate(bundle0);
        this.overridePendingTransition(anim.adfit_activity_slide_in_from_bottom, anim.adfit_activity_hold);
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "window");
        this.b(window0);
        this.setContentView(layout.adfit_inapp_browser);
        View view0 = this.findViewById(id.webview_content);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.webview_content)");
        IABLayout iABLayout0 = (IABLayout)view0;
        this.a = iABLayout0;
        if(iABLayout0 == null) {
            A.throwUninitializedPropertyAccessException("webLayout");
            iABLayout0 = null;
        }
        iABLayout0.setOnEventListener(new b(this));
        Intent intent0 = this.getIntent();
        A.checkNotNullExpressionValue(intent0, "intent");
        if(this.a(intent0) && bundle0 == null) {
            Intent intent1 = this.getIntent();
            A.checkNotNullExpressionValue(intent1, "intent");
            this.b(intent1);
        }
    }

    @Override  // androidx.fragment.app.O
    public void onDestroy() {
        IABLayout iABLayout0 = this.a;
        if(iABLayout0 == null) {
            A.throwUninitializedPropertyAccessException("webLayout");
            iABLayout0 = null;
        }
        iABLayout0.e();
        super.onDestroy();
    }

    @Override  // androidx.activity.ComponentActivity
    public void onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        super.onNewIntent(intent0);
        if(this.a(intent0)) {
            f.d("Reload InAppBrowser");
            IABLayout iABLayout0 = this.a;
            if(iABLayout0 == null) {
                A.throwUninitializedPropertyAccessException("webLayout");
                iABLayout0 = null;
            }
            iABLayout0.a();
            this.setIntent(intent0);
            this.b(intent0);
        }
    }

    @Override  // androidx.fragment.app.O
    public void onPause() {
        IABLayout iABLayout0 = this.a;
        if(iABLayout0 == null) {
            A.throwUninitializedPropertyAccessException("webLayout");
            iABLayout0 = null;
        }
        iABLayout0.f();
        super.onPause();
    }

    @Override  // androidx.fragment.app.O
    public void onResume() {
        IABLayout iABLayout0 = this.a;
        if(iABLayout0 == null) {
            A.throwUninitializedPropertyAccessException("webLayout");
            iABLayout0 = null;
        }
        iABLayout0.g();
        super.onResume();
    }
}

