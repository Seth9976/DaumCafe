package net.daum.android.cafe.schedule.list.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;

public final class a {
    public final SpannableStringBuilder a;
    public int b;
    public final int c;
    public final CharSequence d;

    public a(Context context0) {
        super();
        this.a = new SpannableStringBuilder();
        this.b = 0;
        this.c = context0.getResources().getColor(Q0.type_only_white_70);
        this.d = context0.getResources().getText(Z0.center_dot);
    }

    public a addText(CharSequence charSequence0) {
        return this.addText(charSequence0, true);
    }

    public a addText(CharSequence charSequence0, boolean z) {
        if(charSequence0 != null && charSequence0.length() != 0) {
            SpannableStringBuilder spannableStringBuilder0 = this.a;
            if(this.b > 0 && z) {
                spannableStringBuilder0.append(' ');
                spannableStringBuilder0.setSpan(new AbsoluteSizeSpan(0), this.b, this.b + 1, 33);
                ++this.b;
                spannableStringBuilder0.append(this.d);
                spannableStringBuilder0.setSpan(new ScheduleSubInfoBuilder.RelativeCenterSpan(0.7f, 0.15f), this.b, this.b + 1, 33);
                spannableStringBuilder0.setSpan(new ForegroundColorSpan(this.c), this.b, this.b + 1, 33);
                ++this.b;
                spannableStringBuilder0.append(' ');
                spannableStringBuilder0.setSpan(new AbsoluteSizeSpan(0), this.b, this.b + 1, 33);
                ++this.b;
            }
            spannableStringBuilder0.append(charSequence0);
            int v = this.b;
            this.b = charSequence0.length() + v;
        }
        return this;
    }

    public SpannableStringBuilder build() {
        return this.a;
    }
}

