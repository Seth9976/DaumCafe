package net.daum.android.cafe.v5.domain.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\f\u0012\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010\u00A2\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0005H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\t\u0010&\u001A\u00020\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0005H\u00C6\u0003J\u000B\u0010(\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\fH\u00C6\u0003J\t\u0010+\u001A\u00020\fH\u00C6\u0003J\t\u0010,\u001A\u00020\fH\u00C6\u0003J\u000F\u0010-\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010H\u00C6\u0003J\u007F\u0010.\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\f2\u000E\b\u0002\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010H\u00C6\u0001J\u0013\u0010/\u001A\u0002002\b\u00101\u001A\u0004\u0018\u000102H\u00D6\u0003J\t\u00103\u001A\u00020\fH\u00D6\u0001J\t\u00104\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0017R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0017R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\r\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u000E\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001ER\u0017\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"\u00A8\u00065"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTableModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "description", "tableType", "imageUrl", "tableOptionType", "introduction", "guestCount", "", "favoriteCount", "postCount", "posts", "", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTablePostModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getTableType", "getImageUrl", "getTableOptionType", "getIntroduction", "getGuestCount", "()I", "getFavoriteCount", "getPostCount", "getPosts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendTableModel implements a {
    public static final int $stable = 8;
    private final String description;
    private final int favoriteCount;
    private final int guestCount;
    private final String imageUrl;
    private final String introduction;
    private final String name;
    private final int postCount;
    private final List posts;
    private final long tableId;
    private final String tableOptionType;
    private final String tableType;

    public HomeRecommendTableModel(long v, String s, String s1, String s2, String s3, String s4, String s5, int v1, int v2, int v3, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "tableType");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(s5, "introduction");
        A.checkNotNullParameter(list0, "posts");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.tableType = s2;
        this.imageUrl = s3;
        this.tableOptionType = s4;
        this.introduction = s5;
        this.guestCount = v1;
        this.favoriteCount = v2;
        this.postCount = v3;
        this.posts = list0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.postCount;
    }

    public final List component11() {
        return this.posts;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.tableType;
    }

    public final String component5() {
        return this.imageUrl;
    }

    public final String component6() {
        return this.tableOptionType;
    }

    public final String component7() {
        return this.introduction;
    }

    public final int component8() {
        return this.guestCount;
    }

    public final int component9() {
        return this.favoriteCount;
    }

    public final HomeRecommendTableModel copy(long v, String s, String s1, String s2, String s3, String s4, String s5, int v1, int v2, int v3, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "tableType");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(s5, "introduction");
        A.checkNotNullParameter(list0, "posts");
        return new HomeRecommendTableModel(v, s, s1, s2, s3, s4, s5, v1, v2, v3, list0);
    }

    public static HomeRecommendTableModel copy$default(HomeRecommendTableModel homeRecommendTableModel0, long v, String s, String s1, String s2, String s3, String s4, String s5, int v1, int v2, int v3, List list0, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : homeRecommendTableModel0.tableId;
        String s6 = (v4 & 2) == 0 ? s : homeRecommendTableModel0.name;
        String s7 = (v4 & 4) == 0 ? s1 : homeRecommendTableModel0.description;
        String s8 = (v4 & 8) == 0 ? s2 : homeRecommendTableModel0.tableType;
        String s9 = (v4 & 16) == 0 ? s3 : homeRecommendTableModel0.imageUrl;
        String s10 = (v4 & 0x20) == 0 ? s4 : homeRecommendTableModel0.tableOptionType;
        String s11 = (v4 & 0x40) == 0 ? s5 : homeRecommendTableModel0.introduction;
        int v6 = (v4 & 0x80) == 0 ? v1 : homeRecommendTableModel0.guestCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : homeRecommendTableModel0.favoriteCount;
        int v8 = (v4 & 0x200) == 0 ? v3 : homeRecommendTableModel0.postCount;
        return (v4 & 0x400) == 0 ? homeRecommendTableModel0.copy(v5, s6, s7, s8, s9, s10, s11, v6, v7, v8, list0) : homeRecommendTableModel0.copy(v5, s6, s7, s8, s9, s10, s11, v6, v7, v8, homeRecommendTableModel0.posts);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendTableModel)) {
            return false;
        }
        if(this.tableId != ((HomeRecommendTableModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((HomeRecommendTableModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((HomeRecommendTableModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.tableType, ((HomeRecommendTableModel)object0).tableType)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((HomeRecommendTableModel)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((HomeRecommendTableModel)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((HomeRecommendTableModel)object0).introduction)) {
            return false;
        }
        if(this.guestCount != ((HomeRecommendTableModel)object0).guestCount) {
            return false;
        }
        if(this.favoriteCount != ((HomeRecommendTableModel)object0).favoriteCount) {
            return false;
        }
        return this.postCount == ((HomeRecommendTableModel)object0).postCount ? A.areEqual(this.posts, ((HomeRecommendTableModel)object0).posts) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPostCount() {
        return this.postCount;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableOptionType() {
        return this.tableOptionType;
    }

    public final String getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.tableType), 0x1F, this.imageUrl);
        return this.tableOptionType == null ? this.posts.hashCode() + j0.c(this.postCount, j0.c(this.favoriteCount, j0.c(this.guestCount, j0.e(v * 0x1F, 0x1F, this.introduction), 0x1F), 0x1F), 0x1F) : this.posts.hashCode() + j0.c(this.postCount, j0.c(this.favoriteCount, j0.c(this.guestCount, j0.e((v + this.tableOptionType.hashCode()) * 0x1F, 0x1F, this.introduction), 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeRecommendTableModel(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", tableType=", this.tableType);
        z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", tableOptionType=", this.tableOptionType);
        stringBuilder0.append(", introduction=");
        stringBuilder0.append(this.introduction);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", posts=");
        stringBuilder0.append(this.posts);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

