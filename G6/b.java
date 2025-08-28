package g6;

import com.google.firebase.installations.remote.InstallationResponse.ResponseCode;

public final class b extends g {
    public final String a;
    public final String b;
    public final String c;
    public final j d;
    public final InstallationResponse.ResponseCode e;

    public b(String s, String s1, String s2, j j0, InstallationResponse.ResponseCode installationResponse$ResponseCode0) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
        this.d = j0;
        this.e = installationResponse$ResponseCode0;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof g) {
            String s = this.a;
            if(s != null) {
                if(s.equals(((g)object0).getUri())) {
                label_8:
                    String s1 = this.b;
                    if(s1 != null) {
                        if(s1.equals(((g)object0).getFid())) {
                        label_13:
                            String s2 = this.c;
                            if(s2 != null) {
                                if(s2.equals(((g)object0).getRefreshToken())) {
                                label_18:
                                    j j0 = this.d;
                                    if(j0 == null) {
                                        if(((g)object0).getAuthToken() == null) {
                                            return this.e == null ? ((g)object0).getResponseCode() == null : this.e.equals(((g)object0).getResponseCode());
                                        }
                                    }
                                    else if(j0.equals(((g)object0).getAuthToken())) {
                                        return this.e == null ? ((g)object0).getResponseCode() == null : this.e.equals(((g)object0).getResponseCode());
                                    }
                                }
                            }
                            else if(((g)object0).getRefreshToken() == null) {
                                goto label_18;
                            }
                        }
                    }
                    else if(((g)object0).getFid() == null) {
                        goto label_13;
                    }
                }
            }
            else if(((g)object0).getUri() == null) {
                goto label_8;
            }
            return false;
        }
        return false;
    }

    @Override  // g6.g
    public j getAuthToken() {
        return this.d;
    }

    @Override  // g6.g
    public String getFid() {
        return this.b;
    }

    @Override  // g6.g
    public String getRefreshToken() {
        return this.c;
    }

    @Override  // g6.g
    public InstallationResponse.ResponseCode getResponseCode() {
        return this.e;
    }

    @Override  // g6.g
    public String getUri() {
        return this.a;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.a == null ? 0 : this.a.hashCode();
        int v2 = this.b == null ? 0 : this.b.hashCode();
        int v3 = this.c == null ? 0 : this.c.hashCode();
        int v4 = this.d == null ? 0 : this.d.hashCode();
        InstallationResponse.ResponseCode installationResponse$ResponseCode0 = this.e;
        if(installationResponse$ResponseCode0 != null) {
            v = installationResponse$ResponseCode0.hashCode();
        }
        return v ^ ((((v1 ^ 1000003) * 1000003 ^ v2) * 1000003 ^ v3) * 1000003 ^ v4) * 1000003;
    }

    @Override  // g6.g
    public f toBuilder() {
        f f0 = new a();  // 初始化器: Lg6/f;-><init>()V
        f0.a = this.getUri();
        f0.b = this.getFid();
        f0.c = this.getRefreshToken();
        f0.d = this.getAuthToken();
        f0.e = this.getResponseCode();
        return f0;
    }

    @Override
    public String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.b + ", refreshToken=" + this.c + ", authToken=" + this.d + ", responseCode=" + this.e + "}";
    }
}

