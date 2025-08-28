package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import kotlin.L;
import net.daum.android.cafe.v5.data.model.OtablePostCommentDTO;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.presentation.base.b;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;

public final class d0 implements a {
    public final int b;
    public final OtablePostJavascriptInterface c;
    public final String d;

    public d0(OtablePostJavascriptInterface otablePostJavascriptInterface0, String s, int v) {
        this.b = v;
        this.c = otablePostJavascriptInterface0;
        this.d = s;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        switch(this.b) {
            case 0: {
                ((P)this.c.b).openSearchByShot(this.d);
                return L.INSTANCE;
            }
            case 1: {
                ((P)this.c.b).openComment(this.d);
                return L.INSTANCE;
            }
            case 2: {
                ((P)this.c.b).openCommentList(this.d);
                return L.INSTANCE;
            }
            case 3: {
                ((P)this.c.b).showReplyComment(this.d);
                return L.INSTANCE;
            }
            case 4: {
                ((P)this.c.b).downloadAttach(this.d);
                return L.INSTANCE;
            }
            case 5: {
                this.c.c.getSerializersModule();
                OtablePostCommentModel otablePostCommentModel0 = ((OtablePostCommentDTO)this.c.c.decodeFromString(OtablePostCommentDTO.Companion.serializer(), this.d)).toModel();
                OtablePostComment otablePostComment0 = (OtablePostComment)b.from$default(OtablePostComment.Companion, otablePostCommentModel0, null, 2, null);
                ((P)this.c.b).showCommentMenu(otablePostComment0);
                return L.INSTANCE;
            }
            case 6: {
                ((P)this.c.b).openProfile(this.d);
                return L.INSTANCE;
            }
            case 7: {
                ((P)this.c.b).openAdBanner(this.d);
                return L.INSTANCE;
            }
            default: {
                ((P)this.c.b).unblock(this.d);
                return L.INSTANCE;
            }
        }
    }
}

