package c0;

import java.text.BreakIterator;

public final class e extends c {
    public static final int $stable = 8;
    public final BreakIterator a;

    public e(CharSequence charSequence0) {
        super();
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(charSequence0.toString());
        this.a = breakIterator0;
    }

    @Override  // c0.c
    public int next(int v) {
        return this.a.following(v);
    }

    @Override  // c0.c
    public int previous(int v) {
        return this.a.preceding(v);
    }
}

