package g6;

import com.google.firebase.installations.remote.InstallationResponse.ResponseCode;

public final class a extends f {
    public String a;
    public String b;
    public String c;
    public j d;
    public InstallationResponse.ResponseCode e;

    @Override  // g6.f
    public g build() {
        return new b(this.a, this.b, this.c, this.d, this.e);
    }

    @Override  // g6.f
    public f setAuthToken(j j0) {
        this.d = j0;
        return this;
    }

    @Override  // g6.f
    public f setFid(String s) {
        this.b = s;
        return this;
    }

    @Override  // g6.f
    public f setRefreshToken(String s) {
        this.c = s;
        return this;
    }

    @Override  // g6.f
    public f setResponseCode(InstallationResponse.ResponseCode installationResponse$ResponseCode0) {
        this.e = installationResponse$ResponseCode0;
        return this;
    }

    @Override  // g6.f
    public f setUri(String s) {
        this.a = s;
        return this;
    }
}

