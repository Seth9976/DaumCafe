package ub;

import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.model.uploader.ReservedVideoRequest;
import okhttp3.B0;
import okhttp3.n0;
import re.a;
import re.f;
import re.l;
import re.o;
import re.q;
import re.s;
import re.t;
import re.y;
import v7.N;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J8\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\n\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\f2\n\b\u0001\u0010\r\u001A\u0004\u0018\u00010\f2\b\b\u0001\u0010\u000E\u001A\u00020\u000FH\'J\u0018\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00110\b2\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J,\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\b2\b\b\u0001\u0010\n\u001A\u00020\u00062\b\b\u0001\u0010\u000B\u001A\u00020\f2\b\b\u0001\u0010\u000E\u001A\u00020\u000FH\'J\u0018\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u00032\b\b\u0001\u0010\u0016\u001A\u00020\u0017H\'J\u0018\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u001A\u001A\u00020\u0006H\'¨\u0006\u001BÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/service/CafeKeFileUploadApi;", "", "getUploadUrlForCafe", "Lio/reactivex/Single;", "Lnet/daum/android/cafe/model/UploadUrlInfo;", "grpcode", "", "upload", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "targetUrl", "type", "Lokhttp3/RequestBody;", "autoOrient", "file", "Lokhttp3/MultipartBody$Part;", "getVideoUploadUrl", "Lnet/daum/android/cafe/v5/data/model/VideoUploadUrlInfoResultDTO;", "videoUpload", "Lokhttp3/ResponseBody;", "uploadComplete", "Lnet/daum/android/cafe/model/RequestResult;", "reservedVideoRequest", "Lnet/daum/android/cafe/model/uploader/ReservedVideoRequest;", "getMovieInfo", "Lnet/daum/android/cafe/model/uploader/MovieInfoRequestResult;", "vid", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface c {
    @f("v2/attach/get-movie-info")
    N getMovieInfo(@t("vid") String arg1);

    @f("v1/attach/get-upload-url")
    N getUploadUrlForCafe(@t("grpcode") String arg1);

    @f("v2/attach/{grpcode}/get-movie-uploader?count=1")
    h getVideoUploadUrl(@s("grpcode") String arg1);

    @l
    @o
    h upload(@y String arg1, @q("type") B0 arg2, @q("auto_orient") B0 arg3, @q n0 arg4);

    @o("v2/attach/upload-complete")
    N uploadComplete(@a ReservedVideoRequest arg1);

    @l
    @o
    h videoUpload(@y String arg1, @q("type") B0 arg2, @q n0 arg3);
}

