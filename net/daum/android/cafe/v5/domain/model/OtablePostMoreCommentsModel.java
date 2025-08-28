package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePostMoreCommentsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "comments", "", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "hasMore", "", "<init>", "(Ljava/util/List;Z)V", "getComments", "()Ljava/util/List;", "getHasMore", "()Z", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostMoreCommentsModel implements a {
    public static final int $stable = 8;
    private final List comments;
    private final boolean hasMore;

    public OtablePostMoreCommentsModel(List list0, boolean z) {
        A.checkNotNullParameter(list0, "comments");
        super();
        this.comments = list0;
        this.hasMore = z;
    }

    public final List getComments() {
        return this.comments;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }
}

