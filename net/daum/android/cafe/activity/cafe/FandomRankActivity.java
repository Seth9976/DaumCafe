package net.daum.android.cafe.activity.cafe;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.webkit.WebView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public class FandomRankActivity extends a {
    public static final String GRPCODE = "GRPCODE";
    public String r;
    public WebView s;
    public final W t;

    public FandomRankActivity() {
        super();
        this.r = "";
        this.t = new W(this, 1);
    }

    public final void h() {
        this.s = (WebView)this.findViewById(T0.fandom_rank_web_view);
        ErrorLayout errorLayout0 = (ErrorLayout)this.findViewById(T0.fandom_rank_error_layout);
        ConnectivityManager connectivityManager0 = (ConnectivityManager)this.getSystemService("connectivity");
        if((connectivityManager0 == null ? null : connectivityManager0.getActiveNetworkInfo()) != null) {
            errorLayout0.setVisibility(8);
            this.s.setVisibility(0);
            this.s.getSettings().setJavaScriptEnabled(true);
            this.s.getSettings().setLoadWithOverviewMode(true);
            this.s.getSettings().setUseWideViewPort(true);
            this.s.setWebViewClient(new a0(this));
            this.s.loadUrl("https://m.cafe.daum.net/_fancafe/fandom?grpcode=" + this.r + "&cafeapp=true");
            return;
        }
        this.s.setVisibility(8);
        errorLayout0.setVisibility(0);
        errorLayout0.setOnButtonClickListener(new Z(this));
        errorLayout0.show(ErrorLayoutType.BAD_NETWORK);
    }

    public static Intent newIntent(Context context0, String s) {
        Intent intent0 = new Intent(context0, FandomRankActivity.class);
        intent0.putExtra("GRPCODE", s);
        return intent0;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_fandom_rank);
        this.r = this.getIntent().getStringExtra("GRPCODE");
        ((CafeLayout)this.findViewById(T0.cafe_layout)).setOnClickNavigationBarMenuListener(this.t);
        this.h();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onDestroy() {
        super.onDestroy();
        WebView webView0 = this.s;
        if(webView0 != null) {
            webView0.destroy();
            this.s = null;
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onPause() {
        super.onPause();
        WebView webView0 = this.s;
        if(webView0 != null) {
            webView0.onPause();
            this.s.pauseTimers();
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onResume() {
        super.onResume();
        WebView webView0 = this.s;
        if(webView0 != null) {
            webView0.onResume();
            this.s.resumeTimers();
        }
    }
}

