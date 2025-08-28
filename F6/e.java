package f6;

import com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus;

public abstract class e {
    public e() {
        super();
    }

    public abstract f build();

    public abstract e setAuthToken(String arg1);

    public abstract e setExpiresInSecs(long arg1);

    public abstract e setFirebaseInstallationId(String arg1);

    public abstract e setFisError(String arg1);

    public abstract e setRefreshToken(String arg1);

    public abstract e setRegistrationStatus(PersistedInstallation.RegistrationStatus arg1);

    public abstract e setTokenCreationEpochInSecs(long arg1);
}

