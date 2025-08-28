package net.daum.android.cafe.model;

public class ArticleState {
    public static final String BLIND = "BLIND";
    public static final String NOPE = "NOPE";

    public ArticleState() {
        super();
    }

    public static boolean isBlind(String s) {
        return "BLIND".equals(s);
    }

    // 去混淆评级： 低(20)
    public static boolean isBlocked(String s) {
        return ArticleState.isBlind(s) || ArticleState.isNope(s);
    }

    public static boolean isNope(String s) {
        return "NOPE".equals(s);
    }
}

