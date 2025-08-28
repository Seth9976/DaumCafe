package net.daum.android.cafe.activity.write.article.draftlist;

import F0.e;
import Ib.L2;
import U7.l;
import android.text.Spanned;
import androidx.recyclerview.widget.z1;
import java.util.Date;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;
import net.daum.android.cafe.util.K;

public final class j extends z1 {
    public static final int $stable = 8;
    public final L2 b;
    public final l c;

    public j(L2 l20, l l0) {
        A.checkNotNullParameter(l20, "binding");
        A.checkNotNullParameter(l0, "loadCdm");
        super(l20.getRoot());
        this.b = l20;
        this.c = l0;
    }

    public final void bind(DraftEntry draftEntry0) {
        A.checkNotNullParameter(draftEntry0, "item");
        int v = draftEntry0.getTitle().length();
        L2 l20 = this.b;
        if(v == 0) {
            l20.subject.setText(Z0.DraftListActivity_empty_title);
        }
        else {
            Spanned spanned0 = e.fromHtml(draftEntry0.getTitle(), 0);
            l20.subject.setText(spanned0);
        }
        Date date0 = K.parse(draftEntry0.getRegdt());
        String s = K.defaultMobileDate(date0);
        String s1 = K.defaultMobileTime(date0);
        l20.date.setText(s + " " + s1);
        String s2 = K.formatDraftList(date0);
        String s3 = this.itemView.getContext().getString(Z0.DraftListActivity_item_content_description, new Object[]{l20.subject.getText().toString(), s2});
        this.itemView.setContentDescription(s3);
        net.daum.android.cafe.activity.search.suggest.j j0 = new net.daum.android.cafe.activity.search.suggest.j(1, this, draftEntry0);
        this.itemView.setOnClickListener(j0);
    }

    public final l getLoadCdm() {
        return this.c;
    }
}

