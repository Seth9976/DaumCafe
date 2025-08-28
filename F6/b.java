package f6;

import androidx.compose.animation.j0;
import com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus;

public final class b extends f {
    public final String a;
    public final PersistedInstallation.RegistrationStatus b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;

    public b(String s, PersistedInstallation.RegistrationStatus persistedInstallation$RegistrationStatus0, String s1, String s2, long v, long v1, String s3) {
        super();
        this.a = s;
        this.b = persistedInstallation$RegistrationStatus0;
        this.c = s1;
        this.d = s2;
        this.e = v;
        this.f = v1;
        this.g = s3;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof f) {
            String s = this.a;
            if(s != null) {
                if(s.equals(((f)object0).getFirebaseInstallationId())) {
                label_8:
                    PersistedInstallation.RegistrationStatus persistedInstallation$RegistrationStatus0 = ((f)object0).getRegistrationStatus();
                    if(this.b.equals(persistedInstallation$RegistrationStatus0)) {
                        String s1 = this.c;
                        if(s1 != null) {
                            if(s1.equals(((f)object0).getAuthToken())) {
                            label_15:
                                String s2 = this.d;
                                if(s2 != null) {
                                    if(s2.equals(((f)object0).getRefreshToken())) {
                                    label_20:
                                        long v = ((f)object0).getExpiresInSecs();
                                        if(this.e == v) {
                                            long v1 = ((f)object0).getTokenCreationEpochInSecs();
                                            if(this.f == v1) {
                                                return this.g == null ? ((f)object0).getFisError() == null : this.g.equals(((f)object0).getFisError());
                                            }
                                        }
                                    }
                                }
                                else if(((f)object0).getRefreshToken() == null) {
                                    goto label_20;
                                }
                            }
                        }
                        else if(((f)object0).getAuthToken() == null) {
                            goto label_15;
                        }
                    }
                }
            }
            else if(((f)object0).getFirebaseInstallationId() == null) {
                goto label_8;
            }
            return false;
        }
        return false;
    }

    @Override  // f6.f
    public String getAuthToken() {
        return this.c;
    }

    @Override  // f6.f
    public long getExpiresInSecs() {
        return this.e;
    }

    @Override  // f6.f
    public String getFirebaseInstallationId() {
        return this.a;
    }

    @Override  // f6.f
    public String getFisError() {
        return this.g;
    }

    @Override  // f6.f
    public String getRefreshToken() {
        return this.d;
    }

    @Override  // f6.f
    public PersistedInstallation.RegistrationStatus getRegistrationStatus() {
        return this.b;
    }

    @Override  // f6.f
    public long getTokenCreationEpochInSecs() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = (((((((this.a == null ? 0 : this.a.hashCode()) ^ 1000003) * 1000003 ^ this.b.hashCode()) * 1000003 ^ (this.c == null ? 0 : this.c.hashCode())) * 1000003 ^ (this.d == null ? 0 : this.d.hashCode())) * 1000003 ^ ((int)(this.e ^ this.e >>> 0x20))) * 1000003 ^ ((int)(this.f ^ this.f >>> 0x20))) * 1000003;
        String s = this.g;
        if(s != null) {
            v = s.hashCode();
        }
        return v ^ v1;
    }

    @Override  // f6.f
    public e toBuilder() {
        e e0 = new a();  // 初始化器: Lf6/e;-><init>()V
        e0.a = this.getFirebaseInstallationId();
        e0.b = this.getRegistrationStatus();
        e0.c = this.getAuthToken();
        e0.d = this.getRefreshToken();
        e0.e = this.getExpiresInSecs();
        e0.f = this.getTokenCreationEpochInSecs();
        e0.g = this.getFisError();
        return e0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", registrationStatus=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", authToken=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", refreshToken=");
        stringBuilder0.append(this.d);
        stringBuilder0.append(", expiresInSecs=");
        stringBuilder0.append(this.e);
        stringBuilder0.append(", tokenCreationEpochInSecs=");
        stringBuilder0.append(this.f);
        stringBuilder0.append(", fisError=");
        return j0.r(stringBuilder0, this.g, "}");
    }
}

