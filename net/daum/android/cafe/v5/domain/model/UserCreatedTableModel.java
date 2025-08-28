package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UserCreatedTableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "profile", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "table", "Lnet/daum/android/cafe/v5/domain/model/CreatedTableModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;Lnet/daum/android/cafe/v5/domain/model/CreatedTableModel;)V", "getProfile", "()Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/CreatedTableModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserCreatedTableModel implements a {
    public static final int $stable = 8;
    private final OcafeProfileModel profile;
    private final CreatedTableModel table;

    public UserCreatedTableModel(OcafeProfileModel ocafeProfileModel0, CreatedTableModel createdTableModel0) {
        A.checkNotNullParameter(ocafeProfileModel0, "profile");
        A.checkNotNullParameter(createdTableModel0, "table");
        super();
        this.profile = ocafeProfileModel0;
        this.table = createdTableModel0;
    }

    public final OcafeProfileModel getProfile() {
        return this.profile;
    }

    public final CreatedTableModel getTable() {
        return this.table;
    }
}

