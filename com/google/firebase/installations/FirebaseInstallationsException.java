package com.google.firebase.installations;

import com.google.firebase.FirebaseException;

public class FirebaseInstallationsException extends FirebaseException {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class Status extends Enum {
        private static final Status[] $VALUES;
        public static final enum Status BAD_CONFIG;
        public static final enum Status TOO_MANY_REQUESTS;
        public static final enum Status UNAVAILABLE;

        static {
            Status.BAD_CONFIG = new Status("BAD_CONFIG", 0);
            Status.UNAVAILABLE = new Status("UNAVAILABLE", 1);
            Status.TOO_MANY_REQUESTS = new Status("TOO_MANY_REQUESTS", 2);
            Status.$VALUES = new Status[]{Status.BAD_CONFIG, Status.UNAVAILABLE, Status.TOO_MANY_REQUESTS};
        }

        private Status(String s, int v) {
            super(s, v);
        }

        public static Status valueOf(String s) {
            return (Status)Enum.valueOf(Status.class, s);
        }

        public static Status[] values() {
            return (Status[])Status.$VALUES.clone();
        }
    }

    private final Status status;

    public FirebaseInstallationsException(Status firebaseInstallationsException$Status0) {
        super();
        this.status = firebaseInstallationsException$Status0;
    }

    public FirebaseInstallationsException(String s, Status firebaseInstallationsException$Status0) {
        super(s);
        this.status = firebaseInstallationsException$Status0;
    }

    public FirebaseInstallationsException(String s, Status firebaseInstallationsException$Status0, Throwable throwable0) {
        super(s, throwable0);
        this.status = firebaseInstallationsException$Status0;
    }

    public Status getStatus() {
        return this.status;
    }
}

