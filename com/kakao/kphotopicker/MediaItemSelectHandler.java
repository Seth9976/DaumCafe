package com.kakao.kphotopicker;

import U7.a;
import U7.p;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem.Video;
import com.kakao.kphotopicker.picker.MediaItem;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JM\u0010\u0012\u001A\u00020\r2\u0006\u0010\t\u001A\u00020\b2\u0018\u0010\u000E\u001A\u0014\u0012\u0004\u0012\u00020\u000B\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\r0\u000F2\f\u0010\u0011\u001A\b\u0012\u0004\u0012\u00020\r0\u000FH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/kakao/kphotopicker/MediaItemSelectHandler;", "Lcom/kakao/kphotopicker/ItemSelectHandler;", "Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel", "Lcom/kakao/kphotopicker/SelectedMediaManager;", "selectedMediaManager", "<init>", "(Lcom/kakao/kphotopicker/PickerViewModel;Lcom/kakao/kphotopicker/SelectedMediaManager;)V", "Lcom/kakao/kphotopicker/picker/MediaItem;", "item", "Lkotlin/Function2;", "", "", "Lkotlin/L;", "onSizeOver", "Lkotlin/Function0;", "onCountOver", "onSuccess", "addMediaItem", "(Lcom/kakao/kphotopicker/picker/MediaItem;LU7/p;LU7/a;LU7/a;)V", "Lcom/kakao/kphotopicker/PickerViewModel;", "Lcom/kakao/kphotopicker/SelectedMediaManager;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaItemSelectHandler implements ItemSelectHandler {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[FileSizeToastType.values().length];
            try {
                arr_v[FileSizeToastType.MB.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[FileSizeToastType.GB.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private final PickerViewModel pickerViewModel;
    private final SelectedMediaManager selectedMediaManager;

    public MediaItemSelectHandler(PickerViewModel pickerViewModel0, SelectedMediaManager selectedMediaManager0) {
        A.checkNotNullParameter(pickerViewModel0, "pickerViewModel");
        A.checkNotNullParameter(selectedMediaManager0, "selectedMediaManager");
        super();
        this.pickerViewModel = pickerViewModel0;
        this.selectedMediaManager = selectedMediaManager0;
    }

    @Override  // com.kakao.kphotopicker.ItemSelectHandler
    public void addMediaItem(MediaItem mediaItem0, p p0, a a0, a a1) {
        A.checkNotNullParameter(mediaItem0, "item");
        A.checkNotNullParameter(p0, "onSizeOver");
        A.checkNotNullParameter(a0, "onCountOver");
        A.checkNotNullParameter(a1, "onSuccess");
        if(mediaItem0 instanceof Photo) {
            long v = ((Photo)mediaItem0).getFileSize();
            if(!this.pickerViewModel.isValidPhotoSize(v)) {
                p0.invoke(string.toast_photo_reach_limited, ((long)(this.pickerViewModel.getLimitPhotoFileSize() / 0x100000L)));
                return;
            }
        }
        if(mediaItem0 instanceof Video) {
            long v1 = ((Video)mediaItem0).getFileSize();
            if(!this.pickerViewModel.isValidVideoSize(v1)) {
                switch(WhenMappings.$EnumSwitchMapping$0[this.pickerViewModel.getConfig().getVideoFileSizeToastType().ordinal()]) {
                    case 1: {
                        p0.invoke(string.kphotopicker_file_size_mb, ((long)(this.pickerViewModel.getLimitVideoFileSize() / 0x100000L)));
                        return;
                    }
                    case 2: {
                        p0.invoke(string.kphotopicker_file_size_gb, ((long)(this.pickerViewModel.getLimitVideoFileSize() / 0x40000000L)));
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
        }
        if(!this.pickerViewModel.allowMediaAdd()) {
            a0.invoke();
            return;
        }
        this.selectedMediaManager.addMedia(mediaItem0);
        a1.invoke();
    }
}

