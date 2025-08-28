package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "postOptions", "Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "comments", "", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "hasMore", "", "commentsTotalCount", "", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;Ljava/util/List;ZI)V", "getPostOptions", "()Lnet/daum/android/cafe/v5/domain/model/PostOptionsModel;", "getComments", "()Ljava/util/List;", "getHasMore", "()Z", "getCommentsTotalCount", "()I", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostCommentsModel implements a {
    public static final int $stable = 8;
    private final List comments;
    private final int commentsTotalCount;
    private final boolean hasMore;
    private final PostOptionsModel postOptions;

    public OtablePostCommentsModel(PostOptionsModel postOptionsModel0, List list0, boolean z, int v) {
        A.checkNotNullParameter(postOptionsModel0, "postOptions");
        A.checkNotNullParameter(list0, "comments");
        super();
        this.postOptions = postOptionsModel0;
        this.comments = list0;
        this.hasMore = z;
        this.commentsTotalCount = v;
    }

    public final List getComments() {
        return this.comments;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final PostOptionsModel getPostOptions() {
        return this.postOptions;
    }
}

