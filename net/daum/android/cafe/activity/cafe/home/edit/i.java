package net.daum.android.cafe.activity.cafe.home.edit;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.photo.GetPhotoDialog.Item;
import net.daum.android.cafe.activity.photo.c;

public final class i implements c {
    public final EditCafeHomeFragment a;

    public i(EditCafeHomeFragment editCafeHomeFragment0) {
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
        switch(h.$EnumSwitchMapping$0[getPhotoDialog$Item0.ordinal()]) {
            case 1: {
                editCafeHomeFragment0.startCafeProfileImagePicker();
                return;
            }
            case 2: {
                editCafeHomeFragment0.l().onDeleteIconImage();
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

