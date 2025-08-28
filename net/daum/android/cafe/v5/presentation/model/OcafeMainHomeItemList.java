package net.daum.android.cafe.v5.presentation.model;

import Tc.q;
import cd.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemListModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\b\u0007\u0018\u0000 \u001D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001DBU\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00020\r¢\u0006\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0013R\u001A\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0014\u0010\u001B\u001A\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u001C\u0010\u0011¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;", "Lnet/daum/android/cafe/v5/presentation/screen/composable/foundation/lazy/CafePagingItemsProvider;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/MainHomeItem;", "hasMore", "", "lastToken", "", "firstToken", "secondLastToken", "poolDepth", "", "postsType", "items", "", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "getHasMore", "()Z", "getLastToken", "()Ljava/lang/String;", "getFirstToken", "getSecondLastToken", "getPoolDepth", "()I", "getPostsType", "getItems", "()Ljava/util/List;", "canPaginate", "getCanPaginate", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeMainHomeItemList implements q {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeMainHomeItemList;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((OcafeMainHomeItemListModel)a0));
        }

        public OcafeMainHomeItemList from(OcafeMainHomeItemListModel ocafeMainHomeItemListModel0) {
            A.checkNotNullParameter(ocafeMainHomeItemListModel0, "model");
            boolean z = ocafeMainHomeItemListModel0.getHasMore();
            String s = ocafeMainHomeItemListModel0.getLastToken();
            String s1 = ocafeMainHomeItemListModel0.getFirstToken();
            String s2 = ocafeMainHomeItemListModel0.getSecondLastToken();
            int v = ocafeMainHomeItemListModel0.getPoolDepth();
            String s3 = ocafeMainHomeItemListModel0.getPostsType();
            Iterable iterable0 = ocafeMainHomeItemListModel0.getItems();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(m.toHomeItem(((OcafeMainHomeItemModel)object0)));
            }
            return new OcafeMainHomeItemList(z, s, s1, s2, v, s3, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String firstToken;
    private final boolean hasMore;
    private final List items;
    private final String lastToken;
    private final int poolDepth;
    private final String postsType;
    private final String secondLastToken;

    static {
        OcafeMainHomeItemList.Companion = new Companion(null);
        OcafeMainHomeItemList.$stable = 8;
    }

    public OcafeMainHomeItemList(boolean z, String s, String s1, String s2, int v, String s3, List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.firstToken = s1;
        this.secondLastToken = s2;
        this.poolDepth = v;
        this.postsType = s3;
        this.items = list0;
    }

    public OcafeMainHomeItemList(boolean z, String s, String s1, String s2, int v, String s3, List list0, int v1, s s4) {
        this(z, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? s2 : null), v, ((v1 & 0x20) == 0 ? s3 : null), list0);
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.hasMore;
    }

    public final String getFirstToken() {
        return this.firstToken;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.items;
    }

    public final String getLastToken() {
        return this.lastToken;
    }

    public final int getPoolDepth() {
        return this.poolDepth;
    }

    public final String getPostsType() {
        return this.postsType;
    }

    public final String getSecondLastToken() {
        return this.secondLastToken;
    }
}

