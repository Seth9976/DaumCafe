package net.daum.android.cafe.external.tiara;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.data.WriteType;

public final class g {
    public g(s s0) {
        super();
    }

    public final Page getWritePageType(WriteType writeType0) {
        A.checkNotNullParameter(writeType0, "type");
        if(writeType0 == WriteType.Modify) {
            return Page.modify_page;
        }
        return writeType0 == WriteType.Reply ? Page.reply_page : Page.write_page;
    }
}

