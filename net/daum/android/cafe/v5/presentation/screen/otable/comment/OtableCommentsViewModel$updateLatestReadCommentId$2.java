package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsViewModel.updateLatestReadCommentId.2 extends FunctionReferenceImpl implements l {
    public static final OtableCommentsViewModel.updateLatestReadCommentId.2 INSTANCE;

    static {
        OtableCommentsViewModel.updateLatestReadCommentId.2.INSTANCE = new OtableCommentsViewModel.updateLatestReadCommentId.2();
    }

    public OtableCommentsViewModel.updateLatestReadCommentId.2() {
        super(1, OtablePostComment.class, "isParentComment", "isParentComment()Z", 0);
    }

    public final Boolean invoke(OtablePostComment otablePostComment0) {
        A.checkNotNullParameter(otablePostComment0, "p0");
        return Boolean.valueOf(otablePostComment0.isParentComment());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((OtablePostComment)object0));
    }
}

