package com.google.firebase.installations.local;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PersistedInstallation.RegistrationStatus extends Enum {
    private static final PersistedInstallation.RegistrationStatus[] $VALUES;
    public static final enum PersistedInstallation.RegistrationStatus ATTEMPT_MIGRATION;
    public static final enum PersistedInstallation.RegistrationStatus NOT_GENERATED;
    public static final enum PersistedInstallation.RegistrationStatus REGISTERED;
    public static final enum PersistedInstallation.RegistrationStatus REGISTER_ERROR;
    public static final enum PersistedInstallation.RegistrationStatus UNREGISTERED;

    static {
        PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION = new PersistedInstallation.RegistrationStatus("ATTEMPT_MIGRATION", 0);
        PersistedInstallation.RegistrationStatus.NOT_GENERATED = new PersistedInstallation.RegistrationStatus("NOT_GENERATED", 1);
        PersistedInstallation.RegistrationStatus.UNREGISTERED = new PersistedInstallation.RegistrationStatus("UNREGISTERED", 2);
        PersistedInstallation.RegistrationStatus.REGISTERED = new PersistedInstallation.RegistrationStatus("REGISTERED", 3);
        PersistedInstallation.RegistrationStatus.REGISTER_ERROR = new PersistedInstallation.RegistrationStatus("REGISTER_ERROR", 4);
        PersistedInstallation.RegistrationStatus.$VALUES = new PersistedInstallation.RegistrationStatus[]{PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION, PersistedInstallation.RegistrationStatus.NOT_GENERATED, PersistedInstallation.RegistrationStatus.UNREGISTERED, PersistedInstallation.RegistrationStatus.REGISTERED, PersistedInstallation.RegistrationStatus.REGISTER_ERROR};
    }

    private PersistedInstallation.RegistrationStatus(String s, int v) {
        super(s, v);
    }

    public static PersistedInstallation.RegistrationStatus valueOf(String s) {
        return (PersistedInstallation.RegistrationStatus)Enum.valueOf(PersistedInstallation.RegistrationStatus.class, s);
    }

    public static PersistedInstallation.RegistrationStatus[] values() {
        return (PersistedInstallation.RegistrationStatus[])PersistedInstallation.RegistrationStatus.$VALUES.clone();
    }
}

