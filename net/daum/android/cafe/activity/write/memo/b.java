package net.daum.android.cafe.activity.write.memo;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class b implements d {
    public final WriteMemoActivity a;

    public b(WriteMemoActivity writeMemoActivity0) {
        super();
        this.a = writeMemoActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        WriteMemoActivity writeMemoActivity0 = this.a;
        if(!writeMemoActivity0.u) {
            writeMemoActivity0.u = true;
            ((k)(((l)writeMemoActivity0.generatedComponent()))).injectWriteMemoActivity(writeMemoActivity0);
        }
    }
}

