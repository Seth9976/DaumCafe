package net.daum.android.cafe.v5.presentation.model;

import Tc.q;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeRelateShotModel;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchPostModel;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchResultModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)BC\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\r\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004H\u00C6\u0003J\u000F\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0004H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\bH\u00C6\u0003J\t\u0010 \u001A\u00020\nH\u00C6\u0003J\t\u0010!\u001A\u00020\nH\u00C6\u0003J\t\u0010\"\u001A\u00020\rH\u00C6\u0003JQ\u0010#\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\rH\u00C6\u0001J\u0013\u0010$\u001A\u00020\b2\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\nH\u00D6\u0001J\t\u0010(\u001A\u00020\rH\u00D6\u0001R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\u0013R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u001A\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00020\u00048VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u0011R\u0014\u0010\u001B\u001A\u00020\b8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001C\u0010\u0013\u00A8\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPostPage;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafePagingItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPost;", "list", "", "relateShots", "Lnet/daum/android/cafe/v5/presentation/model/OcafeRelateShot;", "isMore", "", "pageableCount", "", "totalCount", "searchCtx", "", "<init>", "(Ljava/util/List;Ljava/util/List;ZIILjava/lang/String;)V", "getList", "()Ljava/util/List;", "getRelateShots", "()Z", "getPageableCount", "()I", "getTotalCount", "getSearchCtx", "()Ljava/lang/String;", "items", "getItems", "canPaginate", "getCanPaginate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeShotSearchPostPage implements q {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPostPage$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchResultModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeShotSearchPostPage;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OcafeShotSearchResultModel)a0));
        }

        public OcafeShotSearchPostPage from(OcafeShotSearchResultModel ocafeShotSearchResultModel0) {
            A.checkNotNullParameter(ocafeShotSearchResultModel0, "model");
            Iterable iterable0 = ocafeShotSearchResultModel0.getList();
            net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost.Companion ocafeShotSearchPost$Companion0 = OcafeShotSearchPost.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(ocafeShotSearchPost$Companion0.from(((OcafeShotSearchPostModel)object0)));
            }
            Iterable iterable1 = ocafeShotSearchResultModel0.getRelateShots();
            net.daum.android.cafe.v5.presentation.model.OcafeRelateShot.Companion ocafeRelateShot$Companion0 = OcafeRelateShot.Companion;
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
            for(Object object1: iterable1) {
                arrayList1.add(ocafeRelateShot$Companion0.from(((OcafeRelateShotModel)object1)));
            }
            return new OcafeShotSearchPostPage(arrayList0, arrayList1, ocafeShotSearchResultModel0.isMore(), ocafeShotSearchResultModel0.getPageableCount(), ocafeShotSearchResultModel0.getTotalCount(), ocafeShotSearchResultModel0.getSearchCtx());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final boolean isMore;
    private final List list;
    private final int pageableCount;
    private final List relateShots;
    private final String searchCtx;
    private final int totalCount;

    static {
        OcafeShotSearchPostPage.Companion = new Companion(null);
        OcafeShotSearchPostPage.$stable = 8;
    }

    public OcafeShotSearchPostPage(List list0, List list1, boolean z, int v, int v1, String s) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(list1, "relateShots");
        A.checkNotNullParameter(s, "searchCtx");
        super();
        this.list = list0;
        this.relateShots = list1;
        this.isMore = z;
        this.pageableCount = v;
        this.totalCount = v1;
        this.searchCtx = s;
    }

    public final List component1() {
        return this.list;
    }

    public final List component2() {
        return this.relateShots;
    }

    public final boolean component3() {
        return this.isMore;
    }

    public final int component4() {
        return this.pageableCount;
    }

    public final int component5() {
        return this.totalCount;
    }

    public final String component6() {
        return this.searchCtx;
    }

    public final OcafeShotSearchPostPage copy(List list0, List list1, boolean z, int v, int v1, String s) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(list1, "relateShots");
        A.checkNotNullParameter(s, "searchCtx");
        return new OcafeShotSearchPostPage(list0, list1, z, v, v1, s);
    }

    public static OcafeShotSearchPostPage copy$default(OcafeShotSearchPostPage ocafeShotSearchPostPage0, List list0, List list1, boolean z, int v, int v1, String s, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = ocafeShotSearchPostPage0.list;
        }
        if((v2 & 2) != 0) {
            list1 = ocafeShotSearchPostPage0.relateShots;
        }
        if((v2 & 4) != 0) {
            z = ocafeShotSearchPostPage0.isMore;
        }
        if((v2 & 8) != 0) {
            v = ocafeShotSearchPostPage0.pageableCount;
        }
        if((v2 & 16) != 0) {
            v1 = ocafeShotSearchPostPage0.totalCount;
        }
        if((v2 & 0x20) != 0) {
            s = ocafeShotSearchPostPage0.searchCtx;
        }
        return ocafeShotSearchPostPage0.copy(list0, list1, z, v, v1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeShotSearchPostPage)) {
            return false;
        }
        if(!A.areEqual(this.list, ((OcafeShotSearchPostPage)object0).list)) {
            return false;
        }
        if(!A.areEqual(this.relateShots, ((OcafeShotSearchPostPage)object0).relateShots)) {
            return false;
        }
        if(this.isMore != ((OcafeShotSearchPostPage)object0).isMore) {
            return false;
        }
        if(this.pageableCount != ((OcafeShotSearchPostPage)object0).pageableCount) {
            return false;
        }
        return this.totalCount == ((OcafeShotSearchPostPage)object0).totalCount ? A.areEqual(this.searchCtx, ((OcafeShotSearchPostPage)object0).searchCtx) : false;
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.isMore;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.list;
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final List getRelateShots() {
        return this.relateShots;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.searchCtx.hashCode() + j0.c(this.totalCount, j0.c(this.pageableCount, j0.f(j0.i(this.relateShots, this.list.hashCode() * 0x1F, 0x1F), 0x1F, this.isMore), 0x1F), 0x1F);
    }

    public final boolean isMore() {
        return this.isMore;
    }

    @Override
    public String toString() {
        return "OcafeShotSearchPostPage(list=" + this.list + ", relateShots=" + this.relateShots + ", isMore=" + this.isMore + ", pageableCount=" + this.pageableCount + ", totalCount=" + this.totalCount + ", searchCtx=" + this.searchCtx + ")";
    }
}

