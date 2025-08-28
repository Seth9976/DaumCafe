package net.daum.android.cafe.v5.domain.model;

import B.e;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000F\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000F\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0012\u001A\u00020\bHÆ\u0003J3\u0010\u0013\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\bHÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001R\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/WebViewCommentsModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "bestComments", "", "Lnet/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel;", "comments", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "commentsTotalCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getBestComments", "()Ljava/util/List;", "getComments", "getCommentsTotalCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WebViewCommentsModel implements a {
    public static final int $stable = 8;
    private final List bestComments;
    private final List comments;
    private final int commentsTotalCount;

    public WebViewCommentsModel(List list0, List list1, int v) {
        A.checkNotNullParameter(list0, "bestComments");
        A.checkNotNullParameter(list1, "comments");
        super();
        this.bestComments = list0;
        this.comments = list1;
        this.commentsTotalCount = v;
    }

    public final List component1() {
        return this.bestComments;
    }

    public final List component2() {
        return this.comments;
    }

    public final int component3() {
        return this.commentsTotalCount;
    }

    public final WebViewCommentsModel copy(List list0, List list1, int v) {
        A.checkNotNullParameter(list0, "bestComments");
        A.checkNotNullParameter(list1, "comments");
        return new WebViewCommentsModel(list0, list1, v);
    }

    public static WebViewCommentsModel copy$default(WebViewCommentsModel webViewCommentsModel0, List list0, List list1, int v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            list0 = webViewCommentsModel0.bestComments;
        }
        if((v1 & 2) != 0) {
            list1 = webViewCommentsModel0.comments;
        }
        if((v1 & 4) != 0) {
            v = webViewCommentsModel0.commentsTotalCount;
        }
        return webViewCommentsModel0.copy(list0, list1, v);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WebViewCommentsModel)) {
            return false;
        }
        if(!A.areEqual(this.bestComments, ((WebViewCommentsModel)object0).bestComments)) {
            return false;
        }
        return A.areEqual(this.comments, ((WebViewCommentsModel)object0).comments) ? this.commentsTotalCount == ((WebViewCommentsModel)object0).commentsTotalCount : false;
    }

    public final List getBestComments() {
        return this.bestComments;
    }

    public final List getComments() {
        return this.comments;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    @Override
    public int hashCode() {
        return this.commentsTotalCount + j0.i(this.comments, this.bestComments.hashCode() * 0x1F, 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WebViewCommentsModel(bestComments=");
        stringBuilder0.append(this.bestComments);
        stringBuilder0.append(", comments=");
        stringBuilder0.append(this.comments);
        stringBuilder0.append(", commentsTotalCount=");
        return e.l(this.commentsTotalCount, ")", stringBuilder0);
    }
}

