package f6;

import com.google.firebase.installations.local.PersistedInstallation.RegistrationStatus;

public abstract class f {
    public static f INSTANCE;

    static {
        f.INSTANCE = f.builder().build();
    }

    public f() {
        super();
    }

    public static e builder() {
        return new a().setTokenCreationEpochInSecs(0L).setRegistrationStatus(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION).setExpiresInSecs(0L);  // 初始化器: Lf6/e;-><init>()V
    }

    public abstract String getAuthToken();

    public abstract long getExpiresInSecs();

    public abstract String getFirebaseInstallationId();

    public abstract String getFisError();

    public abstract String getRefreshToken();

    public abstract PersistedInstallation.RegistrationStatus getRegistrationStatus();

    public abstract long getTokenCreationEpochInSecs();

    public boolean isErrored() {
        return this.getRegistrationStatus() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
    }

    public boolean isNotGenerated() {
        return this.getRegistrationStatus() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || this.getRegistrationStatus() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    public boolean isRegistered() {
        return this.getRegistrationStatus() == PersistedInstallation.RegistrationStatus.REGISTERED;
    }

    public boolean isUnregistered() {
        return this.getRegistrationStatus() == PersistedInstallation.RegistrationStatus.UNREGISTERED;
    }

    public boolean shouldAttemptMigration() {
        return this.getRegistrationStatus() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    public abstract e toBuilder();

    public f withAuthToken(String s, long v, long v1) {
        return this.toBuilder().setAuthToken(s).setExpiresInSecs(v).setTokenCreationEpochInSecs(v1).build();
    }

    public f withClearedAuthToken() {
        return this.toBuilder().setAuthToken(null).build();
    }

    public f withFisError(String s) {
        return this.toBuilder().setFisError(s).setRegistrationStatus(PersistedInstallation.RegistrationStatus.REGISTER_ERROR).build();
    }

    public f withNoGeneratedFid() {
        return this.toBuilder().setRegistrationStatus(PersistedInstallation.RegistrationStatus.NOT_GENERATED).build();
    }

    public f withRegisteredFid(String s, String s1, long v, String s2, long v1) {
        return this.toBuilder().setFirebaseInstallationId(s).setRegistrationStatus(PersistedInstallation.RegistrationStatus.REGISTERED).setAuthToken(s2).setRefreshToken(s1).setExpiresInSecs(v1).setTokenCreationEpochInSecs(v).build();
    }

    public f withUnregisteredFid(String s) {
        return this.toBuilder().setFirebaseInstallationId(s).setRegistrationStatus(PersistedInstallation.RegistrationStatus.UNREGISTERED).build();
    }
}

