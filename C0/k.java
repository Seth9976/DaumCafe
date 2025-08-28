package c0;

import B.e;
import java.text.BreakIterator;
import java.util.Locale;

public final class k {
    public static final int $stable;
    public static final j Companion;
    public final CharSequence a;
    public final int b;
    public final int c;
    public final BreakIterator d;

    static {
        k.Companion = new j(null);
        k.$stable = 8;
    }

    public k(CharSequence charSequence0, int v, int v1, Locale locale0) {
        super();
        this.a = charSequence0;
        if(v < 0 || v > charSequence0.length()) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if(v1 < 0 || v1 > charSequence0.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator breakIterator0 = BreakIterator.getWordInstance(locale0);
        this.d = breakIterator0;
        this.b = Math.max(0, v - 50);
        this.c = Math.min(charSequence0.length(), v1 + 50);
        breakIterator0.setText(new b0.k(charSequence0, v, v1));
    }

    public final void a(int v) {
        int v1 = this.b;
        int v2 = this.c;
        if(v > v2 || v1 > v) {
            throw new IllegalArgumentException(e.r(e.t(v, v1, "Invalid offset: ", ". Valid range is [", " , "), v2, ']').toString());
        }
    }

    public final boolean b(int v) {
        return v <= this.c && this.b + 1 <= v && Character.isLetterOrDigit(Character.codePointBefore(this.a, v));
    }

    public final boolean c(int v) {
        return v < this.c && this.b <= v && Character.isLetterOrDigit(Character.codePointAt(this.a, v));
    }

    public final int getNextWordEndOnTwoWordBoundary(int v) {
        this.a(v);
        BreakIterator breakIterator0 = this.d;
        if(this.b(v)) {
            return breakIterator0.isBoundary(v) && !this.c(v) ? v : breakIterator0.following(v);
        }
        return this.c(v) ? breakIterator0.following(v) : -1;
    }

    public final int getPrevWordBeginningOnTwoWordsBoundary(int v) {
        this.a(v);
        BreakIterator breakIterator0 = this.d;
        if(this.c(v)) {
            return breakIterator0.isBoundary(v) && !this.b(v) ? v : breakIterator0.preceding(v);
        }
        return this.b(v) ? breakIterator0.preceding(v) : -1;
    }

    public final int getPunctuationBeginning(int v) {
        this.a(v);
        while(v != -1 && (!this.isOnPunctuation(v) || this.isAfterPunctuation(v))) {
            v = this.prevBoundary(v);
        }
        return v;
    }

    public final int getPunctuationEnd(int v) {
        this.a(v);
        while(v != -1 && (this.isOnPunctuation(v) || !this.isAfterPunctuation(v))) {
            v = this.nextBoundary(v);
        }
        return v;
    }

    public final boolean isAfterPunctuation(int v) {
        return v > this.c || this.b + 1 > v ? false : k.Companion.isPunctuation$ui_text_release(Character.codePointBefore(this.a, v));
    }

    public final boolean isOnPunctuation(int v) {
        return v >= this.c || this.b > v ? false : k.Companion.isPunctuation$ui_text_release(Character.codePointAt(this.a, v));
    }

    public final int nextBoundary(int v) {
        this.a(v);
        return this.d.following(v);
    }

    public final int prevBoundary(int v) {
        this.a(v);
        return this.d.preceding(v);
    }
}

