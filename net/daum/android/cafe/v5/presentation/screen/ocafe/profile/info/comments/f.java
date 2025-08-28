package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import java.time.OffsetDateTime;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CommentWithRepresentationAttachModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.CommentType;

public final class f implements a {
    public f(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((CommentWithRepresentationAttachModel)a0));
    }

    public g from(CommentWithRepresentationAttachModel commentWithRepresentationAttachModel0) {
        A.checkNotNullParameter(commentWithRepresentationAttachModel0, "model");
        String s = commentWithRepresentationAttachModel0.getCommentId();
        long v = commentWithRepresentationAttachModel0.getTableId();
        String s1 = commentWithRepresentationAttachModel0.getPostId();
        String s2 = commentWithRepresentationAttachModel0.getContent();
        int v1 = commentWithRepresentationAttachModel0.getRecommendCount();
        OffsetDateTime offsetDateTime0 = commentWithRepresentationAttachModel0.getCreatedAt();
        OffsetDateTime offsetDateTime1 = commentWithRepresentationAttachModel0.getUpdatedAt();
        boolean z = commentWithRepresentationAttachModel0.isNew();
        CommentType commentType0 = CommentType.Companion.from(commentWithRepresentationAttachModel0.getCommentType());
        String s3 = commentWithRepresentationAttachModel0.getReplyTo();
        String s4 = commentWithRepresentationAttachModel0.getRootCommentId();
        CommentStatus commentStatus0 = CommentStatus.Companion.from(commentWithRepresentationAttachModel0.getStatus());
        return commentWithRepresentationAttachModel0.getThumbnail() == null ? new g(s, v, s1, s2, v1, offsetDateTime0, offsetDateTime1, z, commentType0, s3, s4, commentStatus0, null) : new g(s, v, s1, s2, v1, offsetDateTime0, offsetDateTime1, z, commentType0, s3, s4, commentStatus0, i.Companion.from(commentWithRepresentationAttachModel0.getThumbnail()));
    }
}

