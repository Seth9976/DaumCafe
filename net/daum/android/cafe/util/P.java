package net.daum.android.cafe.util;

public final class p {
    public p() {
        super();
    }

    // 去混淆评级： 低(20)
    public static boolean isFavor(String s) {
        return s != null && !s.equals("") && "N".equals(s);
    }

    // 去混淆评级： 低(20)
    public static boolean isMemo(String s) {
        return s != null && !s.equals("") && "C".equals(s);
    }

    public static boolean isOpenSearch(String s) {
        return "OPENSEARCH".equals(s);
    }

    // 去混淆评级： 低(20)
    public static boolean isProfile(String s) {
        return s != null && !s.equals("") && "PROFILE".equals(s);
    }

    // 去混淆评级： 低(20)
    public static boolean isRecent(String s) {
        return s != null && !s.equals("") && "M".equals(s);
    }

    // 去混淆评级： 低(20)
    public static boolean isSearch(String s) {
        return s != null && !s.equals("") && "SEARCH".equals(s);
    }
}

