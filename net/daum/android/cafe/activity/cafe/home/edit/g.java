package net.daum.android.cafe.activity.cafe.home.edit;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.photo.GetPhotoDialog.Item;
import net.daum.android.cafe.activity.photo.c;

public final class g implements c {
    public final EditCafeHomeFragment a;

    public g(EditCafeHomeFragment editCafeHomeFragment0) {
        super();
        this.a = editCafeHomeFragment0;
    }

    @Override  // net.daum.android.cafe.activity.photo.c
    public void onFinish() {
        this.a.l = false;
    }

    @Override  // net.daum.android.cafe.activity.photo.c
    public void onSelected(GetPhotoDialog.Item getPhotoDialog$Item0) {
        A.checkNotNullParameter(getPhotoDialog$Item0, "item");
        EditCafeHomeFragment editCafeHomeFragment0 = this.a;
        switch(f.$EnumSwitchMapping$0[getPhotoDialog$Item0.ordinal()]) {
            case 1: {
                editCafeHomeFragment0.startCafeHomeImagePicker();
                return;
            }
            case 2: {
                editCafeHomeFragment0.l().onDeleteHomeImage();
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

