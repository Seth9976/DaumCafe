package ia;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.favorite.FavoriteActionInfo.Cafe;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.model.chat.ChatInfo;

public final class c {
    public c(s s0) {
        super();
    }

    public static Intent a(Context context0, String s, int v) {
        Intent intent0 = new Intent(context0, LockScreenActivity.class);
        intent0.setFlags(v);
        intent0.putExtra("grp_code", s);
        intent0.putExtra("rest_member", true);
        return intent0;
    }

    public final Intent getLockScreenIntent(Context context0) {
        Intent intent0 = new Intent(context0, LockScreenActivity.class);
        intent0.setFlags(0x10000);
        intent0.putExtra("referrer", "SETTING");
        return intent0;
    }

    public final Intent getLockScreenIntent(Context context0, String s, boolean z) {
        Intent intent0 = this.getLockScreenIntent(context0).putExtra(s, z);
        A.checkNotNullExpressionValue(intent0, "putExtra(...)");
        return intent0;
    }

    public final Intent getRestChatMemberIntent(Context context0, String s, int v, ChatInfo chatInfo0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        Intent intent0 = c.a(context0, s, v);
        intent0.putExtra("chat_info", chatInfo0);
        intent0.putExtra("referrer", "CHAT");
        return intent0;
    }

    public final Intent getRestIntentFavorite(Context context0, String s, int v, FavoriteActionInfo.Cafe favoriteActionInfo$Cafe0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        Intent intent0 = c.a(context0, s, v);
        intent0.putExtra("CAFE", favoriteActionInfo$Cafe0);
        intent0.putExtra("referrer", "FAVORITE");
        return intent0;
    }

    public final Intent getRestIntentNotiKeyword(Context context0, String s, int v) {
        Intent intent0 = c.a(context0, s, v);
        intent0.putExtra("referrer", "NOTIKEYWORD");
        return intent0;
    }

    public final Intent getRestMemberUnlockAndMoveCafeCommentsIntent(Context context0, String s, String s1, String s2, int v) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        Intent intent0 = c.a(context0, s, v);
        intent0.putExtra("referrer", "CAFE_COMMENTS");
        intent0.putExtra("grp_code", s);
        intent0.putExtra("fld_id", s1);
        intent0.putExtra("data_id", s2);
        return intent0;
    }

    public final Intent getRestMemberUnlockAndMoveCafeIntent(Context context0, String s, int v) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = c.a(context0, s, v);
        intent0.putExtra("referrer", "CAFE");
        return intent0;
    }

    public final Intent getRestMemberUnlockReturnCafeIntent(Context context0, Cafe cafe0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(cafe0, "cafe");
        String s = cafe0.getGrpcode();
        A.checkNotNullExpressionValue(s, "getGrpcode(...)");
        Intent intent0 = new Intent(context0, LockScreenActivity.class);
        intent0.putExtra("grp_code", s);
        intent0.putExtra("rest_member", true);
        intent0.putExtra("cafe_info", cafe0);
        intent0.putExtra("referrer", "CAFE_UNLOCK_ONLY");
        return intent0;
    }

    public final boolean isReleased() {
        return LockScreenActivity.access$isReleased$cp();
    }

    public final void setReleased(boolean z) {
        LockScreenActivity.access$setReleased$cp(z);
    }
}

