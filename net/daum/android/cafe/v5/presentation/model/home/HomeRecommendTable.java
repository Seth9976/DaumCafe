package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTableModel;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTablePostModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001D\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 32\u00020\u0001:\u00013Bg\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001A\u00020\u0005\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\u0006\u0010\f\u001A\u00020\u0005\u0012\u0006\u0010\r\u001A\u00020\u0005\u0012\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F\u00A2\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0005H\u00C6\u0003J\t\u0010#\u001A\u00020\u0005H\u00C6\u0003J\t\u0010$\u001A\u00020\u0005H\u00C6\u0003J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\u000B\u0010&\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0005H\u00C6\u0003J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\t\u0010)\u001A\u00020\u0005H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\u000F\u0010+\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FH\u00C6\u0003J\u007F\u0010,\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u00052\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001A\u00020\u00052\b\b\u0002\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010\f\u001A\u00020\u00052\b\b\u0002\u0010\r\u001A\u00020\u00052\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FH\u00C6\u0001J\u0013\u0010-\u001A\u00020.2\b\u0010/\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u00100\u001A\u000201H\u00D6\u0001J\t\u00102\u001A\u00020\u0005H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0011\u0010\b\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0016R\u0011\u0010\n\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0016R\u0011\u0010\f\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0016R\u0011\u0010\r\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0016R\u0017\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 \u00A8\u00064"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTable;", "", "tableId", "", "name", "", "description", "tableType", "image", "tableOptionType", "introduction", "guestCount", "favoriteCount", "postCount", "posts", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTablePost;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getTableType", "getImage", "getTableOptionType", "getIntroduction", "getGuestCount", "getFavoriteCount", "getPostCount", "getPosts", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendTable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTableModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeRecommendTableModel)a0));
        }

        public HomeRecommendTable from(HomeRecommendTableModel homeRecommendTableModel0) {
            A.checkNotNullParameter(homeRecommendTableModel0, "model");
            long v = homeRecommendTableModel0.getTableId();
            String s = homeRecommendTableModel0.getName();
            String s1 = homeRecommendTableModel0.getDescription();
            String s2 = homeRecommendTableModel0.getTableType();
            String s3 = new OcafeImage(homeRecommendTableModel0.getImageUrl()).getSmall();
            String s4 = homeRecommendTableModel0.getTableOptionType();
            String s5 = homeRecommendTableModel0.getIntroduction();
            String s6 = x.getFormattedCountWithMaxAppendUnit(homeRecommendTableModel0.getGuestCount(), 0x98967F);
            String s7 = x.getFormattedCountWithMaxAppendUnit(homeRecommendTableModel0.getFavoriteCount(), 0x98967F);
            String s8 = x.getFormattedCountWithMax(homeRecommendTableModel0.getPostCount(), 0x98967F);
            Iterable iterable0 = homeRecommendTableModel0.getPosts();
            net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTablePost.Companion homeRecommendTablePost$Companion0 = HomeRecommendTablePost.Companion;
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(homeRecommendTablePost$Companion0.from(((HomeRecommendTablePostModel)object0)));
            }
            return new HomeRecommendTable(v, s, s1, s2, s3, s4, s5, s6, s7, s8, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String description;
    private final String favoriteCount;
    private final String guestCount;
    private final String image;
    private final String introduction;
    private final String name;
    private final String postCount;
    private final List posts;
    private final long tableId;
    private final String tableOptionType;
    private final String tableType;

    static {
        HomeRecommendTable.Companion = new Companion(null);
        HomeRecommendTable.$stable = 8;
    }

    public HomeRecommendTable(long v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "tableType");
        A.checkNotNullParameter(s3, "image");
        A.checkNotNullParameter(s5, "introduction");
        A.checkNotNullParameter(s6, "guestCount");
        A.checkNotNullParameter(s7, "favoriteCount");
        A.checkNotNullParameter(s8, "postCount");
        A.checkNotNullParameter(list0, "posts");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.tableType = s2;
        this.image = s3;
        this.tableOptionType = s4;
        this.introduction = s5;
        this.guestCount = s6;
        this.favoriteCount = s7;
        this.postCount = s8;
        this.posts = list0;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component10() {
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
        return this.image;
    }

    public final String component6() {
        return this.tableOptionType;
    }

    public final String component7() {
        return this.introduction;
    }

    public final String component8() {
        return this.guestCount;
    }

    public final String component9() {
        return this.favoriteCount;
    }

    public final HomeRecommendTable copy(long v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "tableType");
        A.checkNotNullParameter(s3, "image");
        A.checkNotNullParameter(s5, "introduction");
        A.checkNotNullParameter(s6, "guestCount");
        A.checkNotNullParameter(s7, "favoriteCount");
        A.checkNotNullParameter(s8, "postCount");
        A.checkNotNullParameter(list0, "posts");
        return new HomeRecommendTable(v, s, s1, s2, s3, s4, s5, s6, s7, s8, list0);
    }

    public static HomeRecommendTable copy$default(HomeRecommendTable homeRecommendTable0, long v, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, List list0, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : homeRecommendTable0.tableId;
        String s9 = (v1 & 2) == 0 ? s : homeRecommendTable0.name;
        String s10 = (v1 & 4) == 0 ? s1 : homeRecommendTable0.description;
        String s11 = (v1 & 8) == 0 ? s2 : homeRecommendTable0.tableType;
        String s12 = (v1 & 16) == 0 ? s3 : homeRecommendTable0.image;
        String s13 = (v1 & 0x20) == 0 ? s4 : homeRecommendTable0.tableOptionType;
        String s14 = (v1 & 0x40) == 0 ? s5 : homeRecommendTable0.introduction;
        String s15 = (v1 & 0x80) == 0 ? s6 : homeRecommendTable0.guestCount;
        String s16 = (v1 & 0x100) == 0 ? s7 : homeRecommendTable0.favoriteCount;
        String s17 = (v1 & 0x200) == 0 ? s8 : homeRecommendTable0.postCount;
        return (v1 & 0x400) == 0 ? homeRecommendTable0.copy(v2, s9, s10, s11, s12, s13, s14, s15, s16, s17, list0) : homeRecommendTable0.copy(v2, s9, s10, s11, s12, s13, s14, s15, s16, s17, homeRecommendTable0.posts);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendTable)) {
            return false;
        }
        if(this.tableId != ((HomeRecommendTable)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((HomeRecommendTable)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((HomeRecommendTable)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.tableType, ((HomeRecommendTable)object0).tableType)) {
            return false;
        }
        if(!A.areEqual(this.image, ((HomeRecommendTable)object0).image)) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((HomeRecommendTable)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((HomeRecommendTable)object0).introduction)) {
            return false;
        }
        if(!A.areEqual(this.guestCount, ((HomeRecommendTable)object0).guestCount)) {
            return false;
        }
        if(!A.areEqual(this.favoriteCount, ((HomeRecommendTable)object0).favoriteCount)) {
            return false;
        }
        return A.areEqual(this.postCount, ((HomeRecommendTable)object0).postCount) ? A.areEqual(this.posts, ((HomeRecommendTable)object0).posts) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFavoriteCount() {
        return this.favoriteCount;
    }

    public final String getGuestCount() {
        return this.guestCount;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPostCount() {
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
        int v = j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.tableType), 0x1F, this.image);
        return this.tableOptionType == null ? this.posts.hashCode() + j0.e(j0.e(j0.e(j0.e(v * 0x1F, 0x1F, this.introduction), 0x1F, this.guestCount), 0x1F, this.favoriteCount), 0x1F, this.postCount) : this.posts.hashCode() + j0.e(j0.e(j0.e(j0.e((v + this.tableOptionType.hashCode()) * 0x1F, 0x1F, this.introduction), 0x1F, this.guestCount), 0x1F, this.favoriteCount), 0x1F, this.postCount);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeRecommendTable(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", tableType=", this.tableType);
        z.z(stringBuilder0, ", image=", this.image, ", tableOptionType=", this.tableOptionType);
        z.z(stringBuilder0, ", introduction=", this.introduction, ", guestCount=", this.guestCount);
        z.z(stringBuilder0, ", favoriteCount=", this.favoriteCount, ", postCount=", this.postCount);
        stringBuilder0.append(", posts=");
        stringBuilder0.append(this.posts);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

