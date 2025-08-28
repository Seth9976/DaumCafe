package net.daum.android.cafe.v5.presentation.model;

import Tc.q;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OtablePopularPostsModel;
import net.daum.android.cafe.v5.domain.model.PostForListModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0087\b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0006HÆ\u0003J\u000F\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003J-\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0001J\u0013\u0010\u001D\u001A\u00020\u00042\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020\u0006HÖ\u0001J\t\u0010!\u001A\u00020\"HÖ\u0001R\u001A\u0010\u0003\u001A\u00020\u0004X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000B\u0010\f\"\u0004\b\r\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R \u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0018\u0010\f¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPosts;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafePagingItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPost;", "hasMore", "", "totalCount", "", "posts", "", "<init>", "(ZILjava/util/List;)V", "getHasMore", "()Z", "setHasMore", "(Z)V", "getTotalCount", "()I", "getPosts", "()Ljava/util/List;", "setPosts", "(Ljava/util/List;)V", "items", "getItems", "canPaginate", "getCanPaginate", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePopularPosts implements q {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPosts$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OtablePopularPostsModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPosts;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OtablePopularPostsModel)a0));
        }

        public OtablePopularPosts from(OtablePopularPostsModel otablePopularPostsModel0) {
            A.checkNotNullParameter(otablePopularPostsModel0, "model");
            boolean z = otablePopularPostsModel0.getHasMore();
            int v = otablePopularPostsModel0.getTotalCount();
            Iterable iterable0 = otablePopularPostsModel0.getPostList();
            net.daum.android.cafe.v5.presentation.model.OtablePopularPost.Companion otablePopularPost$Companion0 = OtablePopularPost.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(otablePopularPost$Companion0.from(((PostForListModel)object0)));
            }
            return new OtablePopularPosts(z, v, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private boolean hasMore;
    private List posts;
    private final int totalCount;

    static {
        OtablePopularPosts.Companion = new Companion(null);
        OtablePopularPosts.$stable = 8;
    }

    public OtablePopularPosts(boolean z, int v, List list0) {
        A.checkNotNullParameter(list0, "posts");
        super();
        this.hasMore = z;
        this.totalCount = v;
        this.posts = list0;
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final List component3() {
        return this.posts;
    }

    public final OtablePopularPosts copy(boolean z, int v, List list0) {
        A.checkNotNullParameter(list0, "posts");
        return new OtablePopularPosts(z, v, list0);
    }

    public static OtablePopularPosts copy$default(OtablePopularPosts otablePopularPosts0, boolean z, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            z = otablePopularPosts0.hasMore;
        }
        if((v1 & 2) != 0) {
            v = otablePopularPosts0.totalCount;
        }
        if((v1 & 4) != 0) {
            list0 = otablePopularPosts0.posts;
        }
        return otablePopularPosts0.copy(z, v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePopularPosts)) {
            return false;
        }
        if(this.hasMore != ((OtablePopularPosts)object0).hasMore) {
            return false;
        }
        return this.totalCount == ((OtablePopularPosts)object0).totalCount ? A.areEqual(this.posts, ((OtablePopularPosts)object0).posts) : false;
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.hasMore;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.posts;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.posts.hashCode() + j0.c(this.totalCount, Boolean.hashCode(this.hasMore) * 0x1F, 0x1F);
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setPosts(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.posts = list0;
    }

    @Override
    public String toString() {
        boolean z = this.hasMore;
        List list0 = this.posts;
        StringBuilder stringBuilder0 = new StringBuilder("OtablePopularPosts(hasMore=");
        stringBuilder0.append(z);
        stringBuilder0.append(", totalCount=");
        stringBuilder0.append(this.totalCount);
        stringBuilder0.append(", posts=");
        return d.d(stringBuilder0, list0, ")");
    }
}

