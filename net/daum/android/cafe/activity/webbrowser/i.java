package net.daum.android.cafe.activity.webbrowser;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.f;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public final class i {
    public static final int $stable = 8;
    public final Context a;
    public final Intent b;

    public i(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = new Intent(context0, WebBrowserActivity.class);
    }

    public final i cancelUrl(String s) {
        this.b.putExtra("cancelUrl", s);
        return this;
    }

    public final i flags(int v) {
        this.b.setFlags(v);
        return this;
    }

    public final Intent get() {
        return this.b;
    }

    public final void launch(f f0) {
        A.checkNotNullParameter(f0, "launcher");
        f0.launch(this.b);
    }

    public final i needRequestFocus() {
        this.b.putExtra("requestFocus", true);
        return this;
    }

    public final i pcView(boolean z) {
        this.b.putExtra("pcView", z);
        return this;
    }

    public final i returnUrl(String s) {
        this.b.putExtra("returnUrl", s);
        return this;
    }

    public final void start() {
        Intent intent0 = this.b;
        boolean z = intent0.hasExtra("url");
        Context context0 = this.a;
        if(z) {
            String s = intent0.getStringExtra("url");
            if(s != null && T.contains$default(s, "type=o", false, 2, null)) {
                Intent intent1 = new Intent("android.intent.action.VIEW", Uri.parse(s));
                try {
                    context0.startActivity(intent1);
                    return;
                }
                catch(ActivityNotFoundException unused_ex) {
                }
            }
        }
        context0.startActivity(intent0);
    }

    public final void startForResult(int v) {
        Context context0 = this.a;
        Intent intent0 = this.b;
        if(context0 instanceof Activity) {
            ((Activity)context0).startActivityForResult(intent0, v);
            return;
        }
        context0.startActivity(intent0);
    }

    public final i type(WebBrowserType webBrowserType0) {
        this.b.putExtra("type", webBrowserType0);
        return this;
    }

    public final i url(String s) {
        this.b.putExtra("url", s);
        return this;
    }
}

