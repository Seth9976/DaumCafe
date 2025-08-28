package f6;

import com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus;

public final class a extends e {
    public String a;
    public PersistedInstallation.RegistrationStatus b;
    public String c;
    public String d;
    public Long e;
    public Long f;
    public String g;

    @Override  // f6.e
    public f build() {
        String s = this.b == null ? " registrationStatus" : "";
        if(this.e == null) {
            s = s + " expiresInSecs";
        }
        if(this.f == null) {
            s = s + " tokenCreationEpochInSecs";
        }
        if(!s.isEmpty()) {
            throw new IllegalStateException("Missing required properties:" + s);
        }
        return new b(this.a, this.b, this.c, this.d, ((long)this.e), ((long)this.f), this.g);
    }

    @Override  // f6.e
    public e setAuthToken(String s) {
        this.c = s;
        return this;
    }

    @Override  // f6.e
    public e setExpiresInSecs(long v) {
        this.e = v;
        return this;
    }

    @Override  // f6.e
    public e setFirebaseInstallationId(String s) {
        this.a = s;
        return this;
    }

    @Override  // f6.e
    public e setFisError(String s) {
        this.g = s;
        return this;
    }

    @Override  // f6.e
    public e setRefreshToken(String s) {
        this.d = s;
        return this;
    }

    @Override  // f6.e
    public e setRegistrationStatus(PersistedInstallation.RegistrationStatus persistedInstallation$RegistrationStatus0) {
        if(persistedInstallation$RegistrationStatus0 == null) {
            throw new NullPointerException("Null registrationStatus");
        }
        this.b = persistedInstallation$RegistrationStatus0;
        return this;
    }

    @Override  // f6.e
    public e setTokenCreationEpochInSecs(long v) {
        this.f = v;
        return this;
    }
}

