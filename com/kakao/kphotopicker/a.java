package com.kakao.kphotopicker;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;

public final class a implements c {
    public final int b;
    public final PhotoPickerActivity c;

    public a(PhotoPickerActivity photoPickerActivity0, int v) {
        this.b = v;
        this.c = photoPickerActivity0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        switch(this.b) {
            case 0: {
                PhotoPickerActivity.takePictureResultLauncher$lambda$0(this.c, ((ActivityResult)object0));
                return;
            }
            case 1: {
                PhotoPickerActivity.takeVideoResultLauncher$lambda$1(this.c, ((ActivityResult)object0));
                return;
            }
            default: {
                PhotoPickerActivity.editPhotoResultLauncher$lambda$4(this.c, ((ActivityResult)object0));
            }
        }
    }
}

