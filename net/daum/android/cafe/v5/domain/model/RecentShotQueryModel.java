package net.daum.android.cafe.v5.domain.model;

import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0005HÆ\u0003J\u001D\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000B¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/RecentShotQueryModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "query", "", "date", "Ljava/time/OffsetDateTime;", "<init>", "(Ljava/lang/String;Ljava/time/OffsetDateTime;)V", "getQuery", "()Ljava/lang/String;", "getDate", "()Ljava/time/OffsetDateTime;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RecentShotQueryModel implements a {
    public static final int $stable = 8;
    private final OffsetDateTime date;
    private final String query;

    public RecentShotQueryModel(String s, OffsetDateTime offsetDateTime0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(offsetDateTime0, "date");
        super();
        this.query = s;
        this.date = offsetDateTime0;
    }

    public final String component1() {
        return this.query;
    }

    public final OffsetDateTime component2() {
        return this.date;
    }

    public final RecentShotQueryModel copy(String s, OffsetDateTime offsetDateTime0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(offsetDateTime0, "date");
        return new RecentShotQueryModel(s, offsetDateTime0);
    }

    public static RecentShotQueryModel copy$default(RecentShotQueryModel recentShotQueryModel0, String s, OffsetDateTime offsetDateTime0, int v, Object object0) {
        if((v & 1) != 0) {
            s = recentShotQueryModel0.query;
        }
        if((v & 2) != 0) {
            offsetDateTime0 = recentShotQueryModel0.date;
        }
        return recentShotQueryModel0.copy(s, offsetDateTime0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RecentShotQueryModel)) {
            return false;
        }
        return A.areEqual(this.query, ((RecentShotQueryModel)object0).query) ? A.areEqual(this.date, ((RecentShotQueryModel)object0).date) : false;
    }

    public final OffsetDateTime getDate() {
        return this.date;
    }

    public final String getQuery() {
        return this.query;
    }

    @Override
    public int hashCode() {
        return this.date.hashCode() + this.query.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "RecentShotQueryModel(query=" + this.query + ", date=" + this.date + ")";
    }
}

