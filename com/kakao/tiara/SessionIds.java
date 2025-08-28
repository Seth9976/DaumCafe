package com.kakao.tiara;

public final class SessionIds {
    private final String isuid;
    private final String suid;
    private final String tsid;

    private SessionIds(String s, String s1, String s2) {
        super();
        this.tsid = s;
        this.suid = s1;
        this.isuid = s2;
    }

    public static SessionIds generateNewIds() {
        return new SessionIds(UUID.generateWithTime(), UUID.generateWithoutTime(), UUID.generateWithoutTime());
    }

    public static SessionIds generateNullIds() {
        return new SessionIds(null, null, null);
    }

    public String getIsuid() {
        return this.isuid;
    }

    public String getSuid() {
        return this.suid;
    }

    public String getTsid() {
        return this.tsid;
    }
}

