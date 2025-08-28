package q2;

import android.graphics.Typeface;

public final class c {
    public final String a;
    public final String b;
    public final String c;
    public Typeface d;

    public c(String s, String s1, String s2, float f) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
    }

    public String getFamily() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public String getStyle() {
        return this.c;
    }

    public Typeface getTypeface() {
        return this.d;
    }

    public void setTypeface(Typeface typeface0) {
        this.d = typeface0;
    }
}

