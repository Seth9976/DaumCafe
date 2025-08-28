package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B#\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u000F\u001A\u00020\u00102\u0006\u0010\u0011\u001A\u00020\u0012J\b\u0010\u0013\u001A\u0004\u0018\u00010\u0005J\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0006\u0010\u0018\u001A\u00020\u0003J\u0013\u0010\u0019\u001A\u00020\u00072\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001J\t\u0010\u001D\u001A\u00020\u0010HÖ\u0001J\u0016\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020\u0003R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u000E¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "Landroid/os/Parcelable;", "birthYear", "", "yearPair", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$YearPair;", "isChecked", "", "<init>", "(ILnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$YearPair;Z)V", "getBirthYear", "()I", "getYearPair", "()Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$YearPair;", "()Z", "toYearString", "", "context", "Landroid/content/Context;", "isCheckedYearOfBirth", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "YearPair", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CertifiedTableYearOfBirth implements Parcelable {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007J\'\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000FJ\'\u0010\u0010\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000F¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$Companion;", "", "<init>", "()V", "create", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "userBirthday", "Lnet/daum/android/cafe/v5/presentation/model/UserBirthday;", "getYearOfBirthString", "", "context", "Landroid/content/Context;", "yearStart", "", "yearEnd", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "getYearOfBirthContentDescription", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final CertifiedTableYearOfBirth create(UserBirthday userBirthday0) {
            A.checkNotNullParameter(userBirthday0, "userBirthday");
            return new CertifiedTableYearOfBirth(userBirthday0.getYear(), null, false, 6, null);
        }

        public final String getYearOfBirthContentDescription(Context context0, Integer integer0, Integer integer1) {
            String s;
            A.checkNotNullParameter(context0, "context");
            if(integer0 == null) {
                if(integer1 == null) {
                    s = context0.getString(Z0.acc_otable_no_limit);
                    A.checkNotNull(s);
                    return s;
                }
                s = context0.getString(Z0.acc_otable_birth_year_range_to_value, new Object[]{integer1.toString()});
                A.checkNotNull(s);
                return s;
            }
            if(integer1 == null) {
                s = context0.getString(Z0.acc_otable_birth_year_range_from_value, new Object[]{integer0.toString()});
                A.checkNotNullExpressionValue(s, "getString(...)");
                return s;
            }
            if(A.areEqual(integer1, integer0)) {
                s = context0.getString(Z0.acc_otable_birth_year_range_value, new Object[]{integer0.toString()});
                A.checkNotNullExpressionValue(s, "getString(...)");
                return s;
            }
            s = context0.getString(Z0.acc_otable_birth_year_range, new Object[]{integer0.toString(), integer1.toString()});
            A.checkNotNullExpressionValue(s, "getString(...)");
            return s;
        }

        public final String getYearOfBirthString(Context context0, Integer integer0, Integer integer1) {
            String s2;
            String s;
            A.checkNotNullParameter(context0, "context");
            if(integer0 != null && integer1 != null && A.areEqual(integer0, integer1)) {
                s = context0.getString(Z0.otable_year_of_birth_value, new Object[]{integer0.toString()});
                A.checkNotNull(s);
                return s;
            }
            if(integer0 != null && integer1 == null) {
                s = context0.getString(Z0.otable_year_of_birth_from_value, new Object[]{integer0.toString()});
                A.checkNotNull(s);
                return s;
            }
            if(integer0 == null && integer1 == null) {
                s = context0.getString(Z0.CertifiedTableYearOfBirthFragment_no_limit);
                A.checkNotNull(s);
                return s;
            }
            int v = Z0.otable_year_of_birth_range_value;
            String s1 = "";
            if(integer0 == null) {
                s2 = "";
            }
            else {
                s2 = integer0.toString();
                if(s2 == null) {
                    s2 = "";
                }
            }
            if(integer1 != null) {
                String s3 = integer1.toString();
                if(s3 != null) {
                    s1 = s3;
                }
            }
            s = context0.getString(v, new Object[]{s2, s1});
            A.checkNotNull(s);
            return s;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final CertifiedTableYearOfBirth createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            int v = parcel0.readInt();
            YearPair certifiedTableYearOfBirth$YearPair0 = (YearPair)YearPair.CREATOR.createFromParcel(parcel0);
            return parcel0.readInt() == 0 ? new CertifiedTableYearOfBirth(v, certifiedTableYearOfBirth$YearPair0, false) : new CertifiedTableYearOfBirth(v, certifiedTableYearOfBirth$YearPair0, true);
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final CertifiedTableYearOfBirth[] newArray(int v) {
            return new CertifiedTableYearOfBirth[v];
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000B\u001A\u00020\fJ\u0010\u0010\r\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000F\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001A\u00020\u0003J\u0013\u0010\u0012\u001A\u00020\f2\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u0003R\u0015\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001A\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001A\u0004\b\n\u0010\b¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$YearPair;", "Landroid/os/Parcelable;", "fromYear", "", "toYear", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getFromYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getToYear", "isSet", "", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth$YearPair;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class YearPair implements Parcelable {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth.YearPair.Creator implements Parcelable.Creator {
            public net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth.YearPair.Creator() {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public final YearPair createFromParcel(Parcel parcel0) {
                A.checkNotNullParameter(parcel0, "parcel");
                Integer integer0 = null;
                Integer integer1 = parcel0.readInt() == 0 ? null : parcel0.readInt();
                if(parcel0.readInt() != 0) {
                    integer0 = parcel0.readInt();
                }
                return new YearPair(integer1, integer0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public final YearPair[] newArray(int v) {
                return new YearPair[v];
            }
        }

        public static final int $stable;
        public static final Parcelable.Creator CREATOR;
        private final Integer fromYear;
        private final Integer toYear;

        static {
            YearPair.CREATOR = new net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth.YearPair.Creator();
            YearPair.$stable = 8;
        }

        public YearPair() {
            this(null, null, 3, null);
        }

        public YearPair(Integer integer0, Integer integer1) {
            super();
            this.fromYear = integer0;
            this.toYear = integer1;
        }

        public YearPair(Integer integer0, Integer integer1, int v, s s0) {
            if((v & 1) != 0) {
                integer0 = null;
            }
            if((v & 2) != 0) {
                integer1 = null;
            }
            this(integer0, integer1);
        }

        public final Integer component1() {
            return this.fromYear;
        }

        public final Integer component2() {
            return this.toYear;
        }

        public final YearPair copy(Integer integer0, Integer integer1) {
            return new YearPair(integer0, integer1);
        }

        public static YearPair copy$default(YearPair certifiedTableYearOfBirth$YearPair0, Integer integer0, Integer integer1, int v, Object object0) {
            if((v & 1) != 0) {
                integer0 = certifiedTableYearOfBirth$YearPair0.fromYear;
            }
            if((v & 2) != 0) {
                integer1 = certifiedTableYearOfBirth$YearPair0.toYear;
            }
            return certifiedTableYearOfBirth$YearPair0.copy(integer0, integer1);
        }

        @Override  // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof YearPair)) {
                return false;
            }
            return A.areEqual(this.fromYear, ((YearPair)object0).fromYear) ? A.areEqual(this.toYear, ((YearPair)object0).toYear) : false;
        }

        public final Integer getFromYear() {
            return this.fromYear;
        }

        public final Integer getToYear() {
            return this.toYear;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = this.fromYear == null ? 0 : this.fromYear.hashCode();
            Integer integer0 = this.toYear;
            if(integer0 != null) {
                v = integer0.hashCode();
            }
            return v1 * 0x1F + v;
        }

        public final boolean isSet() {
            return this.fromYear != null || this.toYear != null;
        }

        @Override
        public String toString() {
            return "YearPair(fromYear=" + this.fromYear + ", toYear=" + this.toYear + ")";
        }

        @Override  // android.os.Parcelable
        public final void writeToParcel(Parcel parcel0, int v) {
            A.checkNotNullParameter(parcel0, "dest");
            Integer integer0 = this.fromYear;
            if(integer0 == null) {
                parcel0.writeInt(0);
            }
            else {
                parcel0.writeInt(1);
                parcel0.writeInt(((int)integer0));
            }
            Integer integer1 = this.toYear;
            if(integer1 == null) {
                parcel0.writeInt(0);
                return;
            }
            parcel0.writeInt(1);
            parcel0.writeInt(((int)integer1));
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final int birthYear;
    private final boolean isChecked;
    private final YearPair yearPair;

    static {
        CertifiedTableYearOfBirth.Companion = new Companion(null);
        CertifiedTableYearOfBirth.CREATOR = new Creator();
    }

    public CertifiedTableYearOfBirth(int v, YearPair certifiedTableYearOfBirth$YearPair0, boolean z) {
        A.checkNotNullParameter(certifiedTableYearOfBirth$YearPair0, "yearPair");
        super();
        this.birthYear = v;
        this.yearPair = certifiedTableYearOfBirth$YearPair0;
        this.isChecked = z;
    }

    public CertifiedTableYearOfBirth(int v, YearPair certifiedTableYearOfBirth$YearPair0, boolean z, int v1, s s0) {
        if((v1 & 2) != 0) {
            certifiedTableYearOfBirth$YearPair0 = new YearPair(v, v);
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        this(v, certifiedTableYearOfBirth$YearPair0, z);
    }

    public final int component1() {
        return this.birthYear;
    }

    public final YearPair component2() {
        return this.yearPair;
    }

    public final boolean component3() {
        return this.isChecked;
    }

    public final CertifiedTableYearOfBirth copy(int v, YearPair certifiedTableYearOfBirth$YearPair0, boolean z) {
        A.checkNotNullParameter(certifiedTableYearOfBirth$YearPair0, "yearPair");
        return new CertifiedTableYearOfBirth(v, certifiedTableYearOfBirth$YearPair0, z);
    }

    public static CertifiedTableYearOfBirth copy$default(CertifiedTableYearOfBirth certifiedTableYearOfBirth0, int v, YearPair certifiedTableYearOfBirth$YearPair0, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = certifiedTableYearOfBirth0.birthYear;
        }
        if((v1 & 2) != 0) {
            certifiedTableYearOfBirth$YearPair0 = certifiedTableYearOfBirth0.yearPair;
        }
        if((v1 & 4) != 0) {
            z = certifiedTableYearOfBirth0.isChecked;
        }
        return certifiedTableYearOfBirth0.copy(v, certifiedTableYearOfBirth$YearPair0, z);
    }

    @Override  // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CertifiedTableYearOfBirth)) {
            return false;
        }
        if(this.birthYear != ((CertifiedTableYearOfBirth)object0).birthYear) {
            return false;
        }
        return A.areEqual(this.yearPair, ((CertifiedTableYearOfBirth)object0).yearPair) ? this.isChecked == ((CertifiedTableYearOfBirth)object0).isChecked : false;
    }

    public final int getBirthYear() {
        return this.birthYear;
    }

    public final YearPair getYearPair() {
        return this.yearPair;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isChecked) + (this.yearPair.hashCode() + this.birthYear * 0x1F) * 0x1F;
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    // 去混淆评级： 低(20)
    public final YearPair isCheckedYearOfBirth() {
        return this.isChecked ? this.yearPair : null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CertifiedTableYearOfBirth(birthYear=");
        stringBuilder0.append(this.birthYear);
        stringBuilder0.append(", yearPair=");
        stringBuilder0.append(this.yearPair);
        stringBuilder0.append(", isChecked=");
        return z.l(stringBuilder0, this.isChecked, ")");
    }

    public final String toYearString(Context context0) {
        A.checkNotNullParameter(context0, "context");
        if(this.isChecked) {
            return CertifiedTableYearOfBirth.Companion.getYearOfBirthString(context0, this.yearPair.getFromYear(), this.yearPair.getToYear());
        }
        String s = context0.getString(Z0.CertifiedTableYearOfBirthFragment_no_limit);
        A.checkNotNull(s);
        return s;
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        parcel0.writeInt(this.birthYear);
        this.yearPair.writeToParcel(parcel0, v);
        parcel0.writeInt(((int)this.isChecked));
    }
}

