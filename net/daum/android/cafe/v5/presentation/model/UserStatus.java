package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\n\u000B\f\r\u000E\u000FB\u0015\b\u0004\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001A\u00020\tR\u0016\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "", "publicProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;)V", "getPublicProfile", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "hasNoPublicProfile", "", "Init", "LoggedOut", "LoggedIn", "Error", "InProgress", "LoggedInWithProfile", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus$Error;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus$InProgress;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus$Init;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus$LoggedIn;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus$LoggedInWithProfile;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus$LoggedOut;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class UserStatus {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus$Error;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Error extends UserStatus {
        public static final int $stable;
        public static final Error INSTANCE;

        static {
            Error.INSTANCE = new Error();
            Error.$stable = 8;
        }

        private Error() {
            super(null, 1, null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Error;
        }

        @Override
        public int hashCode() {
            return 0x49A87E0B;
        }

        @Override
        public String toString() {
            return "Error";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus$InProgress;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "lastProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;)V", "getLastProfile", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class InProgress extends UserStatus {
        public static final int $stable = 8;
        private final OcafeProfile lastProfile;

        public InProgress(OcafeProfile ocafeProfile0) {
            super(null, 1, null);
            this.lastProfile = ocafeProfile0;
        }

        public final OcafeProfile getLastProfile() {
            return this.lastProfile;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus$Init;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Init extends UserStatus {
        public static final int $stable;
        public static final Init INSTANCE;

        static {
            Init.INSTANCE = new Init();
            Init.$stable = 8;
        }

        private Init() {
            super(null, 1, null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Init;
        }

        @Override
        public int hashCode() {
            return 0x54F6ACAD;
        }

        @Override
        public String toString() {
            return "Init";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus$LoggedIn;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LoggedIn extends UserStatus {
        public static final int $stable;
        public static final LoggedIn INSTANCE;

        static {
            LoggedIn.INSTANCE = new LoggedIn();
            LoggedIn.$stable = 8;
        }

        private LoggedIn() {
            super(null, 1, null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof LoggedIn;
        }

        @Override
        public int hashCode() {
            return -740370588;
        }

        @Override
        public String toString() {
            return "LoggedIn";
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus$LoggedInWithProfile;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "publicProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;)V", "getPublicProfile", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LoggedInWithProfile extends UserStatus {
        public static final int $stable = 8;
        private final OcafeProfile publicProfile;

        public LoggedInWithProfile(OcafeProfile ocafeProfile0) {
            A.checkNotNullParameter(ocafeProfile0, "publicProfile");
            super(null, 1, null);
            this.publicProfile = ocafeProfile0;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.UserStatus
        public OcafeProfile getPublicProfile() {
            return this.publicProfile;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserStatus$LoggedOut;", "Lnet/daum/android/cafe/v5/presentation/model/UserStatus;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class LoggedOut extends UserStatus {
        public static final int $stable;
        public static final LoggedOut INSTANCE;

        static {
            LoggedOut.INSTANCE = new LoggedOut();
            LoggedOut.$stable = 8;
        }

        private LoggedOut() {
            super(null, 1, null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof LoggedOut;
        }

        @Override
        public int hashCode() {
            return 0xA7FC2CEF;
        }

        @Override
        public String toString() {
            return "LoggedOut";
        }
    }

    public static final int $stable = 8;
    private final OcafeProfile publicProfile;

    private UserStatus(OcafeProfile ocafeProfile0) {
        super();
        this.publicProfile = ocafeProfile0;
    }

    public UserStatus(OcafeProfile ocafeProfile0, int v, s s0) {
        if((v & 1) != 0) {
            ocafeProfile0 = null;
        }
        this(ocafeProfile0, null);
    }

    public UserStatus(OcafeProfile ocafeProfile0, s s0) {
        this(ocafeProfile0);
    }

    public OcafeProfile getPublicProfile() {
        return this.publicProfile;
    }

    public final boolean hasNoPublicProfile() {
        return h0.listOf(new UserStatus[]{LoggedIn.INSTANCE, LoggedOut.INSTANCE}).contains(this);
    }
}

