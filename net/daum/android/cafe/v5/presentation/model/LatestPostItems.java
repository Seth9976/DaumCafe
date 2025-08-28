package net.daum.android.cafe.v5.presentation.model;

import Tc.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemsModel;
import net.daum.android.cafe.v5.domain.model.PostModel;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0006HÆ\u0003J\u000F\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003J/\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u00042\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001J\t\u0010 \u001A\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER \u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00020\bX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001A\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0016\u0010\f¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafePagingItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItem;", "hasMore", "", "lastToken", "", "postList", "", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "getHasMore", "()Z", "getLastToken", "()Ljava/lang/String;", "getPostList", "()Ljava/util/List;", "setPostList", "(Ljava/util/List;)V", "items", "getItems", "canPaginate", "getCanPaginate", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LatestPostItems implements q {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemsModel;", "Lnet/daum/android/cafe/v5/presentation/model/LatestPostItems;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((LatestPostItemsModel)a0), b0);
        }

        public LatestPostItems from(LatestPostItemsModel latestPostItemsModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            A.checkNotNullParameter(latestPostItemsModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            boolean z = latestPostItemsModel0.getHasMore();
            String s = latestPostItemsModel0.getLastToken().length() == 0 ? null : latestPostItemsModel0.getLastToken();
            ArrayList arrayList0 = new ArrayList();
            PostModel postModel0 = latestPostItemsModel0.getNoticePost();
            if(postModel0 != null) {
                arrayList0.add(new Notice(new NoticePost(postModel0.getTableId(), postModel0.getPostId(), postModel0.getTitle())));
            }
            ArrayList arrayList1 = new ArrayList();
            for(Object object0: latestPostItemsModel0.getItems()) {
                LatestPostItem latestPostItem0 = LatestPostItem.Companion.from(((LatestPostItemModel)object0), b0);
                if(latestPostItem0 != null) {
                    arrayList1.add(latestPostItem0);
                }
            }
            arrayList0.addAll(arrayList1);
            return new LatestPostItems(z, s, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean hasMore;
    private final String lastToken;
    private List postList;

    static {
        LatestPostItems.Companion = new Companion(null);
        LatestPostItems.$stable = 8;
    }

    public LatestPostItems(boolean z, String s, List list0) {
        A.checkNotNullParameter(list0, "postList");
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.postList = list0;
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.lastToken;
    }

    public final List component3() {
        return this.postList;
    }

    public final LatestPostItems copy(boolean z, String s, List list0) {
        A.checkNotNullParameter(list0, "postList");
        return new LatestPostItems(z, s, list0);
    }

    public static LatestPostItems copy$default(LatestPostItems latestPostItems0, boolean z, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            z = latestPostItems0.hasMore;
        }
        if((v & 2) != 0) {
            s = latestPostItems0.lastToken;
        }
        if((v & 4) != 0) {
            list0 = latestPostItems0.postList;
        }
        return latestPostItems0.copy(z, s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LatestPostItems)) {
            return false;
        }
        if(this.hasMore != ((LatestPostItems)object0).hasMore) {
            return false;
        }
        return A.areEqual(this.lastToken, ((LatestPostItems)object0).lastToken) ? A.areEqual(this.postList, ((LatestPostItems)object0).postList) : false;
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
        return this.postList;
    }

    public final String getLastToken() {
        return this.lastToken;
    }

    public final List getPostList() {
        return this.postList;
    }

    @Override
    public int hashCode() {
        int v = Boolean.hashCode(this.hasMore);
        return this.lastToken == null ? this.postList.hashCode() + v * 961 : this.postList.hashCode() + (v * 0x1F + this.lastToken.hashCode()) * 0x1F;
    }

    public final void setPostList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.postList = list0;
    }

    @Override
    public String toString() {
        List list0 = this.postList;
        StringBuilder stringBuilder0 = new StringBuilder("LatestPostItems(hasMore=");
        stringBuilder0.append(this.hasMore);
        stringBuilder0.append(", lastToken=");
        stringBuilder0.append(this.lastToken);
        stringBuilder0.append(", postList=");
        return d.d(stringBuilder0, list0, ")");
    }
}

