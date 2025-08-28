package net.daum.android.cafe.activity.write.article.draftlist;

import F0.e;
import android.content.Intent;
import android.text.Spanned;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import l.w;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.write.article.data.dto.article.AddedFilesFromDraft;
import net.daum.android.cafe.extension.y;

public final class g {
    public g(s s0) {
        super();
    }

    public final String getCDM(Intent intent0) {
        A.checkNotNullParameter(intent0, "resultIntent");
        String s = intent0.getStringExtra(DraftListActivity.w);
        return s == null ? "" : s;
    }

    public final AddedFilesFromDraft getContent(Intent intent0) {
        A.checkNotNullParameter(intent0, "resultIntent");
        return (AddedFilesFromDraft)y.requireSerializableExtraCompat(intent0, DraftListActivity.x, AddedFilesFromDraft.class);
    }

    public final long getId(Intent intent0) {
        A.checkNotNullParameter(intent0, "resultIntent");
        return intent0.getLongExtra(DraftListActivity.u, 0L);
    }

    public final Spanned getTitle(Intent intent0) {
        A.checkNotNullParameter(intent0, "resultIntent");
        String s = intent0.getStringExtra(DraftListActivity.v);
        if(s == null) {
            s = "";
        }
        Spanned spanned0 = e.fromHtml(s, 0);
        A.checkNotNullExpressionValue(spanned0, "let(...)");
        return spanned0;
    }

    public final void startForResult(w w0, String s) {
        A.checkNotNullParameter(w0, "activity");
        A.checkNotNullParameter(s, "grpid");
        Intent intent0 = new Intent(w0, DraftListActivity.class);
        intent0.putExtra("GRPID", s);
        w0.startActivityForResult(intent0, RequestCode.WRITE_ACTIVITY_ARTICLE_TEMP_WRITE_ARTICLE_LIST.getCode());
    }
}

