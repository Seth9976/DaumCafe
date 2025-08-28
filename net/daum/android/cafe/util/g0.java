package net.daum.android.cafe.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import net.daum.android.cafe.S0;
import u0.h;
import xd.d;

public final class g0 {
    public final int a;
    public final int b;
    public final Context c;
    public final SpannableStringBuilder d;
    public int e;
    public int f;

    public g0(Context context0) {
        super();
        this.c = context0;
        this.a = (int)TypedValue.applyDimension(1, 8.0f, context0.getResources().getDisplayMetrics());
        this.b = (int)TypedValue.applyDimension(1, 4.0f, context0.getResources().getDisplayMetrics());
        this.d = new SpannableStringBuilder();
    }

    public g0 addIcon(int v) {
        return this.addIcon(v, false);
    }

    public g0 addIcon(int v, boolean z) {
        Context context0 = this.c;
        Resources resources0 = context0.getResources();
        if(!z) {
            this.addSpace();
        }
        this.d.append("i");
        int v1 = (int)TypedValue.applyDimension(1, 16.0f, resources0.getDisplayMetrics());
        int v2 = (int)TypedValue.applyDimension(1, 16.0f, resources0.getDisplayMetrics());
        Drawable drawable0 = h.getDrawable(context0, v);
        drawable0.setBounds(0, 0, v1, v2);
        ImageSpan imageSpan0 = new ImageSpan(drawable0);
        this.d.setSpan(imageSpan0, this.e, this.e + 1, 33);
        ++this.f;
        ++this.e;
        if(z) {
            this.addSpace();
        }
        return this;
    }

    public void addNewBadge(Boolean boolean0) {
        if(boolean0.booleanValue()) {
            this.d.append(" i");
            ++this.e;
            d d0 = new d(this.c, S0.badge_10_new);
            this.d.setSpan(d0, this.e, this.e + 1, 33);
            ++this.e;
        }
    }

    public void addSpace() {
        this.d.append("i");
        Drawable drawable0 = h.getDrawable(this.c, S0.empty);
        drawable0.setBounds(0, 0, (this.f <= 0 ? this.a : this.b), 1);
        this.d.setSpan(new ImageSpan(drawable0), this.e, this.e + 1, 33);
        ++this.e;
    }

    public g0 addText(CharSequence charSequence0) {
        this.d.append(charSequence0);
        int v = this.e;
        this.e = charSequence0.length() + v;
        return this;
    }

    public SpannableStringBuilder build() {
        return this.d;
    }
}

