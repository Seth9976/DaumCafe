package Dc;

import kotlinx.coroutines.flow.h;

public interface a {
    h deleteComment(String arg1, String arg2, String arg3, String arg4);

    h getFirstComments(String arg1, String arg2, String arg3);

    h getImageComments(String arg1, String arg2, String arg3);

    h getIsInterestedArticle(String arg1, String arg2, String arg3);

    h getLastComments(String arg1, String arg2, String arg3);

    h getMemoComments(String arg1, String arg2, String arg3);

    h getNextComments(String arg1, String arg2, String arg3, String arg4);

    h getPreviousComments(String arg1, String arg2, String arg3, String arg4);

    h getTargetClosestComments(String arg1, String arg2, String arg3, int arg4);

    h getTargetExactComments(String arg1, String arg2, String arg3, int arg4);

    h setIsInterestedArticle(String arg1, String arg2, String arg3, boolean arg4);

    h spamComment(String arg1, String arg2, String arg3, String arg4);
}

