package net.daum.android.cafe.activity.search.result.comment.adapter;

import Ib.a2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.extension.ViewKt;

public final class g {
    public g(s s0) {
        super();
    }

    public static h a(ViewGroup viewGroup0, SearchCommentResultViewHolder.TableCommentVH.Type searchCommentResultViewHolder$TableCommentVH$Type0) {
        a2 a20 = a2.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(a20, "inflate(...)");
        a20.emoticonView.setChildOfRecyclerView(true);
        if(!searchCommentResultViewHolder$TableCommentVH$Type0.isIntegrated()) {
            ViewKt.setGone(a20.tvDot);
            ViewKt.setGone(a20.tvTableName);
        }
        return new h(a20);
    }

    public final h createForIntegrated(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return g.a(viewGroup0, SearchCommentResultViewHolder.TableCommentVH.Type.Integrated);
    }

    public final h createForOtable(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        return g.a(viewGroup0, SearchCommentResultViewHolder.TableCommentVH.Type.Otable);
    }
}

