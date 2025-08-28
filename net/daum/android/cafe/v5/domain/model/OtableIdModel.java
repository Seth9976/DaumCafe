package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableIdModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "<init>", "(J)V", "getTableId", "()J", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableIdModel implements a {
    public static final int $stable;
    private final long tableId;

    public OtableIdModel(long v) {
        super();
        this.tableId = v;
    }

    public final long getTableId() {
        return this.tableId;
    }
}

