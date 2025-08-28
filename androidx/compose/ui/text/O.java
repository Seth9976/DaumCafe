package androidx.compose.ui.text;

import java.text.BreakIterator;

public abstract class o {
    public static final int findFollowingBreak(String s, int v) {
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(s);
        return breakIterator0.following(v);
    }

    public static final int findPrecedingBreak(String s, int v) {
        BreakIterator breakIterator0 = BreakIterator.getCharacterInstance();
        breakIterator0.setText(s);
        return breakIterator0.preceding(v);
    }
}

