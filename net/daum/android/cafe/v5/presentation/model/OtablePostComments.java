package net.daum.android.cafe.v5.presentation.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentsModel;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.screen.otable.post.P0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B3\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\b\u0012\b\b\u0002\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostComments;", "", "postOptions", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;", "comments", "", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "hasMore", "", "commentsTotalCount", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;Ljava/util/List;ZI)V", "getPostOptions", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/PostOptions;", "getComments", "()Ljava/util/List;", "getHasMore", "()Z", "getCommentsTotalCount", "()I", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePostComments {
    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u00022\u0006\u0010\b\u001A\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OtablePostComments$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewForBlockedUser;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentsModel;", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComments;", "<init>", "()V", "from", "model", "blockedProfileChecker", "Lnet/daum/android/cafe/v5/domain/usecase/block/BlockedProfileChecker;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements b {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.b
        public Object from(a a0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            return this.from(((OtablePostCommentsModel)a0), b0);
        }

        public OtablePostComments from(OtablePostCommentsModel otablePostCommentsModel0, net.daum.android.cafe.v5.domain.usecase.block.b b0) {
            A.checkNotNullParameter(otablePostCommentsModel0, "model");
            A.checkNotNullParameter(b0, "blockedProfileChecker");
            P0 p00 = P0.Companion.from(otablePostCommentsModel0.getPostOptions());
            Iterable iterable0 = otablePostCommentsModel0.getComments();
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object0: iterable0) {
                arrayList0.add(OtablePostComment.Companion.from(((OtablePostCommentModel)object0), b0));
            }
            return new OtablePostComments(p00, arrayList0, otablePostCommentsModel0.getHasMore(), otablePostCommentsModel0.getCommentsTotalCount());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final List comments;
    private final int commentsTotalCount;
    private final boolean hasMore;
    private final P0 postOptions;

    static {
        OtablePostComments.Companion = new Companion(null);
        OtablePostComments.$stable = 8;
    }

    public OtablePostComments(P0 p00, List list0, boolean z, int v) {
        A.checkNotNullParameter(p00, "postOptions");
        A.checkNotNullParameter(list0, "comments");
        super();
        this.postOptions = p00;
        this.comments = list0;
        this.hasMore = z;
        this.commentsTotalCount = v;
    }

    public OtablePostComments(P0 p00, List list0, boolean z, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 4) != 0) {
            z = false;
        }
        if((v1 & 8) != 0) {
            v = 0;
        }
        this(p00, list0, z, v);
    }

    public final List getComments() {
        return this.comments;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final P0 getPostOptions() {
        return this.postOptions;
    }
}

