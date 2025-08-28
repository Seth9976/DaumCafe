package net.daum.android.cafe.v5.presentation.model;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.ExploreOtableModel;
import net.daum.android.cafe.v5.domain.model.TableExploreNewPostItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000B\n\u0002\b\u0012\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0001<Bc\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\f\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u0012\u0006\u0010\u0014\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0015\u0010\u0016J\t\u0010-\u001A\u00020\u0003H\u00C6\u0003J\t\u0010.\u001A\u00020\u0005H\u00C6\u0003J\t\u0010/\u001A\u00020\u0005H\u00C6\u0003J\t\u00100\u001A\u00020\bH\u00C6\u0003J\t\u00101\u001A\u00020\nH\u00C6\u0003J\u000F\u00102\u001A\b\u0012\u0004\u0012\u00020\r0\fH\u00C6\u0003J\u000F\u00103\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FH\u00C6\u0003J\t\u00104\u001A\u00020\u0012H\u00C6\u0003J\t\u00105\u001A\u00020\u0012H\u00C6\u0003J\t\u00106\u001A\u00020\u0003H\u00C6\u0003Jy\u00107\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f2\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00122\b\b\u0002\u0010\u0014\u001A\u00020\u0003H\u00C6\u0001J\u0013\u00108\u001A\u00020+2\b\u00109\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010:\u001A\u00020\u0012H\u00D6\u0001J\t\u0010;\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R \u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\'R\u0011\u0010\u0014\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u0018R\u0011\u0010*\u001A\u00020+\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010,\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;", "", "tableId", "", "name", "", "description", "imageUrl", "Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "recentPosts", "", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem;", "favoriteState", "Landroidx/compose/runtime/MutableState;", "Lnet/daum/android/cafe/favorite/FavoriteState;", "guestCount", "", "favoriteUserCount", "postCount", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;Lnet/daum/android/cafe/v5/presentation/model/TableType;Ljava/util/List;Landroidx/compose/runtime/MutableState;IIJ)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeImage;", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "getRecentPosts", "()Ljava/util/List;", "getFavoriteState", "()Landroidx/compose/runtime/MutableState;", "setFavoriteState", "(Landroidx/compose/runtime/MutableState;)V", "getGuestCount", "()I", "getFavoriteUserCount", "getPostCount", "isCertified", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableExploreItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/ExploreOtableModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((ExploreOtableModel)a0));
        }

        public OtableExploreItem from(ExploreOtableModel exploreOtableModel0) {
            A.checkNotNullParameter(exploreOtableModel0, "model");
            long v = exploreOtableModel0.getTableId();
            String s = exploreOtableModel0.getName();
            String s1 = exploreOtableModel0.getDescription();
            OcafeImage ocafeImage0 = new OcafeImage(exploreOtableModel0.getImageUrl());
            TableType tableType0 = TableType.Companion.from(exploreOtableModel0.getTableType());
            Iterable iterable0 = exploreOtableModel0.getRecentPosts();
            net.daum.android.cafe.v5.presentation.model.OtableExploreNewPostItem.Companion otableExploreNewPostItem$Companion0 = OtableExploreNewPostItem.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(otableExploreNewPostItem$Companion0.from(((TableExploreNewPostItemModel)object0)));
            }
            return new OtableExploreItem(v, s, s1, ocafeImage0, tableType0, arrayList0, S1.mutableStateOf$default(exploreOtableModel0.getFavoriteState(), null, 2, null), exploreOtableModel0.getGuestCount(), exploreOtableModel0.getFavoriteUserCount(), exploreOtableModel0.getPostCount());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String description;
    private D0 favoriteState;
    private final int favoriteUserCount;
    private final int guestCount;
    private final OcafeImage imageUrl;
    private final boolean isCertified;
    private final String name;
    private final long postCount;
    private final List recentPosts;
    private final long tableId;
    private final TableType tableType;

    static {
        OtableExploreItem.Companion = new Companion(null);
        OtableExploreItem.$stable = 8;
    }

    public OtableExploreItem(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, List list0, D0 d00, int v1, int v2, long v3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "imageUrl");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(list0, "recentPosts");
        A.checkNotNullParameter(d00, "favoriteState");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = ocafeImage0;
        this.tableType = tableType0;
        this.recentPosts = list0;
        this.favoriteState = d00;
        this.guestCount = v1;
        this.favoriteUserCount = v2;
        this.postCount = v3;
        this.isCertified = tableType0.isCertified();
    }

    public final long component1() {
        return this.tableId;
    }

    public final long component10() {
        return this.postCount;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final OcafeImage component4() {
        return this.imageUrl;
    }

    public final TableType component5() {
        return this.tableType;
    }

    public final List component6() {
        return this.recentPosts;
    }

    public final D0 component7() {
        return this.favoriteState;
    }

    public final int component8() {
        return this.guestCount;
    }

    public final int component9() {
        return this.favoriteUserCount;
    }

    public final OtableExploreItem copy(long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, List list0, D0 d00, int v1, int v2, long v3) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(ocafeImage0, "imageUrl");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(list0, "recentPosts");
        A.checkNotNullParameter(d00, "favoriteState");
        return new OtableExploreItem(v, s, s1, ocafeImage0, tableType0, list0, d00, v1, v2, v3);
    }

    public static OtableExploreItem copy$default(OtableExploreItem otableExploreItem0, long v, String s, String s1, OcafeImage ocafeImage0, TableType tableType0, List list0, D0 d00, int v1, int v2, long v3, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otableExploreItem0.tableId;
        String s2 = (v4 & 2) == 0 ? s : otableExploreItem0.name;
        String s3 = (v4 & 4) == 0 ? s1 : otableExploreItem0.description;
        OcafeImage ocafeImage1 = (v4 & 8) == 0 ? ocafeImage0 : otableExploreItem0.imageUrl;
        TableType tableType1 = (v4 & 16) == 0 ? tableType0 : otableExploreItem0.tableType;
        List list1 = (v4 & 0x20) == 0 ? list0 : otableExploreItem0.recentPosts;
        D0 d01 = (v4 & 0x40) == 0 ? d00 : otableExploreItem0.favoriteState;
        int v6 = (v4 & 0x80) == 0 ? v1 : otableExploreItem0.guestCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : otableExploreItem0.favoriteUserCount;
        return (v4 & 0x200) == 0 ? otableExploreItem0.copy(v5, s2, s3, ocafeImage1, tableType1, list1, d01, v6, v7, v3) : otableExploreItem0.copy(v5, s2, s3, ocafeImage1, tableType1, list1, d01, v6, v7, otableExploreItem0.postCount);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableExploreItem)) {
            return false;
        }
        if(this.tableId != ((OtableExploreItem)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableExploreItem)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableExploreItem)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableExploreItem)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((OtableExploreItem)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.recentPosts, ((OtableExploreItem)object0).recentPosts)) {
            return false;
        }
        if(!A.areEqual(this.favoriteState, ((OtableExploreItem)object0).favoriteState)) {
            return false;
        }
        if(this.guestCount != ((OtableExploreItem)object0).guestCount) {
            return false;
        }
        return this.favoriteUserCount == ((OtableExploreItem)object0).favoriteUserCount ? this.postCount == ((OtableExploreItem)object0).postCount : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final D0 getFavoriteState() {
        return this.favoriteState;
    }

    public final int getFavoriteUserCount() {
        return this.favoriteUserCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final OcafeImage getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final long getPostCount() {
        return this.postCount;
    }

    public final List getRecentPosts() {
        return this.recentPosts;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.postCount) + j0.c(this.favoriteUserCount, j0.c(this.guestCount, (this.favoriteState.hashCode() + j0.i(this.recentPosts, (this.tableType.hashCode() + z.d(this.imageUrl, j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F)) * 0x1F, 0x1F)) * 0x1F, 0x1F), 0x1F);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final void setFavoriteState(D0 d00) {
        A.checkNotNullParameter(d00, "<set-?>");
        this.favoriteState = d00;
    }

    @Override
    public String toString() {
        D0 d00 = this.favoriteState;
        StringBuilder stringBuilder0 = z.n("OtableExploreItem(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", description=");
        stringBuilder0.append(this.description);
        stringBuilder0.append(", imageUrl=");
        stringBuilder0.append(this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", recentPosts=");
        stringBuilder0.append(this.recentPosts);
        stringBuilder0.append(", favoriteState=");
        stringBuilder0.append(d00);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", favoriteUserCount=");
        stringBuilder0.append(this.favoriteUserCount);
        stringBuilder0.append(", postCount=");
        return e.n(this.postCount, ")", stringBuilder0);
    }
}

