package net.daum.android.cafe.v5.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000E\u001A\u00020\u000FHÖ\u0001J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OcafeModifyCommentResponseModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "comment", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "<init>", "(Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;)V", "getComment", "()Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeModifyCommentResponseModel implements a {
    public static final int $stable = 8;
    private final OtablePostCommentModel comment;

    public OcafeModifyCommentResponseModel(OtablePostCommentModel otablePostCommentModel0) {
        A.checkNotNullParameter(otablePostCommentModel0, "comment");
        super();
        this.comment = otablePostCommentModel0;
    }

    public final OtablePostCommentModel component1() {
        return this.comment;
    }

    public final OcafeModifyCommentResponseModel copy(OtablePostCommentModel otablePostCommentModel0) {
        A.checkNotNullParameter(otablePostCommentModel0, "comment");
        return new OcafeModifyCommentResponseModel(otablePostCommentModel0);
    }

    public static OcafeModifyCommentResponseModel copy$default(OcafeModifyCommentResponseModel ocafeModifyCommentResponseModel0, OtablePostCommentModel otablePostCommentModel0, int v, Object object0) {
        if((v & 1) != 0) {
            otablePostCommentModel0 = ocafeModifyCommentResponseModel0.comment;
        }
        return ocafeModifyCommentResponseModel0.copy(otablePostCommentModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafeModifyCommentResponseModel ? A.areEqual(this.comment, ((OcafeModifyCommentResponseModel)object0).comment) : false;
    }

    public final OtablePostCommentModel getComment() {
        return this.comment;
    }

    @Override
    public int hashCode() {
        return this.comment.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeModifyCommentResponseModel(comment=" + this.comment + ")";
    }
}

