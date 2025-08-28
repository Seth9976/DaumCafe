package Dc;

import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.data.repository.N;
import okhttp3.B0;
import okhttp3.n0;

public interface k extends l, m {
    @Override  // Dc.m
    h getMovieInfo(String arg1);

    h getUploadUrlForTableAttach(long arg1);

    h getUploadUrlForTableProfile();

    h getUploadUrlForUserProfile();

    h getUploadUrlForVideo(int arg1);

    static h getUploadUrlForVideo$default(k k0, int v, int v1, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUploadUrlForVideo");
        }
        if((v1 & 1) != 0) {
            v = 1;
        }
        return ((N)k0).getUploadUrlForVideo(v);
    }

    @Override  // Dc.m
    h requestVideoEncode(String arg1);

    @Override  // Dc.l
    h uploadFile(String arg1, B0 arg2, B0 arg3, n0 arg4);

    @Override  // Dc.m
    h uploadVideo(String arg1, B0 arg2, n0 arg3);
}

