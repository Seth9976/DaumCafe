package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0007H\u00C6\u0003J\t\u0010(\u001A\u00020\u0007H\u00C6\u0003J\t\u0010)\u001A\u00020\u0007H\u00C6\u0003J\t\u0010*\u001A\u00020\u000BH\u00C6\u0003J\t\u0010+\u001A\u00020\u000BH\u00C6\u0003J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\u000F\u0010-\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FH\u00C6\u0003J\t\u0010.\u001A\u00020\u0012H\u00C6\u0003Js\u0010/\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\u00072\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u00032\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u0012H\u00C6\u0001J\u0013\u00100\u001A\u0002012\b\u00102\u001A\u0004\u0018\u000103H\u00D6\u0003J\t\u00104\u001A\u00020\u000BH\u00D6\u0001J\t\u00105\u001A\u00020\u0007H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\t\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\f\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0016R\u0017\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/ExploreOtableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "name", "", "imageUrl", "description", "favoriteUserCount", "", "guestCount", "postCount", "recentPosts", "", "Lnet/daum/android/cafe/v5/domain/model/TableExploreNewPostItemModel;", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "<init>", "(JLnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIJLjava/util/List;Lnet/daum/android/cafe/favorite/FavoriteState;)V", "getTableId", "()J", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getName", "()Ljava/lang/String;", "getImageUrl", "getDescription", "getFavoriteUserCount", "()I", "getGuestCount", "getPostCount", "getRecentPosts", "()Ljava/util/List;", "getFavoriteState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ExploreOtableModel implements a {
    public static final int $stable = 8;
    private final String description;
    private final FavoriteState favoriteState;
    private final int favoriteUserCount;
    private final int guestCount;
    private final String imageUrl;
    private final String name;
    private final long postCount;
    private final List recentPosts;
    private final long tableId;
    private final TableTypeModel tableType;

    public ExploreOtableModel(long v, TableTypeModel tableTypeModel0, String s, String s1, String s2, int v1, int v2, long v3, List list0, FavoriteState favoriteState0) {
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(list0, "recentPosts");
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        super();
        this.tableId = v;
        this.tableType = tableTypeModel0;
        this.name = s;
        this.imageUrl = s1;
        this.description = s2;
        this.favoriteUserCount = v1;
        this.guestCount = v2;
        this.postCount = v3;
        this.recentPosts = list0;
        this.favoriteState = favoriteState0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final FavoriteState component10() {
        return this.favoriteState;
    }

    public final TableTypeModel component2() {
        return this.tableType;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final String component5() {
        return this.description;
    }

    public final int component6() {
        return this.favoriteUserCount;
    }

    public final int component7() {
        return this.guestCount;
    }

    public final long component8() {
        return this.postCount;
    }

    public final List component9() {
        return this.recentPosts;
    }

    public final ExploreOtableModel copy(long v, TableTypeModel tableTypeModel0, String s, String s1, String s2, int v1, int v2, long v3, List list0, FavoriteState favoriteState0) {
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(list0, "recentPosts");
        A.checkNotNullParameter(favoriteState0, "favoriteState");
        return new ExploreOtableModel(v, tableTypeModel0, s, s1, s2, v1, v2, v3, list0, favoriteState0);
    }

    public static ExploreOtableModel copy$default(ExploreOtableModel exploreOtableModel0, long v, TableTypeModel tableTypeModel0, String s, String s1, String s2, int v1, int v2, long v3, List list0, FavoriteState favoriteState0, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : exploreOtableModel0.tableId;
        TableTypeModel tableTypeModel1 = (v4 & 2) == 0 ? tableTypeModel0 : exploreOtableModel0.tableType;
        String s3 = (v4 & 4) == 0 ? s : exploreOtableModel0.name;
        String s4 = (v4 & 8) == 0 ? s1 : exploreOtableModel0.imageUrl;
        String s5 = (v4 & 16) == 0 ? s2 : exploreOtableModel0.description;
        int v6 = (v4 & 0x20) == 0 ? v1 : exploreOtableModel0.favoriteUserCount;
        int v7 = (v4 & 0x40) == 0 ? v2 : exploreOtableModel0.guestCount;
        long v8 = (v4 & 0x80) == 0 ? v3 : exploreOtableModel0.postCount;
        List list1 = (v4 & 0x100) == 0 ? list0 : exploreOtableModel0.recentPosts;
        return (v4 & 0x200) == 0 ? exploreOtableModel0.copy(v5, tableTypeModel1, s3, s4, s5, v6, v7, v8, list1, favoriteState0) : exploreOtableModel0.copy(v5, tableTypeModel1, s3, s4, s5, v6, v7, v8, list1, exploreOtableModel0.favoriteState);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ExploreOtableModel)) {
            return false;
        }
        if(this.tableId != ((ExploreOtableModel)object0).tableId) {
            return false;
        }
        if(this.tableType != ((ExploreOtableModel)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.name, ((ExploreOtableModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((ExploreOtableModel)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.description, ((ExploreOtableModel)object0).description)) {
            return false;
        }
        if(this.favoriteUserCount != ((ExploreOtableModel)object0).favoriteUserCount) {
            return false;
        }
        if(this.guestCount != ((ExploreOtableModel)object0).guestCount) {
            return false;
        }
        if(this.postCount != ((ExploreOtableModel)object0).postCount) {
            return false;
        }
        return A.areEqual(this.recentPosts, ((ExploreOtableModel)object0).recentPosts) ? A.areEqual(this.favoriteState, ((ExploreOtableModel)object0).favoriteState) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final FavoriteState getFavoriteState() {
        return this.favoriteState;
    }

    public final int getFavoriteUserCount() {
        return this.favoriteUserCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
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

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return this.favoriteState.hashCode() + j0.i(this.recentPosts, androidx.compose.ui.contentcapture.a.c(j0.c(this.guestCount, j0.c(this.favoriteUserCount, j0.e(j0.e(j0.e((this.tableType.hashCode() + Long.hashCode(this.tableId) * 0x1F) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl), 0x1F, this.description), 0x1F), 0x1F), 0x1F, this.postCount), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ExploreOtableModel(tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        z.z(stringBuilder0, ", name=", this.name, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", description=");
        stringBuilder0.append(this.description);
        stringBuilder0.append(", favoriteUserCount=");
        stringBuilder0.append(this.favoriteUserCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", recentPosts=");
        stringBuilder0.append(this.recentPosts);
        stringBuilder0.append(", favoriteState=");
        stringBuilder0.append(this.favoriteState);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

