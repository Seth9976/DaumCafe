package Dc;

import kotlinx.coroutines.flow.h;
import okhttp3.B0;
import okhttp3.n0;

public interface d extends l, m {
    @Override  // Dc.m
    h getMovieInfo(String arg1);

    h getUploadUrlForCafeAttach(String arg1);

    h getUploadUrlForVideo(String arg1);

    @Override  // Dc.m
    h requestVideoEncode(String arg1);

    @Override  // Dc.l
    h uploadFile(String arg1, B0 arg2, B0 arg3, n0 arg4);

    @Override  // Dc.m
    h uploadVideo(String arg1, B0 arg2, n0 arg3);
}

