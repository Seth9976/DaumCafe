package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\u000F\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u00032\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u001C\u0010\u0011\u001A\u0004\u0018\u00010\u0012X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/LatestPostItemsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "hasMore", "", "lastToken", "", "items", "", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemModel;", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "getHasMore", "()Z", "getLastToken", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "noticePost", "Lnet/daum/android/cafe/v5/domain/model/PostModel;", "getNoticePost", "()Lnet/daum/android/cafe/v5/domain/model/PostModel;", "setNoticePost", "(Lnet/daum/android/cafe/v5/domain/model/PostModel;)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LatestPostItemsModel implements a {
    public static final int $stable = 8;
    private final boolean hasMore;
    private final List items;
    private final String lastToken;
    private PostModel noticePost;

    public LatestPostItemsModel(boolean z, String s, List list0) {
        A.checkNotNullParameter(s, "lastToken");
        A.checkNotNullParameter(list0, "items");
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.items = list0;
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.lastToken;
    }

    public final List component3() {
        return this.items;
    }

    public final LatestPostItemsModel copy(boolean z, String s, List list0) {
        A.checkNotNullParameter(s, "lastToken");
        A.checkNotNullParameter(list0, "items");
        return new LatestPostItemsModel(z, s, list0);
    }

    public static LatestPostItemsModel copy$default(LatestPostItemsModel latestPostItemsModel0, boolean z, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            z = latestPostItemsModel0.hasMore;
        }
        if((v & 2) != 0) {
            s = latestPostItemsModel0.lastToken;
        }
        if((v & 4) != 0) {
            list0 = latestPostItemsModel0.items;
        }
        return latestPostItemsModel0.copy(z, s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LatestPostItemsModel)) {
            return false;
        }
        if(this.hasMore != ((LatestPostItemsModel)object0).hasMore) {
            return false;
        }
        return A.areEqual(this.lastToken, ((LatestPostItemsModel)object0).lastToken) ? A.areEqual(this.items, ((LatestPostItemsModel)object0).items) : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getLastToken() {
        return this.lastToken;
    }

    public final PostModel getNoticePost() {
        return this.noticePost;
    }

    @Override
    public int hashCode() {
        return this.items.hashCode() + j0.e(Boolean.hashCode(this.hasMore) * 0x1F, 0x1F, this.lastToken);
    }

    public final void setNoticePost(PostModel postModel0) {
        this.noticePost = postModel0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LatestPostItemsModel(hasMore=");
        stringBuilder0.append(this.hasMore);
        stringBuilder0.append(", lastToken=");
        stringBuilder0.append(this.lastToken);
        stringBuilder0.append(", items=");
        return d.d(stringBuilder0, this.items, ")");
    }
}

