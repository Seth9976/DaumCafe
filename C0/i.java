package c0;

public abstract class i {
    public static final int getWordEnd(k k0, int v) {
        int v1 = k0.isAfterPunctuation(k0.nextBoundary(v)) ? k0.getPunctuationEnd(v) : k0.getNextWordEndOnTwoWordBoundary(v);
        return v1 == -1 ? v : v1;
    }

    public static final int getWordStart(k k0, int v) {
        int v1 = k0.isOnPunctuation(k0.prevBoundary(v)) ? k0.getPunctuationBeginning(v) : k0.getPrevWordBeginningOnTwoWordsBoundary(v);
        return v1 == -1 ? v : v1;
    }
}

