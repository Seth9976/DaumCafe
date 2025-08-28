package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J;\u0010\u0017\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u00052\b\b\u0002\u0010\b\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001A\u00020\u00192\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000ER\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000ER\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000E¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/BestCommentSummaryModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "tableId", "", "postId", "", "commentId", "contentSummary", "writerNickname", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getCommentId", "getContentSummary", "getWriterNickname", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BestCommentSummaryModel implements a {
    public static final int $stable;
    private final String commentId;
    private final String contentSummary;
    private final String postId;
    private final long tableId;
    private final String writerNickname;

    public BestCommentSummaryModel(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(s2, "contentSummary");
        A.checkNotNullParameter(s3, "writerNickname");
        super();
        this.tableId = v;
        this.postId = s;
        this.commentId = s1;
        this.contentSummary = s2;
        this.writerNickname = s3;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.commentId;
    }

    public final String component4() {
        return this.contentSummary;
    }

    public final String component5() {
        return this.writerNickname;
    }

    public final BestCommentSummaryModel copy(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(s2, "contentSummary");
        A.checkNotNullParameter(s3, "writerNickname");
        return new BestCommentSummaryModel(v, s, s1, s2, s3);
    }

    public static BestCommentSummaryModel copy$default(BestCommentSummaryModel bestCommentSummaryModel0, long v, String s, String s1, String s2, String s3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = bestCommentSummaryModel0.tableId;
        }
        if((v1 & 2) != 0) {
            s = bestCommentSummaryModel0.postId;
        }
        if((v1 & 4) != 0) {
            s1 = bestCommentSummaryModel0.commentId;
        }
        if((v1 & 8) != 0) {
            s2 = bestCommentSummaryModel0.contentSummary;
        }
        if((v1 & 16) != 0) {
            s3 = bestCommentSummaryModel0.writerNickname;
        }
        return bestCommentSummaryModel0.copy(v, s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BestCommentSummaryModel)) {
            return false;
        }
        if(this.tableId != ((BestCommentSummaryModel)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((BestCommentSummaryModel)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((BestCommentSummaryModel)object0).commentId)) {
            return false;
        }
        return A.areEqual(this.contentSummary, ((BestCommentSummaryModel)object0).contentSummary) ? A.areEqual(this.writerNickname, ((BestCommentSummaryModel)object0).writerNickname) : false;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getContentSummary() {
        return this.contentSummary;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getWriterNickname() {
        return this.writerNickname;
    }

    @Override
    public int hashCode() {
        return this.writerNickname.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.commentId), 0x1F, this.contentSummary);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("BestCommentSummaryModel(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", commentId=", this.commentId, ", contentSummary=", this.contentSummary);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", writerNickname=", this.writerNickname, ")");
    }
}

