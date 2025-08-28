package com.kakao.adfit.d;

import U7.l;
import android.content.Context;
import android.os.SystemClock;
import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.common.inappbrowser.activity.IABActivity;
import com.kakao.adfit.n.a;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.f;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class k extends t1 implements View.OnClickListener {
    private final View b;
    private final String c;
    private final j d;
    private final l e;

    public k(View view0, String s, j j0, l l0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(j0, "clickCondition");
        A.checkNotNullParameter(l0, "handleOpenLandingPage");
        super();
        this.b = view0;
        this.c = s;
        this.d = j0;
        this.e = l0;
        CharSequence charSequence0 = view0.getContentDescription();
        if(charSequence0 == null || T.isBlank(charSequence0)) {
            view0.setContentDescription(view0.getResources().getString(string.adfit_ad_info_description));
        }
        view0.setClickable(true);
        view0.setOnClickListener(this);
        view0.setAccessibilityDelegate(a.a.a());
    }

    private final void a(Context context0, String s) {
        if(b0.a.a(context0, s)) {
            return;
        }
        if(((Boolean)this.e.invoke(s)).booleanValue()) {
            return;
        }
        try {
            context0.startActivity(IABActivity.d.a(context0, s));
        }
        catch(Exception exception0) {
            f.b(("Failed to start IABActivity. [error = " + exception0 + ']'));
        }
    }

    @Override  // com.kakao.adfit.d.t1
    public void b() {
        this.b.setOnClickListener(null);
        this.b.setAccessibilityDelegate(null);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        A.checkNotNullParameter(view0, "v");
        if(this.a() && this.c != null) {
            j j0 = this.d;
            long v = SystemClock.elapsedRealtime();
            long v1 = v - j0.a();
            if(v1 > 500L || v1 < 0L) {
                j0.a(v);
                Context context0 = view0.getContext();
                A.checkNotNullExpressionValue(context0, "v.context");
                this.a(context0, this.c);
            }
        }
    }
}

