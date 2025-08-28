package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchCommentResultModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "list", "", "Lnet/daum/android/cafe/v5/domain/model/SearchedCommentModel;", "isMore", "", "pageableCount", "", "totalCount", "<init>", "(Ljava/util/List;ZII)V", "getList", "()Ljava/util/List;", "()Z", "getPageableCount", "()I", "getTotalCount", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchCommentResultModel implements a {
    public static final int $stable = 8;
    private final boolean isMore;
    private final List list;
    private final int pageableCount;
    private final int totalCount;

    public SearchCommentResultModel(List list0, boolean z, int v, int v1) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.list = list0;
        this.isMore = z;
        this.pageableCount = v;
        this.totalCount = v1;
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public final boolean isMore() {
        return this.isMore;
    }
}

