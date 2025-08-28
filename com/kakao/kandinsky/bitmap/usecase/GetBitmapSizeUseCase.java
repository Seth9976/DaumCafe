package com.kakao.kandinsky.bitmap.usecase;

import android.util.Size;
import com.kakao.kandinsky.bitmap.repository.BitmapRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\u0018\u00002\u00020\u0001B\u000F\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\bH\u0086\u0002R\u000E\u0010\u0002\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/kakao/kandinsky/bitmap/usecase/GetBitmapSizeUseCase;", "", "bitmapRepository", "Lcom/kakao/kandinsky/bitmap/repository/BitmapRepository;", "(Lcom/kakao/kandinsky/bitmap/repository/BitmapRepository;)V", "invoke", "Landroid/util/Size;", "uri", "", "bitmap_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GetBitmapSizeUseCase {
    private final BitmapRepository bitmapRepository;

    public GetBitmapSizeUseCase(BitmapRepository bitmapRepository0) {
        A.checkNotNullParameter(bitmapRepository0, "bitmapRepository");
        super();
        this.bitmapRepository = bitmapRepository0;
    }

    public final Size invoke(String s) {
        A.checkNotNullParameter(s, "uri");
        return this.bitmapRepository.getBitmapSize(s);
    }
}

