package net.daum.android.cafe.util;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import xd.d;

public final class u0 {
    public static final int $stable = 8;
    public Context a;
    public final SpannableStringBuilder b;
    public final int c;
    public int d;
    public final ArrayList e;

    public u0(Context context0) {
        super();
        this.a = context0;
        this.b = new SpannableStringBuilder();
        this.c = S0.separator_default;
        this.e = new ArrayList();
    }

    public u0(Context context0, int v) {
        this(context0);
        this.c = v;
    }

    public final u0 addNewBadge(boolean z) {
        return u0.addNewBadge$default(this, z, 0, 2, null);
    }

    public final u0 addNewBadge(boolean z, int v) {
        Context context0 = this.a;
        if(context0 == null) {
            return this;
        }
        if(z) {
            this.b.append(" i");
            ++this.d;
            d d0 = new d(context0, v);
            this.b.setSpan(d0, this.d, this.d + 1, 33);
            ++this.d;
        }
        String s = context0.getString(Z0.acc_latest_post);
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.e.add(s);
        return this;
    }

    public static u0 addNewBadge$default(u0 u00, boolean z, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = S0.badge_10_new;
        }
        return u00.addNewBadge(z, v);
    }

    public final u0 addText(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "s");
        return u0.addText$default(this, charSequence0, false, null, 6, null);
    }

    public final u0 addText(CharSequence charSequence0, boolean z) {
        A.checkNotNullParameter(charSequence0, "s");
        return u0.addText$default(this, charSequence0, z, null, 4, null);
    }

    public final u0 addText(CharSequence charSequence0, boolean z, CharSequence charSequence1) {
        A.checkNotNullParameter(charSequence0, "s");
        A.checkNotNullParameter(charSequence1, "contentDescription");
        if(charSequence0.length() == 0) {
            return this;
        }
        SpannableStringBuilder spannableStringBuilder0 = this.b;
        if(this.d > 0 || z) {
            spannableStringBuilder0.append(" ");
            ++this.d;
            spannableStringBuilder0.append("i");
            spannableStringBuilder0.setSpan(new d(this.a, this.c), this.d, this.d + 1, 33);
            ++this.d;
            spannableStringBuilder0.append(' ');
            ++this.d;
        }
        spannableStringBuilder0.append(charSequence0);
        this.e.add(charSequence1);
        int v = this.d;
        this.d = charSequence0.length() + v;
        return this;
    }

    public static u0 addText$default(u0 u00, CharSequence charSequence0, boolean z, CharSequence charSequence1, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            charSequence1 = charSequence0;
        }
        return u00.addText(charSequence0, z, charSequence1);
    }

    public final SpannableStringBuilder build() {
        this.a = null;
        return this.b;
    }

    public final Pair buildWithContentDescription() {
        this.a = null;
        String s = s0.joinToString$default(this.e, ",", null, null, 0, null, null, 62, null);
        return new Pair(this.b, s);
    }
}

