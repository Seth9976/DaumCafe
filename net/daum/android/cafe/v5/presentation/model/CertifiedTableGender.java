package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000E\u0010\u000B\u001A\u00020\f2\u0006\u0010\r\u001A\u00020\u000EJ\b\u0010\u000F\u001A\u0004\u0018\u00010\u0003J\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u0012\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001A\u00020\u00052\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001A\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0004\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;", "", "gender", "Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;", "isChecked", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;Z)V", "getGender", "()Lnet/daum/android/cafe/v5/presentation/model/GenderCondition;", "()Z", "toGenderString", "", "context", "Landroid/content/Context;", "isCheckedGender", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CertifiedTableGender {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\u0016\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000B2\u0006\u0010\f\u001A\u00020\t¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender$Companion;", "", "<init>", "()V", "create", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableGender;", "userGender", "Lnet/daum/android/cafe/v5/presentation/model/UserGender;", "getGenderString", "", "context", "Landroid/content/Context;", "gender", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[UserGender.values().length];
                try {
                    arr_v[UserGender.Female.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[UserGender.Male.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final CertifiedTableGender create(UserGender userGender0) {
            A.checkNotNullParameter(userGender0, "userGender");
            switch(WhenMappings.$EnumSwitchMapping$0[userGender0.ordinal()]) {
                case 1: {
                    return new CertifiedTableGender(GenderCondition.Female, false, 2, null);
                }
                case 2: {
                    return new CertifiedTableGender(GenderCondition.Male, false, 2, null);
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        public final String getGenderString(Context context0, String s) {
            String s1;
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(s, "gender");
            if(A.areEqual(s, "F")) {
                s1 = context0.getString(Z0.CertifiedTableEnterFragment_gender_female);
                A.checkNotNull(s1);
                return s1;
            }
            s1 = context0.getString(Z0.CertifiedTableEnterFragment_gender_male);
            A.checkNotNull(s1);
            return s1;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final GenderCondition gender;
    private final boolean isChecked;

    static {
        CertifiedTableGender.Companion = new Companion(null);
    }

    public CertifiedTableGender(GenderCondition genderCondition0, boolean z) {
        A.checkNotNullParameter(genderCondition0, "gender");
        super();
        this.gender = genderCondition0;
        this.isChecked = z;
    }

    public CertifiedTableGender(GenderCondition genderCondition0, boolean z, int v, s s0) {
        if((v & 2) != 0) {
            z = true;
        }
        this(genderCondition0, z);
    }

    public final GenderCondition component1() {
        return this.gender;
    }

    public final boolean component2() {
        return this.isChecked;
    }

    public final CertifiedTableGender copy(GenderCondition genderCondition0, boolean z) {
        A.checkNotNullParameter(genderCondition0, "gender");
        return new CertifiedTableGender(genderCondition0, z);
    }

    public static CertifiedTableGender copy$default(CertifiedTableGender certifiedTableGender0, GenderCondition genderCondition0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            genderCondition0 = certifiedTableGender0.gender;
        }
        if((v & 2) != 0) {
            z = certifiedTableGender0.isChecked;
        }
        return certifiedTableGender0.copy(genderCondition0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CertifiedTableGender)) {
            return false;
        }
        return this.gender == ((CertifiedTableGender)object0).gender ? this.isChecked == ((CertifiedTableGender)object0).isChecked : false;
    }

    public final GenderCondition getGender() {
        return this.gender;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isChecked) + this.gender.hashCode() * 0x1F;
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    // 去混淆评级： 低(20)
    public final GenderCondition isCheckedGender() {
        return this.isChecked ? this.gender : null;
    }

    public final String toGenderString(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(this.isChecked) {
            return CertifiedTableGender.Companion.getGenderString(context0, this.gender.getValue());
        }
        String s = context0.getString(Z0.CertifiedTableYearOfBirthFragment_no_limit);
        A.checkNotNull(s);
        return s;
    }

    @Override
    public String toString() {
        return "CertifiedTableGender(gender=" + this.gender + ", isChecked=" + this.isChecked + ")";
    }
}

