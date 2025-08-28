package g6;

import com.google.firebase.installations.remote.TokenResult.ResponseCode;

public abstract class j {
    public j() {
        super();
    }

    public static i builder() {
        return new c().setTokenExpirationTimestamp(0L);  // 初始化器: Lg6/i;-><init>()V
    }

    public abstract TokenResult.ResponseCode getResponseCode();

    public abstract String getToken();

    public abstract long getTokenExpirationTimestamp();

    public abstract i toBuilder();
}

