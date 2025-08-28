package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J1\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00182\b\u0010\u0019\u001A\u0004\u0018\u00010\u001AHÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0005HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000F¨\u0006\u001E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/TableExploreNewPostItemModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "title", "writerNickname", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "setTableId", "(J)V", "getPostId", "()Ljava/lang/String;", "getTitle", "getWriterNickname", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TableExploreNewPostItemModel implements a {
    public static final int $stable = 8;
    private final String postId;
    private long tableId;
    private final String title;
    private final String writerNickname;

    public TableExploreNewPostItemModel(long v, String s, String s1, String s2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerNickname");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.writerNickname = s2;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.writerNickname;
    }

    public final TableExploreNewPostItemModel copy(long v, String s, String s1, String s2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerNickname");
        return new TableExploreNewPostItemModel(v, s, s1, s2);
    }

    public static TableExploreNewPostItemModel copy$default(TableExploreNewPostItemModel tableExploreNewPostItemModel0, long v, String s, String s1, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableExploreNewPostItemModel0.tableId;
        }
        if((v1 & 2) != 0) {
            s = tableExploreNewPostItemModel0.postId;
        }
        if((v1 & 4) != 0) {
            s1 = tableExploreNewPostItemModel0.title;
        }
        if((v1 & 8) != 0) {
            s2 = tableExploreNewPostItemModel0.writerNickname;
        }
        return tableExploreNewPostItemModel0.copy(v, s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableExploreNewPostItemModel)) {
            return false;
        }
        if(this.tableId != ((TableExploreNewPostItemModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((TableExploreNewPostItemModel)object0).postId)) {
            return false;
        }
        return A.areEqual(this.title, ((TableExploreNewPostItemModel)object0).title) ? A.areEqual(this.writerNickname, ((TableExploreNewPostItemModel)object0).writerNickname) : false;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterNickname() {
        return this.writerNickname;
    }

    @Override
    public int hashCode() {
        return this.writerNickname.hashCode() + j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title);
    }

    public final void setTableId(long v) {
        this.tableId = v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("TableExploreNewPostItemModel(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", title=", this.title, ", writerNickname=", this.writerNickname);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

