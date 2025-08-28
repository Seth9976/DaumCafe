package com.kakao.kphotopicker;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001B\u0010\b\u001A\u00020\u00072\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001A\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003R\u001E\u0010\b\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\b\u0010\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/kphotopicker/GalleryPickerBuilder;", "", "<init>", "()V", "Lkotlin/Function0;", "Lcom/kakao/kphotopicker/PhotoEditor;", "block", "Lkotlin/L;", "photoEditor", "(LU7/a;)V", "build", "LU7/a;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GalleryPickerBuilder {
    private a photoEditor;

    public GalleryPickerBuilder() {
        super();
        this.photoEditor = com.kakao.kphotopicker.GalleryPickerBuilder.photoEditor.1.INSTANCE;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kphotopicker.GalleryPickerBuilder.photoEditor.1 extends Lambda implements a {
            public static final com.kakao.kphotopicker.GalleryPickerBuilder.photoEditor.1 INSTANCE;

            static {
                com.kakao.kphotopicker.GalleryPickerBuilder.photoEditor.1.INSTANCE = new com.kakao.kphotopicker.GalleryPickerBuilder.photoEditor.1();
            }

            public com.kakao.kphotopicker.GalleryPickerBuilder.photoEditor.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return null;
            }

            public final Void invoke() [...] // Inlined contents
        }

    }

    public final void build() {
        PhotoEditor photoEditor0 = (PhotoEditor)this.photoEditor.invoke();
        GalleryPicker.INSTANCE.initialize(photoEditor0);
    }

    public final void photoEditor(a a0) {
        A.checkNotNullParameter(a0, "block");
        this.photoEditor = a0;
    }
}

