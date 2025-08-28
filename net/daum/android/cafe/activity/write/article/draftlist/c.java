package net.daum.android.cafe.activity.write.article.draftlist;

import A9.b;
import F0.e;
import Ib.M2;
import U7.l;
import U7.p;
import android.text.Spanned;
import androidx.recyclerview.widget.z1;
import java.util.Date;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.data.dto.DraftEntry;
import net.daum.android.cafe.util.K;

public final class c extends z1 {
    public static final int $stable = 8;
    public final M2 b;
    public final p c;

    public c(M2 m20, p p0) {
        A.checkNotNullParameter(m20, "binding");
        A.checkNotNullParameter(p0, "updateSelectedIds");
        super(m20.getRoot());
        this.b = m20;
        this.c = p0;
    }

    public final void bind(DraftEntry draftEntry0, l l0) {
        A.checkNotNullParameter(draftEntry0, "item");
        A.checkNotNullParameter(l0, "isSelected");
        int v = draftEntry0.getTitle().length();
        M2 m20 = this.b;
        if(v == 0) {
            m20.subject.setText(Z0.DraftListActivity_empty_title);
        }
        else {
            Spanned spanned0 = e.fromHtml(draftEntry0.getTitle(), 0);
            m20.subject.setText(spanned0);
        }
        Date date0 = K.parse(draftEntry0.getRegdt());
        String s = K.defaultMobileDate(date0);
        String s1 = K.defaultMobileTime(date0);
        m20.date.setText(s + " " + s1);
        boolean z = ((Boolean)l0.invoke(draftEntry0)).booleanValue();
        m20.checkBox.setChecked(z);
        m20.getRoot().setOnClickListener(new b(m20, 7, this, draftEntry0));
    }
}

