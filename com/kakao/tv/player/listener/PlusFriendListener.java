package com.kakao.tv.player.listener;

import android.net.Uri;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\u00020\u00032\u0006\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0006\u001A\u00020\u0007H&J\u0010\u0010\b\u001A\u00020\u00032\u0006\u0010\t\u001A\u00020\nH&¨\u0006\u000B"}, d2 = {"Lcom/kakao/tv/player/listener/PlusFriendListener;", "Ljava/io/Serializable;", "addPlusFriend", "", "id", "", "uuid", "", "goPlusFriendHome", "uri", "Landroid/net/Uri;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public interface PlusFriendListener extends Serializable {
    boolean addPlusFriend(long arg1, String arg2);

    boolean goPlusFriendHome(Uri arg1);
}

