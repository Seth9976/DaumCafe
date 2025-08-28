package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UserPostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "post", "Lnet/daum/android/cafe/v5/domain/model/PostDetailModel;", "contentSummary", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "table", "Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/PostDetailModel;Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;)V", "getPost", "()Lnet/daum/android/cafe/v5/domain/model/PostDetailModel;", "getContentSummary", "()Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "getTable", "()Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserPostModel implements a {
    public static final int $stable = 8;
    private final ContentSummaryModel contentSummary;
    private final PostDetailModel post;
    private final TableSummaryModel table;

    public UserPostModel(PostDetailModel postDetailModel0, ContentSummaryModel contentSummaryModel0, TableSummaryModel tableSummaryModel0) {
        A.checkNotNullParameter(postDetailModel0, "post");
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(tableSummaryModel0, "table");
        super();
        this.post = postDetailModel0;
        this.contentSummary = contentSummaryModel0;
        this.table = tableSummaryModel0;
    }

    public final PostDetailModel component1() {
        return this.post;
    }

    public final ContentSummaryModel component2() {
        return this.contentSummary;
    }

    public final TableSummaryModel component3() {
        return this.table;
    }

    public final UserPostModel copy(PostDetailModel postDetailModel0, ContentSummaryModel contentSummaryModel0, TableSummaryModel tableSummaryModel0) {
        A.checkNotNullParameter(postDetailModel0, "post");
        A.checkNotNullParameter(contentSummaryModel0, "contentSummary");
        A.checkNotNullParameter(tableSummaryModel0, "table");
        return new UserPostModel(postDetailModel0, contentSummaryModel0, tableSummaryModel0);
    }

    public static UserPostModel copy$default(UserPostModel userPostModel0, PostDetailModel postDetailModel0, ContentSummaryModel contentSummaryModel0, TableSummaryModel tableSummaryModel0, int v, Object object0) {
        if((v & 1) != 0) {
            postDetailModel0 = userPostModel0.post;
        }
        if((v & 2) != 0) {
            contentSummaryModel0 = userPostModel0.contentSummary;
        }
        if((v & 4) != 0) {
            tableSummaryModel0 = userPostModel0.table;
        }
        return userPostModel0.copy(postDetailModel0, contentSummaryModel0, tableSummaryModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserPostModel)) {
            return false;
        }
        if(!A.areEqual(this.post, ((UserPostModel)object0).post)) {
            return false;
        }
        return A.areEqual(this.contentSummary, ((UserPostModel)object0).contentSummary) ? A.areEqual(this.table, ((UserPostModel)object0).table) : false;
    }

    public final ContentSummaryModel getContentSummary() {
        return this.contentSummary;
    }

    public final PostDetailModel getPost() {
        return this.post;
    }

    public final TableSummaryModel getTable() {
        return this.table;
    }

    @Override
    public int hashCode() {
        return this.table.hashCode() + (this.contentSummary.hashCode() + this.post.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "UserPostModel(post=" + this.post + ", contentSummary=" + this.contentSummary + ", table=" + this.table + ")";
    }
}

