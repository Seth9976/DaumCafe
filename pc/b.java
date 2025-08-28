package pc;

import net.daum.android.cafe.model.uploader.PublishRequest;
import okhttp3.B0;
import okhttp3.n0;
import re.a;
import re.f;
import re.l;
import re.o;
import re.q;
import re.t;
import re.y;
import retrofit2.h;
import v7.N;

public interface b {
    @o("v1/attach/publish/check")
    N check(@a PublishRequest arg1);

    @f("v1/attach/get-upload-url?type=apphome")
    N getUploadUrlForApphome();

    @f("v1/attach/get-upload-url")
    N getUploadUrlForCafe(@t("grpcode") String arg1);

    @f("v1/attach/get-upload-url?type=join")
    N getUploadUrlForCafeJoin(@t("grpcode") String arg1);

    @f("v1/attach/publish/recheck")
    h recheck(@t("grpcode") String arg1, @t("key") long arg2);

    @l
    @o
    N upload(@y String arg1, @q("type") B0 arg2, @q("auto_orient") B0 arg3, @q n0 arg4);
}

