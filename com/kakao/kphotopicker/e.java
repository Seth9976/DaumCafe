package com.kakao.kphotopicker;

import androidx.lifecycle.Y;
import com.kakao.kphotopicker.picker.Folder;
import java.util.List;

public final class e implements Y {
    public final int b;
    public final PickerFragment c;

    public e(PickerFragment pickerFragment0, int v) {
        this.b = v;
        this.c = pickerFragment0;
        super();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        switch(this.b) {
            case 0: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$20(this.c, ((Void)object0));
                return;
            }
            case 1: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$21(this.c, ((Folder)object0));
                return;
            }
            case 2: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$22(this.c, ((Boolean)object0));
                return;
            }
            case 3: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$14(this.c, ((List)object0));
                return;
            }
            case 4: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$15(this.c, ((Void)object0));
                return;
            }
            case 5: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$16(this.c, ((List)object0));
                return;
            }
            default: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$17(this.c, ((Integer)object0));
            }
        }
    }
}

