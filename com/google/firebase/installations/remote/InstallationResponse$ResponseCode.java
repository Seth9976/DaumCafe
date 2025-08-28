package com.google.firebase.installations.remote;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class InstallationResponse.ResponseCode extends Enum {
    private static final InstallationResponse.ResponseCode[] $VALUES;
    public static final enum InstallationResponse.ResponseCode BAD_CONFIG;
    public static final enum InstallationResponse.ResponseCode OK;

    static {
        InstallationResponse.ResponseCode.OK = new InstallationResponse.ResponseCode("OK", 0);
        InstallationResponse.ResponseCode.BAD_CONFIG = new InstallationResponse.ResponseCode("BAD_CONFIG", 1);
        InstallationResponse.ResponseCode.$VALUES = new InstallationResponse.ResponseCode[]{InstallationResponse.ResponseCode.OK, InstallationResponse.ResponseCode.BAD_CONFIG};
    }

    private InstallationResponse.ResponseCode(String s, int v) {
        super(s, v);
    }

    public static InstallationResponse.ResponseCode valueOf(String s) {
        return (InstallationResponse.ResponseCode)Enum.valueOf(InstallationResponse.ResponseCode.class, s);
    }

    public static InstallationResponse.ResponseCode[] values() {
        return (InstallationResponse.ResponseCode[])InstallationResponse.ResponseCode.$VALUES.clone();
    }
}

