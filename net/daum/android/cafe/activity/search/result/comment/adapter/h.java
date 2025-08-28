package net.daum.android.cafe.activity.search.result.comment.adapter;

import Ib.a2;
import Pb.d;
import Qb.m;
import Qb.z;
import U7.l;
import android.text.Spanned;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.emoticon.model.EmoticonViewParam;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.presentation.model.OcafeImageKt;

public final class h extends i {
    public static final int $stable;
    public static final g Companion;
    public final a2 b;

    static {
        h.Companion = new g(null);
        h.$stable = 8;
    }

    public h(a2 a20) {
        A.checkNotNullParameter(a20, "binding");
        ConstraintLayout constraintLayout0 = a20.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        super(constraintLayout0, null);
        this.b = a20;
    }

    public final void bind(y y0, l l0) {
        A.checkNotNullParameter(y0, "comment");
        A.checkNotNullParameter(l0, "onClickComment");
        a2 a20 = this.b;
        Spanned spanned0 = U.rawContentToHtml(y0.getContent());
        a20.tvComment.setText(spanned0);
        a20.tvArticleTitle.setText(y0.getTitle());
        String s = K.formatTimeline(a20.getRoot().getContext(), Tb.l.toDate(y0.getUpdatedAt()));
        a20.tvDate.setText(s);
        ViewKt.setVisibleOrGone(a20.ivBadgeNew, y0.isNew());
        a20.tvTableName.setText(y0.getTableName());
        if(OcafeImageKt.isNotEmpty(y0.getImage())) {
            ViewKt.setVisible(a20.flRepresentImage);
            ViewKt.setGone(a20.emoticonView);
            ViewKt.setVisible(a20.ivThumbnail);
            A.checkNotNullExpressionValue(a20.ivThumbnail, "ivThumbnail");
            String s1 = y0.getImage().getSmall();
            z z0 = z.rounded$default(z.Companion.getArticleThumbnail(), 2.0f, 0, false, 6, null);
            m.loadBitmap$default(a20.ivThumbnail, s1, z0, null, null, 12, null);
        }
        else if(y0.getEmoticonUrl().length() > 0) {
            ViewKt.setVisible(a20.flRepresentImage);
            ViewKt.setVisible(a20.emoticonView);
            ViewKt.setGone(a20.ivThumbnail);
            a20.emoticonView.setImageResource(S0.emoticon_loading);
            EmoticonViewParam emoticonViewParam0 = d.urlToParam(y0.getEmoticonUrl());
            if(emoticonViewParam0 != null) {
                a20.emoticonView.loadEmoticon(emoticonViewParam0, null);
            }
        }
        else {
            ViewKt.setGone(a20.flRepresentImage);
        }
        ConstraintLayout constraintLayout0 = a20.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        ViewKt.onClick$default(constraintLayout0, 0L, 0, false, false, false, new f(l0, y0, 0), 0x1F, null);
    }

    public final a2 getBinding() {
        return this.b;
    }
}

