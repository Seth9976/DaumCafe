package net.daum.android.cafe.activity.write.article.draftlist;

import A7.g;
import net.daum.android.cafe.activity.write.article.data.Draft;
import net.daum.android.cafe.activity.write.article.data.dto.LoadDraftResult;
import net.daum.android.cafe.activity.write.article.data.dto.article.AddedFilesFromDraft;

public final class k implements g {
    public final m b;
    public final long c;
    public final String d;

    public k(m m0, long v, String s) {
        super();
        this.b = m0;
        this.c = v;
        this.d = s;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        String s = ((LoadDraftResult)object0).getCdm();
        AddedFilesFromDraft addedFilesFromDraft0 = ((LoadDraftResult)object0).getAddedFiles();
        Draft draft0 = new Draft(this.c, this.d, s, addedFilesFromDraft0);
        this.b.h.setValue(draft0);
    }
}

