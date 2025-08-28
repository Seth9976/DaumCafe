package net.daum.android.cafe.favorite;

public final class y {
    public static final y a;

    static {
        y.a = new y();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final FavoriteState from(boolean z, boolean z1) {
        if(z) {
            return z1 ? Subscribed.INSTANCE : UnSubscribed.INSTANCE;
        }
        return None.INSTANCE;
    }

    public static FavoriteState from$default(y y0, boolean z, boolean z1, int v, Object object0) {
        if((v & 2) != 0) {
            z1 = false;
        }
        return y0.from(z, z1);
    }
}

