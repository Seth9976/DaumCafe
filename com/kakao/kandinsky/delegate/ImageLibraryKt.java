package com.kakao.kandinsky.delegate;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001F\u0010\u0002\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001A\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/Z0;", "Lcom/kakao/kandinsky/delegate/ImageLibrary;", "LocalImageLibrary", "Landroidx/compose/runtime/Z0;", "getLocalImageLibrary", "()Landroidx/compose/runtime/Z0;", "delegate_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class ImageLibraryKt {
    private static final Z0 LocalImageLibrary;

    static {
        ImageLibraryKt.LocalImageLibrary = CompositionLocalKt.compositionLocalOf$default(null, ImageLibraryKt.LocalImageLibrary.1.INSTANCE, 1, null);
    }

    public static final Z0 getLocalImageLibrary() {
        return ImageLibraryKt.LocalImageLibrary;
    }
}

