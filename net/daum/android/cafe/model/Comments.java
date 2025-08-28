package net.daum.android.cafe.model;

import B.e;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010 \u001A\u00020\u001AJ\u0006\u0010!\u001A\u00020\u001AJ\b\u0010\"\u001A\u00020\u0006H\u0016R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001A\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001A\u00020\u000B8\u0006@\u0006X\u0087\u000E¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R \u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00100\u000FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001A\u00020\u000B8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001A\u00020\u000BX\u0086D¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082D¢\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001AX\u0082D¢\u0006\u0002\n\u0000R\u0013\u0010\u001C\u001A\u0004\u0018\u00010\u001D8F¢\u0006\u0006\u001A\u0004\b\u001E\u0010\u001F¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/model/Comments;", "Lnet/daum/android/cafe/model/BasicInfoRequestResult;", "Ljava/io/Serializable;", "<init>", "()V", "firstCmtdepth", "", "getFirstCmtdepth", "()Ljava/lang/String;", "lastCmtdepth", "totalSize", "", "article", "Lnet/daum/android/cafe/model/Article;", "comment", "", "Lnet/daum/android/cafe/model/Comment;", "getComment", "()Ljava/util/List;", "setComment", "(Ljava/util/List;)V", "insertedSeq", "targetCmtdataId", "getTargetCmtdataId", "()I", "hasPrev", "", "hasNext", "firstCmtDepthLong", "", "getFirstCmtDepthLong", "()Ljava/lang/Long;", "hasFirstComment", "hasLastComment", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Comments extends BasicInfoRequestResult implements Serializable {
    public static final int $stable = 8;
    public final Article article;
    private List comment;
    private final String firstCmtdepth;
    private final boolean hasNext;
    private final boolean hasPrev;
    public final int insertedSeq;
    private final String lastCmtdepth;
    private final int targetCmtdataId;
    public int totalSize;

    public Comments() {
        super();
        this.article = new Article();
        this.comment = h0.emptyList();
        this.hasPrev = true;
        this.hasNext = true;
    }

    public final List getComment() {
        return this.comment;
    }

    public final Long getFirstCmtDepthLong() {
        return this.firstCmtdepth == null ? null : Long.parseLong(this.firstCmtdepth);
    }

    public final String getFirstCmtdepth() {
        return this.firstCmtdepth;
    }

    public final int getTargetCmtdataId() {
        return this.targetCmtdataId;
    }

    public final boolean hasFirstComment() {
        return !this.hasPrev;
    }

    public final boolean hasLastComment() {
        return !this.hasNext;
    }

    public final void setComment(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.comment = list0;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        int v = this.totalSize;
        List list0 = this.comment;
        StringBuilder stringBuilder0 = a.w("Comments{firstCmtdepth=\'", this.firstCmtdepth, "\', lastCmtdepth=\'", this.lastCmtdepth, "\', totalSize=");
        stringBuilder0.append(v);
        stringBuilder0.append(", article=");
        stringBuilder0.append(this.article);
        stringBuilder0.append(", comment=");
        stringBuilder0.append(list0);
        stringBuilder0.append(", insertedSeq=");
        stringBuilder0.append(this.insertedSeq);
        stringBuilder0.append(", targetCmtdataId=");
        return e.l(this.targetCmtdataId, "}", stringBuilder0);
    }
}

