package com.kakao.kphotopicker;

import U7.a;
import U7.p;
import com.kakao.kphotopicker.picker.MediaItem;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001JS\u0010\f\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u001A\b\u0002\u0010\b\u001A\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u000E\b\u0002\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u00070\t2\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00070\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/kphotopicker/ItemSelectHandler;", "", "Lcom/kakao/kphotopicker/picker/MediaItem;", "item", "Lkotlin/Function2;", "", "", "Lkotlin/L;", "onSizeOver", "Lkotlin/Function0;", "onCountOver", "onSuccess", "addMediaItem", "(Lcom/kakao/kphotopicker/picker/MediaItem;LU7/p;LU7/a;LU7/a;)V", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface ItemSelectHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void addMediaItem$default(ItemSelectHandler itemSelectHandler0, MediaItem mediaItem0, p p0, a a0, a a1, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addMediaItem");
            }
            if((v & 2) != 0) {
                p0 = ItemSelectHandler.addMediaItem.1.INSTANCE;
            }
            if((v & 4) != 0) {
                a0 = ItemSelectHandler.addMediaItem.2.INSTANCE;
            }
            if((v & 8) != 0) {
                a1 = ItemSelectHandler.addMediaItem.3.INSTANCE;
            }
            itemSelectHandler0.addMediaItem(mediaItem0, p0, a0, a1);
        }
    }

    void addMediaItem(MediaItem arg1, p arg2, a arg3, a arg4);
}

