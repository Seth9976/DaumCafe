package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UserCertifiedInfoModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserInfo;", "", "<init>", "()V", "Certified", "NotCertified", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo$NotCertified;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class UserInfo {
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Certified;", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo;", "gender", "Lnet/daum/android/cafe/v5/presentation/model/UserGender;", "birthday", "Lnet/daum/android/cafe/v5/presentation/model/UserBirthday;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/UserGender;Lnet/daum/android/cafe/v5/presentation/model/UserBirthday;)V", "getGender", "()Lnet/daum/android/cafe/v5/presentation/model/UserGender;", "getBirthday", "()Lnet/daum/android/cafe/v5/presentation/model/UserBirthday;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Certified extends UserInfo {
        public static final int $stable;
        private final UserBirthday birthday;
        private final UserGender gender;

        public Certified(UserGender userGender0, UserBirthday userBirthday0) {
            A.checkNotNullParameter(userGender0, "gender");
            A.checkNotNullParameter(userBirthday0, "birthday");
            super(null);
            this.gender = userGender0;
            this.birthday = userBirthday0;
        }

        public final UserGender component1() {
            return this.gender;
        }

        public final UserBirthday component2() {
            return this.birthday;
        }

        public final Certified copy(UserGender userGender0, UserBirthday userBirthday0) {
            A.checkNotNullParameter(userGender0, "gender");
            A.checkNotNullParameter(userBirthday0, "birthday");
            return new Certified(userGender0, userBirthday0);
        }

        public static Certified copy$default(Certified userInfo$Certified0, UserGender userGender0, UserBirthday userBirthday0, int v, Object object0) {
            if((v & 1) != 0) {
                userGender0 = userInfo$Certified0.gender;
            }
            if((v & 2) != 0) {
                userBirthday0 = userInfo$Certified0.birthday;
            }
            return userInfo$Certified0.copy(userGender0, userBirthday0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Certified)) {
                return false;
            }
            return this.gender == ((Certified)object0).gender ? A.areEqual(this.birthday, ((Certified)object0).birthday) : false;
        }

        public final UserBirthday getBirthday() {
            return this.birthday;
        }

        public final UserGender getGender() {
            return this.gender;
        }

        @Override
        public int hashCode() {
            return this.birthday.hashCode() + this.gender.hashCode() * 0x1F;
        }

        @Override
        public String toString() {
            return "Certified(gender=" + this.gender + ", birthday=" + this.birthday + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\u00020\t*\u00020\nH\u0002J\f\u0010\u000B\u001A\u00020\t*\u00020\nH\u0002¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserInfo$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/UserCertifiedInfoModel;", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo;", "<init>", "()V", "from", "model", "isParsableGender", "", "", "isParsableBirthday", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((UserCertifiedInfoModel)a0));
        }

        public UserInfo from(UserCertifiedInfoModel userCertifiedInfoModel0) {
            A.checkNotNullParameter(userCertifiedInfoModel0, "model");
            return this.isParsableGender(userCertifiedInfoModel0.getGender()) && this.isParsableBirthday(userCertifiedInfoModel0.getBirthday()) ? new Certified(UserGender.Companion.fromString(userCertifiedInfoModel0.getGender()), UserBirthday.Companion.fromString(userCertifiedInfoModel0.getBirthday())) : NotCertified.INSTANCE;
        }

        private final boolean isParsableBirthday(String s) {
            return s.length() > 0 && s.length() == 8;
        }

        // 去混淆评级： 低(20)
        private final boolean isParsableGender(String s) {
            return s.length() > 0 && (A.areEqual(s, "F") || A.areEqual(s, "M"));
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001A\u00020\tHÖ\u0001J\t\u0010\n\u001A\u00020\u000BHÖ\u0001¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserInfo$NotCertified;", "Lnet/daum/android/cafe/v5/presentation/model/UserInfo;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NotCertified extends UserInfo {
        public static final int $stable;
        public static final NotCertified INSTANCE;

        static {
            NotCertified.INSTANCE = new NotCertified();
        }

        private NotCertified() {
            super(null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof NotCertified;
        }

        @Override
        public int hashCode() {
            return 0xA3F9AF5;
        }

        @Override
        public String toString() {
            return "NotCertified";
        }
    }

    public static final int $stable;
    public static final Companion Companion;

    static {
        UserInfo.Companion = new Companion(null);
    }

    private UserInfo() {
        super();
    }

    public UserInfo(s s0) {
        this();
    }
}

