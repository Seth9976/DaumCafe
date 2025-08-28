package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\r\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u001F\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableHomeModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "table", "Lnet/daum/android/cafe/v5/domain/model/OtableSimplifiedModel;", "userTableSettings", "Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OtableSimplifiedModel;Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;)V", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/OtableSimplifiedModel;", "getUserTableSettings", "()Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableHomeModel implements a {
    public static final int $stable;
    private final OtableSimplifiedModel table;
    private final UserTableSettingsModel userTableSettings;

    public OtableHomeModel(OtableSimplifiedModel otableSimplifiedModel0, UserTableSettingsModel userTableSettingsModel0) {
        A.checkNotNullParameter(otableSimplifiedModel0, "table");
        super();
        this.table = otableSimplifiedModel0;
        this.userTableSettings = userTableSettingsModel0;
    }

    public final OtableSimplifiedModel component1() {
        return this.table;
    }

    public final UserTableSettingsModel component2() {
        return this.userTableSettings;
    }

    public final OtableHomeModel copy(OtableSimplifiedModel otableSimplifiedModel0, UserTableSettingsModel userTableSettingsModel0) {
        A.checkNotNullParameter(otableSimplifiedModel0, "table");
        return new OtableHomeModel(otableSimplifiedModel0, userTableSettingsModel0);
    }

    public static OtableHomeModel copy$default(OtableHomeModel otableHomeModel0, OtableSimplifiedModel otableSimplifiedModel0, UserTableSettingsModel userTableSettingsModel0, int v, Object object0) {
        if((v & 1) != 0) {
            otableSimplifiedModel0 = otableHomeModel0.table;
        }
        if((v & 2) != 0) {
            userTableSettingsModel0 = otableHomeModel0.userTableSettings;
        }
        return otableHomeModel0.copy(otableSimplifiedModel0, userTableSettingsModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableHomeModel)) {
            return false;
        }
        return A.areEqual(this.table, ((OtableHomeModel)object0).table) ? A.areEqual(this.userTableSettings, ((OtableHomeModel)object0).userTableSettings) : false;
    }

    public final OtableSimplifiedModel getTable() {
        return this.table;
    }

    public final UserTableSettingsModel getUserTableSettings() {
        return this.userTableSettings;
    }

    @Override
    public int hashCode() {
        int v = this.table.hashCode();
        return this.userTableSettings == null ? v * 0x1F : v * 0x1F + this.userTableSettings.hashCode();
    }

    @Override
    public String toString() {
        return "OtableHomeModel(table=" + this.table + ", userTableSettings=" + this.userTableSettings + ")";
    }
}

