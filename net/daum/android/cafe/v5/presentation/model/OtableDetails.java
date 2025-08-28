package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtableDetailsModel;
import net.daum.android.cafe.v5.domain.model.UserTableSettingsModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001A\u00020\rJ\t\u0010\u000E\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u000F\u001A\u0004\u0018\u00010\u0005HÆ\u0003J\u001F\u0010\u0010\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableDetails;", "", "table", "Lnet/daum/android/cafe/v5/presentation/model/Otable;", "userTableSettings", "Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/Otable;Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;)V", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/Otable;", "getUserTableSettings", "()Lnet/daum/android/cafe/v5/presentation/model/UserTableSettings;", "toOtableHome", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableDetails {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableDetails$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtableDetailsModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableDetails;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtableDetailsModel)a0));
        }

        public OtableDetails from(OtableDetailsModel otableDetailsModel0) {
            A.checkNotNullParameter(otableDetailsModel0, "model");
            Otable otable0 = Otable.Companion.from(otableDetailsModel0.getTable());
            UserTableSettingsModel userTableSettingsModel0 = otableDetailsModel0.getUserTableSettings();
            return userTableSettingsModel0 == null ? new OtableDetails(otable0, null) : new OtableDetails(otable0, UserTableSettings.Companion.from(userTableSettingsModel0));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final Otable table;
    private final UserTableSettings userTableSettings;

    static {
        OtableDetails.Companion = new Companion(null);
        OtableDetails.$stable = 8;
    }

    public OtableDetails(Otable otable0, UserTableSettings userTableSettings0) {
        A.checkNotNullParameter(otable0, "table");
        super();
        this.table = otable0;
        this.userTableSettings = userTableSettings0;
    }

    public final Otable component1() {
        return this.table;
    }

    public final UserTableSettings component2() {
        return this.userTableSettings;
    }

    public final OtableDetails copy(Otable otable0, UserTableSettings userTableSettings0) {
        A.checkNotNullParameter(otable0, "table");
        return new OtableDetails(otable0, userTableSettings0);
    }

    public static OtableDetails copy$default(OtableDetails otableDetails0, Otable otable0, UserTableSettings userTableSettings0, int v, Object object0) {
        if((v & 1) != 0) {
            otable0 = otableDetails0.table;
        }
        if((v & 2) != 0) {
            userTableSettings0 = otableDetails0.userTableSettings;
        }
        return otableDetails0.copy(otable0, userTableSettings0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableDetails)) {
            return false;
        }
        return A.areEqual(this.table, ((OtableDetails)object0).table) ? A.areEqual(this.userTableSettings, ((OtableDetails)object0).userTableSettings) : false;
    }

    public final Otable getTable() {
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

    public final OtableHome toOtableHome() {
        return new OtableHome(this.table.toOtableSimplified(), this.userTableSettings);
    }

    @Override
    public String toString() {
        return "OtableDetails(table=" + this.table + ", userTableSettings=" + this.userTableSettings + ")";
    }
}

