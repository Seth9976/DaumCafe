package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u001D\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001E\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001F\u001A\u00020\u0005HÆ\u0003J\t\u0010 \u001A\u00020\u0005HÆ\u0003J\t\u0010!\u001A\u00020\tHÆ\u0003J\u000F\u0010\"\u001A\b\u0012\u0004\u0012\u00020\f0\u000BHÆ\u0003JK\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BHÆ\u0001J\u0013\u0010$\u001A\u00020%2\b\u0010&\u001A\u0004\u0018\u00010\'HÖ\u0003J\t\u0010(\u001A\u00020)HÖ\u0001J\t\u0010*\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R!\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\f0\u000B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001A\u0010\u0018¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/RecommendTableItemModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "name", "", "description", "introduction", "tableType", "Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "posts", "", "Lnet/daum/android/cafe/v5/domain/model/RecommendTablePostModel;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;Ljava/util/List;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getIntroduction", "getTableType", "()Lnet/daum/android/cafe/v5/domain/model/TableTypeModel;", "getPosts", "()Ljava/util/List;", "shuffledPosts", "getShuffledPosts", "shuffledPosts$delegate", "Lkotlin/Lazy;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RecommendTableItemModel implements a {
    public static final int $stable = 8;
    private final String description;
    private final String introduction;
    private final String name;
    private final List posts;
    private final l shuffledPosts$delegate;
    private final long tableId;
    private final TableTypeModel tableType;

    public RecommendTableItemModel(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(list0, "posts");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.introduction = s2;
        this.tableType = tableTypeModel0;
        this.posts = list0;
        this.shuffledPosts$delegate = n.lazy(new net.daum.android.cafe.activity.cafe.menu.view.a(this, 23));
    }

    public static List a(RecommendTableItemModel recommendTableItemModel0) {
        return RecommendTableItemModel.shuffledPosts_delegate$lambda$0(recommendTableItemModel0);
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.introduction;
    }

    public final TableTypeModel component5() {
        return this.tableType;
    }

    public final List component6() {
        return this.posts;
    }

    public final RecommendTableItemModel copy(long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(tableTypeModel0, "tableType");
        A.checkNotNullParameter(list0, "posts");
        return new RecommendTableItemModel(v, s, s1, s2, tableTypeModel0, list0);
    }

    public static RecommendTableItemModel copy$default(RecommendTableItemModel recommendTableItemModel0, long v, String s, String s1, String s2, TableTypeModel tableTypeModel0, List list0, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : recommendTableItemModel0.tableId;
        String s3 = (v1 & 2) == 0 ? s : recommendTableItemModel0.name;
        String s4 = (v1 & 4) == 0 ? s1 : recommendTableItemModel0.description;
        String s5 = (v1 & 8) == 0 ? s2 : recommendTableItemModel0.introduction;
        TableTypeModel tableTypeModel1 = (v1 & 16) == 0 ? tableTypeModel0 : recommendTableItemModel0.tableType;
        return (v1 & 0x20) == 0 ? recommendTableItemModel0.copy(v2, s3, s4, s5, tableTypeModel1, list0) : recommendTableItemModel0.copy(v2, s3, s4, s5, tableTypeModel1, recommendTableItemModel0.posts);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RecommendTableItemModel)) {
            return false;
        }
        if(this.tableId != ((RecommendTableItemModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((RecommendTableItemModel)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((RecommendTableItemModel)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((RecommendTableItemModel)object0).introduction)) {
            return false;
        }
        return this.tableType == ((RecommendTableItemModel)object0).tableType ? A.areEqual(this.posts, ((RecommendTableItemModel)object0).posts) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getName() {
        return this.name;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final List getShuffledPosts() {
        return (List)this.shuffledPosts$delegate.getValue();
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeModel getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return this.posts.hashCode() + (this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.introduction)) * 0x1F;
    }

    private static final List shuffledPosts_delegate$lambda$0(RecommendTableItemModel recommendTableItemModel0) {
        return f0.shuffled(recommendTableItemModel0.posts);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("RecommendTableItemModel(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", introduction=", this.introduction);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", posts=");
        stringBuilder0.append(this.posts);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

