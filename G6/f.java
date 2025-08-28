package g6;

import com.google.firebase.installations.remote.InstallationResponse.ResponseCode;

public abstract class f {
    public f() {
        super();
    }

    public abstract g build();

    public abstract f setAuthToken(j arg1);

    public abstract f setFid(String arg1);

    public abstract f setRefreshToken(String arg1);

    public abstract f setResponseCode(InstallationResponse.ResponseCode arg1);

    public abstract f setUri(String arg1);
}

