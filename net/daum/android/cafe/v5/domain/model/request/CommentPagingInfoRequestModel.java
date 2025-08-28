package net.daum.android.cafe.v5.domain.model.request;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.b;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000B\u0010\b\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/CommentPagingInfoRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "lastCommentId", "", "<init>", "(Ljava/lang/String;)V", "getLastCommentId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CommentPagingInfoRequestModel implements b {
    public static final int $stable;
    private final String lastCommentId;

    public CommentPagingInfoRequestModel() {
        this(null, 1, null);
    }

    public CommentPagingInfoRequestModel(String s) {
        super();
        this.lastCommentId = s;
    }

    public CommentPagingInfoRequestModel(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = null;
        }
        this(s);
    }

    public final String component1() {
        return this.lastCommentId;
    }

    public final CommentPagingInfoRequestModel copy(String s) {
        return new CommentPagingInfoRequestModel(s);
    }

    public static CommentPagingInfoRequestModel copy$default(CommentPagingInfoRequestModel commentPagingInfoRequestModel0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = commentPagingInfoRequestModel0.lastCommentId;
        }
        return commentPagingInfoRequestModel0.copy(s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof CommentPagingInfoRequestModel ? A.areEqual(this.lastCommentId, ((CommentPagingInfoRequestModel)object0).lastCommentId) : false;
    }

    public final String getLastCommentId() {
        return this.lastCommentId;
    }

    @Override
    public int hashCode() {
        return this.lastCommentId == null ? 0 : this.lastCommentId.hashCode();
    }

    @Override
    public String toString() {
        return "CommentPagingInfoRequestModel(lastCommentId=" + this.lastCommentId + ")";
    }
}

