package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.TableExploreNewPostItemModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001B2\u00020\u0001:\u0001\u001BB\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J1\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J\t\u0010\u001A\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\rR\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\r¨\u0006\u001C"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem;", "", "tableId", "", "postId", "", "title", "writerNickname", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getWriterNickname", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableExploreNewPostItem {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/TableExploreNewPostItemModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtableExploreNewPostItem;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((TableExploreNewPostItemModel)a0));
        }

        public OtableExploreNewPostItem from(TableExploreNewPostItemModel tableExploreNewPostItemModel0) {
            A.checkNotNullParameter(tableExploreNewPostItemModel0, "model");
            return new OtableExploreNewPostItem(tableExploreNewPostItemModel0.getTableId(), tableExploreNewPostItemModel0.getPostId(), tableExploreNewPostItemModel0.getTitle(), tableExploreNewPostItemModel0.getWriterNickname());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String postId;
    private final long tableId;
    private final String title;
    private final String writerNickname;

    static {
        OtableExploreNewPostItem.Companion = new Companion(null);
    }

    public OtableExploreNewPostItem(long v, String s, String s1, String s2) {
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

    public final OtableExploreNewPostItem copy(long v, String s, String s1, String s2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerNickname");
        return new OtableExploreNewPostItem(v, s, s1, s2);
    }

    public static OtableExploreNewPostItem copy$default(OtableExploreNewPostItem otableExploreNewPostItem0, long v, String s, String s1, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableExploreNewPostItem0.tableId;
        }
        if((v1 & 2) != 0) {
            s = otableExploreNewPostItem0.postId;
        }
        if((v1 & 4) != 0) {
            s1 = otableExploreNewPostItem0.title;
        }
        if((v1 & 8) != 0) {
            s2 = otableExploreNewPostItem0.writerNickname;
        }
        return otableExploreNewPostItem0.copy(v, s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableExploreNewPostItem)) {
            return false;
        }
        if(this.tableId != ((OtableExploreNewPostItem)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((OtableExploreNewPostItem)object0).postId)) {
            return false;
        }
        return A.areEqual(this.title, ((OtableExploreNewPostItem)object0).title) ? A.areEqual(this.writerNickname, ((OtableExploreNewPostItem)object0).writerNickname) : false;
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

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableExploreNewPostItem(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", title=", this.title, ", writerNickname=", this.writerNickname);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

