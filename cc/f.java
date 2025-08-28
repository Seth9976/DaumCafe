package Cc;

import kotlin.Metadata;
import kotlinx.coroutines.flow.h;
import okhttp3.B0;
import okhttp3.n0;
import re.l;
import re.o;
import re.q;
import re.s;
import re.t;
import re.y;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001A\u00020\u0006H\'J\u000E\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u000E\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003H\'J\u0018\u0010\t\u001A\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000B\u001A\u00020\fH\'J\u0018\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000E0\u00032\b\b\u0001\u0010\u000B\u001A\u00020\fH\'J\u0018\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0003\u0010\u0011\u001A\u00020\u0012H\'J8\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0015\u001A\u00020\f2\b\b\u0001\u0010\u0016\u001A\u00020\u00172\n\b\u0001\u0010\u0018\u001A\u0004\u0018\u00010\u00172\b\b\u0001\u0010\u0019\u001A\u00020\u001AH\'J,\u0010\u001B\u001A\b\u0012\u0004\u0012\u00020\u001C0\u00032\b\b\u0001\u0010\u0015\u001A\u00020\f2\b\b\u0001\u0010\u0016\u001A\u00020\u00172\b\b\u0001\u0010\u0019\u001A\u00020\u001AH\'¨\u0006\u001DÀ\u0006\u0003"}, d2 = {"Lnet/daum/android/cafe/v5/data/network/OcafeUploadApi;", "", "getUploadUrlForTableAttach", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/v5/data/model/OcafeUploadUrlInfoDTO;", "tableId", "", "getUploadUrlForTableProfile", "getUploadUrlForUserProfile", "requestVideoEncode", "Lnet/daum/android/cafe/v5/data/model/EmptyDTO;", "vid", "", "getMovieInfo", "Lnet/daum/android/cafe/v5/data/model/VideoInfoResultDTO;", "getVideoUploadUrls", "Lnet/daum/android/cafe/v5/data/model/VideoUploadUrlInfoResultDTO;", "count", "", "upload", "Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "targetUrl", "type", "Lokhttp3/RequestBody;", "autoOrient", "file", "Lokhttp3/MultipartBody$Part;", "uploadVideo", "Lokhttp3/ResponseBody;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public interface f {
    @re.f("sh/videos/{vid}")
    h getMovieInfo(@s("vid") String arg1);

    @re.f("sh/files/upload-urls/attachment")
    h getUploadUrlForTableAttach(@t("tableId") long arg1);

    @re.f("sh/files/upload-urls/table-image")
    h getUploadUrlForTableProfile();

    @re.f("sh/files/upload-urls/profile-image")
    h getUploadUrlForUserProfile();

    @re.f("sh/videos/upload-infos")
    h getVideoUploadUrls(@t("count") int arg1);

    static h getVideoUploadUrls$default(f f0, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVideoUploadUrls");
        }
        if((v1 & 1) != 0) {
            v = 1;
        }
        return f0.getVideoUploadUrls(v);
    }

    @o("sh/videos/{vid}/upload-complete")
    h requestVideoEncode(@s("vid") String arg1);

    @l
    @o
    h upload(@y String arg1, @q("type") B0 arg2, @q("auto_orient") B0 arg3, @q n0 arg4);

    @l
    @o
    h uploadVideo(@y String arg1, @q("type") B0 arg2, @q n0 arg3);
}

