package com.kakao.kphotopicker;

import android.net.Uri;
import java.util.concurrent.Callable;

public final class f implements Callable {
    public final int b;
    public final PickerViewModel c;
    public final Uri d;

    public f(PickerViewModel pickerViewModel0, Uri uri0, int v) {
        this.b = v;
        this.c = pickerViewModel0;
        this.d = uri0;
        super();
    }

    @Override
    public final Object call() {
        return this.b == 0 ? PickerViewModel.addVideoMediaItemFromCamera$lambda$6$lambda$4(this.c, this.d) : PickerViewModel.addPhotoImage$lambda$10$lambda$8(this.c, this.d);
    }
}

