package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableRecommendNameModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRecommendNameModel implements a {
    public static final int $stable;
    private final String name;
    private final long tableId;
    private final TableTypeModel tableType;

    public OtableRecommendNameModel(long v, String s, TableTypeModel tableTypeModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        super();
        this.tableId = v;
        this.name = s;
        this.tableType = tableTypeModel0;
    }

    public final String getName() {
        return this.name;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }
}

