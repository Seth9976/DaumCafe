package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/JoinedTablesModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profile", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "joinedTables", "", "Lnet/daum/android/cafe/v5/domain/model/JoinedTableModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;Ljava/util/List;)V", "getProfile", "()Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "getJoinedTables", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class JoinedTablesModel implements a {
    public static final int $stable = 8;
    private final List joinedTables;
    private final OcafeProfileModel profile;

    public JoinedTablesModel(OcafeProfileModel ocafeProfileModel0, List list0) {
        A.checkNotNullParameter(ocafeProfileModel0, "profile");
        A.checkNotNullParameter(list0, "joinedTables");
        super();
        this.profile = ocafeProfileModel0;
        this.joinedTables = list0;
    }

    public final OcafeProfileModel component1() {
        return this.profile;
    }

    public final List component2() {
        return this.joinedTables;
    }

    public final JoinedTablesModel copy(OcafeProfileModel ocafeProfileModel0, List list0) {
        A.checkNotNullParameter(ocafeProfileModel0, "profile");
        A.checkNotNullParameter(list0, "joinedTables");
        return new JoinedTablesModel(ocafeProfileModel0, list0);
    }

    public static JoinedTablesModel copy$default(JoinedTablesModel joinedTablesModel0, OcafeProfileModel ocafeProfileModel0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeProfileModel0 = joinedTablesModel0.profile;
        }
        if((v & 2) != 0) {
            list0 = joinedTablesModel0.joinedTables;
        }
        return joinedTablesModel0.copy(ocafeProfileModel0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinedTablesModel)) {
            return false;
        }
        return A.areEqual(this.profile, ((JoinedTablesModel)object0).profile) ? A.areEqual(this.joinedTables, ((JoinedTablesModel)object0).joinedTables) : false;
    }

    public final List getJoinedTables() {
        return this.joinedTables;
    }

    public final OcafeProfileModel getProfile() {
        return this.profile;
    }

    @Override
    public int hashCode() {
        return this.joinedTables.hashCode() + this.profile.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "JoinedTablesModel(profile=" + this.profile + ", joinedTables=" + this.joinedTables + ")";
    }
}

