package com.kakao.kphotopicker;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A!\u0010\u0004\u001A\u00020\u00022\u0012\u0010\u0003\u001A\u000E\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Lcom/kakao/kphotopicker/GalleryPickerBuilder;", "Lkotlin/L;", "init", "galleryPicker", "(LU7/l;)V", "kphotopicker_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class GalleryPickerBuilderKt {
    public static final void galleryPicker(l l0) {
        A.checkNotNullParameter(l0, "init");
        GalleryPickerBuilder galleryPickerBuilder0 = new GalleryPickerBuilder();
        l0.invoke(galleryPickerBuilder0);
        galleryPickerBuilder0.build();
    }
}

