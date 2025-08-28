package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import U6.p;
import U7.a;
import kotlin.L;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;

public final class l implements a {
    public final int b;
    public final OtableCommentWriterView c;

    public l(OtableCommentWriterView otableCommentWriterView0, int v) {
        this.b = v;
        this.c = otableCommentWriterView0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        OtableCommentWriterView otableCommentWriterView0 = this.c;
        switch(this.b) {
            case 0: {
                j j0 = otableCommentWriterView0.createEmoticonListener();
                Object object0 = new p(otableCommentWriterView0.getFragment(), j0);
                ((p)object0).setLoginClickListener(j0);
                ((p)object0).setOnEmoticonListener(j0);
                return object0;
            }
            case 1: {
                net.daum.android.cafe.v5.presentation.screen.otable.comment.p p1 = otableCommentWriterView0.k;
                if(p1 != null) {
                    ((y)p1).clickStatusBar(otableCommentWriterView0.d());
                }
                return L.INSTANCE;
            }
            case 2: {
                if(otableCommentWriterView0.e()) {
                    return L.INSTANCE;
                }
                otableCommentWriterView0.hideKeyboard();
                net.daum.android.cafe.v5.presentation.screen.otable.comment.p p2 = otableCommentWriterView0.k;
                if(p2 != null) {
                    ((y)p2).clickGallery();
                }
                t.click$default(Section.table, Page.comment_write, Layer.img_add_btn_2, null, null, null, 56, null);
                return L.INSTANCE;
            }
            case 3: {
                if(otableCommentWriterView0.e()) {
                    return L.INSTANCE;
                }
                otableCommentWriterView0.i();
                return L.INSTANCE;
            }
            case 4: {
                return OtableCommentWriterView.a(otableCommentWriterView0);
            }
            default: {
                net.daum.android.cafe.v5.presentation.screen.otable.comment.p p0 = otableCommentWriterView0.k;
                if(p0 != null) {
                    ((y)p0).clickSubmit(otableCommentWriterView0.d());
                }
                t.click$default(Section.table, Page.comment_write, Layer.post_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
        }
    }
}

