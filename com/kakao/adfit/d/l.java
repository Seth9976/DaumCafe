package com.kakao.adfit.d;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View.OnClickListener;
import android.view.View;
import com.kakao.adfit.a.g;
import com.kakao.adfit.common.inappbrowser.activity.IABActivity;
import com.kakao.adfit.n.a;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.z;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class l extends t1 implements View.OnClickListener {
    private final View b;
    private final String c;
    private final List d;
    private final j e;
    private final U7.l f;
    private final U7.l g;

    public l(View view0, String s, List list0, j j0, U7.l l0, U7.l l1) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(list0, "clickTrackers");
        A.checkNotNullParameter(j0, "clickCondition");
        A.checkNotNullParameter(l0, "handleOpenLandingPage");
        A.checkNotNullParameter(l1, "notifyOnClick");
        super();
        this.b = view0;
        this.c = s;
        this.d = list0;
        this.e = j0;
        this.f = l0;
        this.g = l1;
        view0.setClickable(true);
        view0.setOnClickListener(this);
        view0.setAccessibilityDelegate(a.a.a());
    }

    private final String a(String s, View view0) {
        if(T.contains$default(s, "analytics.ad.daum.net", false, 2, null)) {
            try {
                String s1 = Uri.parse(s).buildUpon().appendQueryParameter("b", (view0.isShown() ? "F" : "B")).appendQueryParameter("r", (z.c(view0.getContext()) ? "R" : "N")).build().toString();
                A.checkNotNullExpressionValue(s1, "parse(url)\n             …              .toString()");
                return s1;
            }
            catch(Exception exception0) {
            }
            f.b(("Failed to append query parameters. [error = " + exception0 + ']'));
        }
        return s;
    }

    private final void a(Context context0) {
        g.a(context0).a(this.d);
    }

    private final void a(Context context0, String s) {
        if(b0.a.a(context0, s)) {
            return;
        }
        if(((Boolean)this.f.invoke(s)).booleanValue()) {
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
        if(this.a()) {
            j j0 = this.e;
            long v = SystemClock.elapsedRealtime();
            long v1 = v - j0.a();
            if(v1 > 500L || v1 < 0L) {
                j0.a(v);
                Context context0 = view0.getContext();
                String s = this.a(this.c, view0);
                A.checkNotNullExpressionValue(context0, "context");
                this.a(context0, s);
                this.a(context0);
                this.g.invoke(view0);
            }
        }
    }
}

