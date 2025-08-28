package Dc;

import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.CommentsInTable;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.PostsInTable;

public interface i {
    h getOtableCommentSearchResult(CommentsInTable arg1);

    h getOtablePostSearchResult(PostsInTable arg1);
}

