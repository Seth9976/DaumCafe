package net.daum.android.cafe.util;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.function.Consumer;
import net.daum.android.cafe.S0;
import u0.h;
import y0.d;

public final class s0 implements Consumer {
    public final Activity b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    public s0(Activity activity0, String s, String s1, String s2, int v) {
        super();
        this.b = activity0;
        this.c = s;
        this.d = s1;
        this.e = s2;
        this.f = v;
    }

    @Override
    public final void accept(Object object0) {
        Drawable drawable0 = h.getDrawable(this.b, S0.icon_cafe);
        Bitmap bitmap0 = d.toBitmap(drawable0, drawable0.getIntrinsicWidth(), drawable0.getIntrinsicHeight(), null);
        t0.a(this.b, this.c, this.d, bitmap0);
        AppStateSender.sendLog("ShortcutImageLoadFail", "url:" + this.e + "|size:" + this.f + "|e:" + ((Drawable)object0));
    }
}

