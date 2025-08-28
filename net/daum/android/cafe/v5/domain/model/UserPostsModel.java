package net.daum.android.cafe.v5.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000E\u001A\u00020\u0006HÆ\u0003J#\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00062\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/UserPostsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "userPosts", "", "Lnet/daum/android/cafe/v5/domain/model/UserPostModel;", "hasMore", "", "<init>", "(Ljava/util/List;Z)V", "getUserPosts", "()Ljava/util/List;", "getHasMore", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class UserPostsModel implements a {
    public static final int $stable = 8;
    private final boolean hasMore;
    private final List userPosts;

    public UserPostsModel(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userPosts");
        super();
        this.userPosts = list0;
        this.hasMore = z;
    }

    public final List component1() {
        return this.userPosts;
    }

    public final boolean component2() {
        return this.hasMore;
    }

    public final UserPostsModel copy(List list0, boolean z) {
        A.checkNotNullParameter(list0, "userPosts");
        return new UserPostsModel(list0, z);
    }

    public static UserPostsModel copy$default(UserPostsModel userPostsModel0, List list0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = userPostsModel0.userPosts;
        }
        if((v & 2) != 0) {
            z = userPostsModel0.hasMore;
        }
        return userPostsModel0.copy(list0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserPostsModel)) {
            return false;
        }
        return A.areEqual(this.userPosts, ((UserPostsModel)object0).userPosts) ? this.hasMore == ((UserPostsModel)object0).hasMore : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getUserPosts() {
        return this.userPosts;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.hasMore) + this.userPosts.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "UserPostsModel(userPosts=" + this.userPosts + ", hasMore=" + this.hasMore + ")";
    }
}

