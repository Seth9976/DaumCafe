package net.daum.android.cafe.activity.write.article.setting;

import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import l.w;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.write.article.data.Setting;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.Member;

public final class d {
    public d(s s0) {
        super();
    }

    public final void startActivity(w w0, Board board0, Member member0, Setting setting0) {
        A.checkNotNullParameter(w0, "activity");
        A.checkNotNullParameter(board0, "board");
        A.checkNotNullParameter(member0, "member");
        A.checkNotNullParameter(setting0, "setting");
        Intent intent0 = new Intent(w0, SettingWriteActivity.class);
        intent0.putExtra("WRITE_ARTICLE_SETTING_BOARD", board0);
        intent0.putExtra("WRITE_ARTICLE_SETTING_MEMBER", member0);
        intent0.putExtra("WRITE_ARTICLE_SETTING_INFO", setting0);
        w0.startActivityForResult(intent0, RequestCode.SETTING_ACTIVITY_WRITE.getCode());
    }
}

