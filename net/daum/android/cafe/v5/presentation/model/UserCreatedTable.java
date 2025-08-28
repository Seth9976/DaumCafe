package net.daum.android.cafe.v5.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.UserCreatedTableModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserCreatedTable;", "", "profile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "table", "Lnet/daum/android/cafe/v5/presentation/model/CreatedTable;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;Lnet/daum/android/cafe/v5/presentation/model/CreatedTable;)V", "getProfile", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "getTable", "()Lnet/daum/android/cafe/v5/presentation/model/CreatedTable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserCreatedTable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/UserCreatedTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/UserCreatedTableModel;", "Lnet/daum/android/cafe/v5/presentation/model/UserCreatedTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((UserCreatedTableModel)a0));
        }

        public UserCreatedTable from(UserCreatedTableModel userCreatedTableModel0) {
            A.checkNotNullParameter(userCreatedTableModel0, "model");
            return new UserCreatedTable(OcafeProfile.Companion.from(userCreatedTableModel0.getProfile()), CreatedTable.Companion.from(userCreatedTableModel0.getTable()));
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OcafeProfile profile;
    private final CreatedTable table;

    static {
        UserCreatedTable.Companion = new Companion(null);
        UserCreatedTable.$stable = 8;
    }

    public UserCreatedTable(OcafeProfile ocafeProfile0, CreatedTable createdTable0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        A.checkNotNullParameter(createdTable0, "table");
        super();
        this.profile = ocafeProfile0;
        this.table = createdTable0;
    }

    public final OcafeProfile component1() {
        return this.profile;
    }

    public final CreatedTable component2() {
        return this.table;
    }

    public final UserCreatedTable copy(OcafeProfile ocafeProfile0, CreatedTable createdTable0) {
        A.checkNotNullParameter(ocafeProfile0, "profile");
        A.checkNotNullParameter(createdTable0, "table");
        return new UserCreatedTable(ocafeProfile0, createdTable0);
    }

    public static UserCreatedTable copy$default(UserCreatedTable userCreatedTable0, OcafeProfile ocafeProfile0, CreatedTable createdTable0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeProfile0 = userCreatedTable0.profile;
        }
        if((v & 2) != 0) {
            createdTable0 = userCreatedTable0.table;
        }
        return userCreatedTable0.copy(ocafeProfile0, createdTable0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserCreatedTable)) {
            return false;
        }
        return A.areEqual(this.profile, ((UserCreatedTable)object0).profile) ? A.areEqual(this.table, ((UserCreatedTable)object0).table) : false;
    }

    public final OcafeProfile getProfile() {
        return this.profile;
    }

    public final CreatedTable getTable() {
        return this.table;
    }

    @Override
    public int hashCode() {
        return this.table.hashCode() + this.profile.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "UserCreatedTable(profile=" + this.profile + ", table=" + this.table + ")";
    }
}

