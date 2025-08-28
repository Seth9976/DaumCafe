package net.daum.android.cafe.activity.write.memo;

import android.os.Bundle;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.model.Article;

public final class h {
    public h(s s0) {
        super();
    }

    public final WriteFragment newInstance(String s, String s1, Article article0, WriteType writeType0) {
        WriteFragment writeFragment0 = new WriteFragment();
        Bundle bundle0 = new Bundle();
        bundle0.putString("GRPCODE", s);
        bundle0.putString("FLDID", s1);
        bundle0.putSerializable("ARTICLE", article0);
        bundle0.putSerializable("WRITE_TYPE", writeType0);
        writeFragment0.setArguments(bundle0);
        return writeFragment0;
    }
}

