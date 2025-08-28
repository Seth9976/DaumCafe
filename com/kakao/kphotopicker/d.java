package com.kakao.kphotopicker;

import androidx.lifecycle.Y;
import com.kakao.kphotopicker.util.SingleLiveEvent;
import java.util.List;

public final class d implements Y {
    public final int b;
    public final Object c;
    public final Object d;

    public d(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        switch(this.b) {
            case 0: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$18(((PickerFragment)this.c), ((PickerViewModel)this.d), ((Boolean)object0));
                return;
            }
            case 1: {
                PickerFragment.initViewModelObserve$lambda$23$lambda$19(((PickerFragment)this.c), ((PickerViewModel)this.d), ((List)object0));
                return;
            }
            default: {
                SingleLiveEvent.b(((SingleLiveEvent)this.c), ((Y)this.d), object0);
            }
        }
    }
}

