package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class b implements d {
    public final OtableWriteSelectTableActivity a;

    public b(OtableWriteSelectTableActivity otableWriteSelectTableActivity0) {
        super();
        this.a = otableWriteSelectTableActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        OtableWriteSelectTableActivity otableWriteSelectTableActivity0 = this.a;
        if(!otableWriteSelectTableActivity0.w) {
            otableWriteSelectTableActivity0.w = true;
            ((k)(((m)otableWriteSelectTableActivity0.generatedComponent()))).injectOtableWriteSelectTableActivity(otableWriteSelectTableActivity0);
        }
    }
}

