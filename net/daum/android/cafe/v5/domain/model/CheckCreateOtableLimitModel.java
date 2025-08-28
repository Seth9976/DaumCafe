package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CheckCreateOtableLimitModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "limitTypeOfUser", "Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "tableCreationLimitPolicy", "Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel;)V", "getLimitTypeOfUser", "()Lnet/daum/android/cafe/v5/domain/model/LimitTypeOfUserModel;", "getTableCreationLimitPolicy", "()Lnet/daum/android/cafe/v5/domain/model/TableCreationLimitPolicyModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CheckCreateOtableLimitModel implements a {
    public static final int $stable;
    private final LimitTypeOfUserModel limitTypeOfUser;
    private final TableCreationLimitPolicyModel tableCreationLimitPolicy;

    public CheckCreateOtableLimitModel(LimitTypeOfUserModel limitTypeOfUserModel0, TableCreationLimitPolicyModel tableCreationLimitPolicyModel0) {
        A.checkNotNullParameter(tableCreationLimitPolicyModel0, "tableCreationLimitPolicy");
        super();
        this.limitTypeOfUser = limitTypeOfUserModel0;
        this.tableCreationLimitPolicy = tableCreationLimitPolicyModel0;
    }

    public final LimitTypeOfUserModel getLimitTypeOfUser() {
        return this.limitTypeOfUser;
    }

    public final TableCreationLimitPolicyModel getTableCreationLimitPolicy() {
        return this.tableCreationLimitPolicy;
    }
}

