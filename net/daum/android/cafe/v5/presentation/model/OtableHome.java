package net.daum.android.cafe.v5.presentation.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableHomeModel;
import net.daum.android.cafe.v5.domain.model.UserTableSettingsModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001A\u00020\u0011J\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013J\u0006\u0010\u0014\u001A\u00020\u0011J\u0006\u0010\u0015\u001A\u00020\u0011J\t\u0010\u001D\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u001E\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u001F\u0010\u001F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010 \u001A\u00020!J\u0013\u0010\"\u001A\u00020\u00112\b\u0010#\u001A\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001A\u00020!HÖ\u0001J\t\u0010&\u001A\u00020\'HÖ\u0001J\u0016\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020!R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\f\u001A\u0004\u0018\u00010\r8F¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0016\u001A\u00020\u00118F¢\u0006\u0006\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001A\u00020\u00118F¢\u0006\u0006\u001A\u0004\b\u001A\u0010\u0018R\u0011\u0010\u001B\u001A\u00020\u00118F¢\u0006\u0006\u001A\u0004\b\u001C\u0010\u0018¨\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "Landroid/os/Parcelable;", "table", "Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "userTableSettings", "Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;)V", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;", "getUserTableSettings", "()Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "restrictedType", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "getRestrictedType", "()Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "isNotRestricted", "", "asJoinedCertProfileType", "Lnet/daum/android/cafe/v5/presentation/model/JoinedProfileType$Certified;", "isCreator", "needCertifiedProfile", "canWriteIfNotSuspended", "getCanWriteIfNotSuspended", "()Z", "canWriteDependingOnTableType", "getCanWriteDependingOnTableType", "needIdentityVerification", "getNeedIdentityVerification", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableHome implements Parcelable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableHome$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableHomeModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableHomeModel)a0));
        }

        public OtableHome from(OtableHomeModel otableHomeModel0) {
            A.checkNotNullParameter(otableHomeModel0, "model");
            OtableSimplified otableSimplified0 = OtableSimplified.Companion.from(otableHomeModel0.getTable());
            UserTableSettingsModel userTableSettingsModel0 = otableHomeModel0.getUserTableSettings();
            return userTableSettingsModel0 == null ? new OtableHome(otableSimplified0, null) : new OtableHome(otableSimplified0, UserTableSettings.Companion.from(userTableSettingsModel0));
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

        public final OtableHome createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            OtableSimplified otableSimplified0 = (OtableSimplified)OtableSimplified.CREATOR.createFromParcel(parcel0);
            return parcel0.readInt() == 0 ? new OtableHome(otableSimplified0, null) : new OtableHome(otableSimplified0, ((UserTableSettings)UserTableSettings.CREATOR.createFromParcel(parcel0)));
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }

        public final OtableHome[] newArray(int v) {
            return new OtableHome[v];
        }
    }

    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    public static final Companion Companion;
    private final OtableSimplified table;
    private final UserTableSettings userTableSettings;

    static {
        OtableHome.Companion = new Companion(null);
        OtableHome.CREATOR = new Creator();
        OtableHome.$stable = 8;
    }

    public OtableHome(OtableSimplified otableSimplified0, UserTableSettings userTableSettings0) {
        A.checkNotNullParameter(otableSimplified0, "table");
        super();
        this.table = otableSimplified0;
        this.userTableSettings = userTableSettings0;
    }

    public final Certified asJoinedCertProfileType() {
        JoinedProfileType joinedProfileType0 = this.userTableSettings == null ? null : this.userTableSettings.getJoinedProfileType();
        return joinedProfileType0 instanceof Certified ? ((Certified)joinedProfileType0) : null;
    }

    public final OtableSimplified component1() {
        return this.table;
    }

    public final UserTableSettings component2() {
        return this.userTableSettings;
    }

    public final OtableHome copy(OtableSimplified otableSimplified0, UserTableSettings userTableSettings0) {
        A.checkNotNullParameter(otableSimplified0, "table");
        return new OtableHome(otableSimplified0, userTableSettings0);
    }

    public static OtableHome copy$default(OtableHome otableHome0, OtableSimplified otableSimplified0, UserTableSettings userTableSettings0, int v, Object object0) {
        if((v & 1) != 0) {
            otableSimplified0 = otableHome0.table;
        }
        if((v & 2) != 0) {
            userTableSettings0 = otableHome0.userTableSettings;
        }
        return otableHome0.copy(otableSimplified0, userTableSettings0);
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
        if(!(object0 instanceof OtableHome)) {
            return false;
        }
        return A.areEqual(this.table, ((OtableHome)object0).table) ? A.areEqual(this.userTableSettings, ((OtableHome)object0).userTableSettings) : false;
    }

    public final boolean getCanWriteDependingOnTableType() {
        return this.table.getTableType() == TableType.Personal ? OtableDetailsKt.isCreator(this.userTableSettings) : true;
    }

    public final boolean getCanWriteIfNotSuspended() {
        return (this.userTableSettings == null || !this.userTableSettings.isSuspended() ? 0 : 1) ^ 1;
    }

    public final boolean getNeedIdentityVerification() {
        return this.table.getTableOptionType() == TableOptionType.IDENTITY_VERIFICATION;
    }

    public final TableRestrictedType getRestrictedType() {
        return this.table.getRestrictionStatus().getTableInfo();
    }

    public final OtableSimplified getTable() {
        return this.table;
    }

    public final UserTableSettings getUserTableSettings() {
        return this.userTableSettings;
    }

    @Override
    public int hashCode() {
        int v = this.table.hashCode();
        return this.userTableSettings == null ? v * 0x1F : v * 0x1F + this.userTableSettings.hashCode();
    }

    public final boolean isCreator() {
        return OtableDetailsKt.isCreator(this.userTableSettings);
    }

    public final boolean isNotRestricted() {
        return this.getRestrictedType() == null;
    }

    public final boolean needCertifiedProfile() {
        return this.table.getTableType().isCertified() && this.asJoinedCertProfileType() == null;
    }

    @Override
    public String toString() {
        return "OtableHome(table=" + this.table + ", userTableSettings=" + this.userTableSettings + ")";
    }

    @Override  // android.os.Parcelable
    public final void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "dest");
        this.table.writeToParcel(parcel0, v);
        UserTableSettings userTableSettings0 = this.userTableSettings;
        if(userTableSettings0 == null) {
            parcel0.writeInt(0);
            return;
        }
        parcel0.writeInt(1);
        userTableSettings0.writeToParcel(parcel0, v);
    }
}

