package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.extension.Y;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.c;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.v5.presentation.base.n;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Create;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Modify;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Reply;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public final class y implements p {
    public final OtableCommentWriterViewDelegator a;

    public y(OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0) {
        super();
        this.a = otableCommentWriterViewDelegator0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.p
    public void clickGallery() {
        OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0 = this.a;
        int v = otableCommentWriterViewDelegator0.getCommentWriter().getAttachImageCount();
        if(5 - v <= 0) {
            x0.showToast(otableCommentWriterViewDelegator0.getFragment().requireContext(), otableCommentWriterViewDelegator0.getFragment().getString(Z0.CommentWriter_picker_limit_image_count_custom_alert, new Object[]{5}));
            return;
        }
        w w0 = OtableCommentWriterViewDelegator.access$getPickPhotoProcessor(otableCommentWriterViewDelegator0);
        i i0 = new i(27);
        w.startPickPhoto$default(w0, 5 - v, 5, KeditorServiceDomain.TABLE, true, 0.0f, i0, 16, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.p
    public void clickStatusBar(CommentRequest commentRequest0) {
        A.checkNotNullParameter(commentRequest0, "commentRequest");
        this.a.getListener().onClickCommentStatusBar(commentRequest0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.p
    public void clickSubmit(CommentRequest commentRequest0) {
        A.checkNotNullParameter(commentRequest0, "request");
        if(z.isEmpty(T.trim(commentRequest0.getContent()).toString()) && commentRequest0.getAttachObjects().isEmpty()) {
            Y.toast(Z0.comment_empty_content);
            return;
        }
        OtableCommentWriterViewDelegator otableCommentWriterViewDelegator0 = this.a;
        otableCommentWriterViewDelegator0.getCommentWriter().setSubmitProgress(true);
        if(commentRequest0 instanceof Create || commentRequest0 instanceof Reply) {
            otableCommentWriterViewDelegator0.getViewModel().create(commentRequest0);
        }
        else {
            if(!(commentRequest0 instanceof Modify)) {
                throw new NoWhenBranchMatchedException();
            }
            otableCommentWriterViewDelegator0.getViewModel().modify(((Modify)commentRequest0).getOriginCommentId(), commentRequest0);
        }
        CafeNewBaseFragment cafeNewBaseFragment0 = otableCommentWriterViewDelegator0.getFragment();
        n n0 = cafeNewBaseFragment0 instanceof n ? ((n)cafeNewBaseFragment0) : null;
        if(n0 != null) {
            c c0 = new c(null, null, null, null, null, null, null, null, null, String.valueOf(otableCommentWriterViewDelegator0.getViewModel().getTableId()), otableCommentWriterViewDelegator0.getViewModel().getPostId(), null, null, null, null, commentRequest0.getContent(), null, null, null, null, null, null, null, null, null, null, null, 0x7FF79FF, null);
            n0.clickUserAction(Page.comment_write, Layer.comment_write_btn, c0);
        }
    }
}

