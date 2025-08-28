package g6;

import com.google.firebase.installations.remote.InstallationResponse.ResponseCode;

public abstract class g {
    public g() {
        super();
    }

    public static f builder() {
        return new a();  // 初始化器: Lg6/f;-><init>()V
    }

    public abstract j getAuthToken();

    public abstract String getFid();

    public abstract String getRefreshToken();

    public abstract InstallationResponse.ResponseCode getResponseCode();

    public abstract String getUri();

    public abstract f toBuilder();
}

