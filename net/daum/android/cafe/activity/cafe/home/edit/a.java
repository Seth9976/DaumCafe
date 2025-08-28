package net.daum.android.cafe.activity.cafe.home.edit;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import java.util.ArrayList;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.x0;

public final class a implements c {
    public final int b;
    public final EditCafeHomeFragment c;

    public a(EditCafeHomeFragment editCafeHomeFragment0, int v) {
        this.b = v;
        this.c = editCafeHomeFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public final void onActivityResult(Object object0) {
        String s = null;
        EditCafeHomeFragment editCafeHomeFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((ActivityResult)object0), "it");
            if(((ActivityResult)object0).getResultCode() == -1) {
                Intent intent0 = ((ActivityResult)object0).getData();
                if(intent0 != null) {
                    ArrayList arrayList0 = intent0.getStringArrayListExtra("RESULT");
                    if(arrayList0 != null) {
                        s = (String)arrayList0.get(0);
                    }
                }
                if(s != null) {
                    try {
                        editCafeHomeFragment0.l().onUpdateHomeImage(s);
                        return;
                    }
                    catch(Exception unused_ex) {
                        x0.showToast(editCafeHomeFragment0.getActivity(), Z0.ResizePhotoException_attach_fail);
                    }
                }
            }
            return;
        }
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        if(((ActivityResult)object0).getResultCode() == -1) {
            Intent intent1 = ((ActivityResult)object0).getData();
            if(intent1 != null) {
                ArrayList arrayList1 = intent1.getStringArrayListExtra("RESULT");
                if(arrayList1 != null) {
                    s = (String)arrayList1.get(0);
                }
            }
            if(s != null) {
                try {
                    editCafeHomeFragment0.l().onUpdateIconImage(s);
                }
                catch(Exception unused_ex) {
                    x0.showToast(editCafeHomeFragment0.getActivity(), Z0.ResizePhotoException_attach_fail);
                }
            }
        }
    }
}

