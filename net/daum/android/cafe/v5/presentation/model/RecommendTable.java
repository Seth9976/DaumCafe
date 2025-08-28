package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.RecommendTableItemModel;
import net.daum.android.cafe.v5.domain.model.RecommendTablePostModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\t\u0012\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0004\b\r\u0010\u000EJ\f\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BJ\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0005HÆ\u0003J\t\u0010\u001B\u001A\u00020\tHÆ\u0003J\u000F\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\f0\u000BHÂ\u0003JK\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\t2\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BHÆ\u0001J\u0013\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001A\u00020\"HÖ\u0001J\t\u0010#\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/RecommendTable;", "", "tableId", "", "name", "", "description", "introduction", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "posts", "", "Lnet/daum/android/cafe/v5/presentation/model/RecommendTablePost;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/presentation/model/TableType;Ljava/util/List;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getIntroduction", "getTableType", "()Lnet/daum/android/cafe/v5/presentation/model/TableType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RecommendTable {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/RecommendTable$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/RecommendTableItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/RecommendTable;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((RecommendTableItemModel)a0));
        }

        public RecommendTable from(RecommendTableItemModel recommendTableItemModel0) {
            A.checkNotNullParameter(recommendTableItemModel0, "model");
            long v = recommendTableItemModel0.getTableId();
            String s = recommendTableItemModel0.getName();
            String s1 = recommendTableItemModel0.getDescription();
            String s2 = recommendTableItemModel0.getIntroduction();
            TableType tableType0 = TableType.Companion.from(recommendTableItemModel0.getTableType());
            Iterable iterable0 = recommendTableItemModel0.getShuffledPosts();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                RecommendTablePost recommendTablePost0 = RecommendTablePost.Companion.from(((RecommendTablePostModel)object0));
                recommendTablePost0.setTableName(recommendTableItemModel0.getName());
                arrayList0.add(recommendTablePost0);
            }
            return new RecommendTable(v, s, s1, s2, tableType0, arrayList0);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String description;
    private final String introduction;
    private final String name;
    private final List posts;
    private final long tableId;
    private final TableType tableType;

    static {
        RecommendTable.Companion = new Companion(null);
        RecommendTable.$stable = 8;
    }

    public RecommendTable(long v, String s, String s1, String s2, TableType tableType0, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(list0, "posts");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.introduction = s2;
        this.tableType = tableType0;
        this.posts = list0;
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

    public final TableType component5() {
        return this.tableType;
    }

    private final List component6() {
        return this.posts;
    }

    public final RecommendTable copy(long v, String s, String s1, String s2, TableType tableType0, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(tableType0, "tableType");
        A.checkNotNullParameter(list0, "posts");
        return new RecommendTable(v, s, s1, s2, tableType0, list0);
    }

    public static RecommendTable copy$default(RecommendTable recommendTable0, long v, String s, String s1, String s2, TableType tableType0, List list0, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : recommendTable0.tableId;
        String s3 = (v1 & 2) == 0 ? s : recommendTable0.name;
        String s4 = (v1 & 4) == 0 ? s1 : recommendTable0.description;
        String s5 = (v1 & 8) == 0 ? s2 : recommendTable0.introduction;
        TableType tableType1 = (v1 & 16) == 0 ? tableType0 : recommendTable0.tableType;
        return (v1 & 0x20) == 0 ? recommendTable0.copy(v2, s3, s4, s5, tableType1, list0) : recommendTable0.copy(v2, s3, s4, s5, tableType1, recommendTable0.posts);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof RecommendTable)) {
            return false;
        }
        if(this.tableId != ((RecommendTable)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((RecommendTable)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((RecommendTable)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((RecommendTable)object0).introduction)) {
            return false;
        }
        return this.tableType == ((RecommendTable)object0).tableType ? A.areEqual(this.posts, ((RecommendTable)object0).posts) : false;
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

    public final long getTableId() {
        return this.tableId;
    }

    public final TableType getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        return this.posts.hashCode() + (this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.introduction)) * 0x1F;
    }

    public final List posts() {
        return s0.take(this.posts, 3);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("RecommendTable(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", introduction=", this.introduction);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", posts=");
        stringBuilder0.append(this.posts);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

