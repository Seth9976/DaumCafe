package Hb;

import kotlin.Metadata;
import net.daum.android.cafe.model.block.AddBlockRequestFromArticle;
import net.daum.android.cafe.model.block.AddBlockRequestFromComment;
import re.a;
import re.b;
import re.f;
import re.o;
import re.t;
import v7.N;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u0018\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\t\u001A\u00020\nH\'J\u0018\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\t\u001A\u00020\fH\'J\"\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u00062\b\b\u0001\u0010\u000F\u001A\u00020\u0006H\'¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/dao/BlockMemberApi;", "", "get", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/block/BlockResult;", "grpid", "", "addFromArticle", "Lnet/daum/android/cafe/model/block/AddBlockResult;", "request", "Lnet/daum/android/cafe/model/block/AddBlockRequestFromArticle;", "addFromComment", "Lnet/daum/android/cafe/model/block/AddBlockRequestFromComment;", "remove", "Lnet/daum/android/cafe/model/RequestResult;", "blockId", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface d {
    @o("v1/block-member/article")
    N addFromArticle(@a AddBlockRequestFromArticle arg1);

    @o("v1/block-member/comment")
    N addFromComment(@a AddBlockRequestFromComment arg1);

    @f("v1/block-member")
    N get(@t("grpid") String arg1);

    @b("v1/block-member")
    N remove(@t("grpid") String arg1, @t("blockId") String arg2);
}

