package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableNameHintModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "duplicateTable", "Lnet/daum/android/cafe/v5/domain/model/OtableRecommendNameModel;", "recommendTables", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OtableRecommendNameModel;Ljava/util/List;)V", "getDuplicateTable", "()Lnet/daum/android/cafe/v5/domain/model/OtableRecommendNameModel;", "getRecommendTables", "()Ljava/util/List;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableNameHintModel implements a {
    public static final int $stable = 8;
    private final OtableRecommendNameModel duplicateTable;
    private final List recommendTables;

    public OtableNameHintModel(OtableRecommendNameModel otableRecommendNameModel0, List list0) {
        A.checkNotNullParameter(list0, "recommendTables");
        super();
        this.duplicateTable = otableRecommendNameModel0;
        this.recommendTables = list0;
    }

    public final OtableRecommendNameModel getDuplicateTable() {
        return this.duplicateTable;
    }

    public final List getRecommendTables() {
        return this.recommendTables;
    }
}

