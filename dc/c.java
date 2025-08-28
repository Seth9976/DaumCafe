package Dc;

import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public interface c {
    h getLatestCommentId(ReadUnreadCheckable arg1);

    h getPostLastCommentId(ReadUnreadCheckable arg1);

    h isReadPost(ReadUnreadCheckable arg1);

    Object updateCommentRead(ReadUnreadCheckable arg1, String arg2, d arg3);

    Object updatePostAndCommentRead(ReadUnreadCheckable arg1, String arg2, d arg3);

    Object updatePostRead(ReadUnreadCheckable arg1, d arg2);
}

