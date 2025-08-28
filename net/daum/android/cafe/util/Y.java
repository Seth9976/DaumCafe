package net.daum.android.cafe.util;

import android.os.Parcel;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class y {
    public final CharSequence a;
    public final CharSequence b;
    public final Matcher c;
    public final boolean d;
    public int e;

    public y(CharSequence charSequence0, Matcher matcher0, CharSequence charSequence1) {
        super();
        this.a = charSequence0;
        this.b = charSequence1;
        this.c = matcher0;
        this.e = 0;
        this.d = charSequence1 instanceof Spannable;
    }

    public final SpannableStringBuilder a() {
        SpannableStringBuilder spannableStringBuilder0 = new SpannableStringBuilder();
        while(true) {
            Matcher matcher0 = this.c;
            if(!matcher0.find()) {
                break;
            }
            int v = this.e;
            int v1 = matcher0.start();
            spannableStringBuilder0.append(this.a.subSequence(v, v1));
            CharSequence charSequence0 = this.b;
            if(this.d) {
                Parcel parcel0 = Parcel.obtain();
                TextUtils.writeToParcel(charSequence0, parcel0, 0);
                parcel0.setDataPosition(0);
                charSequence0 = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
            }
            spannableStringBuilder0.append(charSequence0);
            this.e = matcher0.end();
        }
        return this.appendTail(spannableStringBuilder0);
    }

    public SpannableStringBuilder appendTail(SpannableStringBuilder spannableStringBuilder0) {
        int v = this.e;
        int v1 = this.a.length();
        spannableStringBuilder0.append(this.a.subSequence(v, v1));
        return spannableStringBuilder0;
    }

    public static CharSequence replace(CharSequence charSequence0, String s, CharSequence charSequence1) {
        return new y(charSequence0, Pattern.compile(s).matcher(charSequence0), charSequence1).a();
    }

    public static CharSequence replace(CharSequence charSequence0, Matcher matcher0, CharSequence charSequence1) {
        return new y(charSequence0, matcher0, charSequence1).a();
    }
}

