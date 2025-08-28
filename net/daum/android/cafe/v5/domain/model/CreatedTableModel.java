package net.daum.android.cafe.v5.domain.model;

import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\r\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\n\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b \u0010\u0018R\u0011\u0010\f\u001A\u00020\r¢\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u000F¢\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001A\u0004\b%\u0010\"R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0013\u001A\u00020\u0014¢\u0006\b\n\u0000\u001A\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CreatedTableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "totalPostCount", "favoriteCount", "createdAt", "Ljava/time/OffsetDateTime;", "closedType", "Lnet/daum/android/cafe/v5/domain/model/TableClosedTypeModel;", "newPostAt", "existNewPost", "", "restrictionStatus", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;JJLjava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/TableClosedTypeModel;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getTotalPostCount", "getFavoriteCount", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getClosedType", "()Lnet/daum/android/cafe/v5/domain/model/TableClosedTypeModel;", "getNewPostAt", "getExistNewPost", "()Z", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CreatedTableModel implements a {
    public static final int $stable = 8;
    private final TableClosedTypeModel closedType;
    private final OffsetDateTime createdAt;
    private final String description;
    private final boolean existNewPost;
    private final long favoriteCount;
    private final String imageUrl;
    private final String name;
    private final OffsetDateTime newPostAt;
    private final TableRestrictionStatusModel restrictionStatus;
    private final long tableId;
    private final TableTypeModel tableType;
    private final long totalPostCount;

    public CreatedTableModel(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, long v1, long v2, OffsetDateTime offsetDateTime0, TableClosedTypeModel tableClosedTypeModel0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusModel tableRestrictionStatusModel0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusModel0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeModel0;
        this.totalPostCount = v1;
        this.favoriteCount = v2;
        this.createdAt = offsetDateTime0;
        this.closedType = tableClosedTypeModel0;
        this.newPostAt = offsetDateTime1;
        this.existNewPost = z;
        this.restrictionStatus = tableRestrictionStatusModel0;
    }

    public final TableClosedTypeModel getClosedType() {
        return this.closedType;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getExistNewPost() {
        return this.existNewPost;
    }

    public final long getFavoriteCount() {
        return this.favoriteCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final OffsetDateTime getNewPostAt() {
        return this.newPostAt;
    }

    public final TableRestrictionStatusModel getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }
}

