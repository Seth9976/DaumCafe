package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.domain.model.OtablePostMoreCommentsModel;
import net.daum.android.cafe.v5.presentation.base.b;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u001D\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u000E"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostMoreComments;", "", "comments", "", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "hasMore", "", "<init>", "(Ljava/util/List;Z)V", "getComments", "()Ljava/util/List;", "getHasMore", "()Z", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostMoreComments {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostMoreComments$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostMoreCommentsModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostMoreComments;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((OtablePostMoreCommentsModel)a0), b0);
        }

        public OtablePostMoreComments from(OtablePostMoreCommentsModel otablePostMoreCommentsModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            A.checkNotNullParameter(otablePostMoreCommentsModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            Iterable iterable0 = otablePostMoreCommentsModel0.getComments();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(OtablePostComment.Companion.from(((OtablePostCommentModel)object0), b0));
            }
            return new OtablePostMoreComments(arrayList0, otablePostMoreCommentsModel0.getHasMore());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List comments;
    private final boolean hasMore;

    static {
        OtablePostMoreComments.Companion = new Companion(null);
        OtablePostMoreComments.$stable = 8;
    }

    public OtablePostMoreComments(List list0, boolean z) {
        A.checkNotNullParameter(list0, "comments");
        super();
        this.comments = list0;
        this.hasMore = z;
    }

    public final List getComments() {
        return this.comments;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }
}

