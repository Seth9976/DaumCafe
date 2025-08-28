package net.daum.android.cafe.util;

import android.content.Context;
import android.content.Intent;
import java.io.Serializable;

public final class t {
    public final Intent a;

    public t(Context context0, Class class0) {
        super();
        Intent intent0 = new Intent(context0, class0);
        this.a = intent0;
        intent0.addFlags(0x24000000);
    }

    public t(Intent intent0) {
        super();
        this.a = intent0;
    }

    public Intent getIntent() {
        return this.a;
    }

    public void putExtra(String s, int v) {
        this.a.putExtra(s, v);
    }

    public void putExtraIfNotEmpty(String s, String s1) {
        if(z.isEmpty(s1)) {
            return;
        }
        this.a.putExtra(s, s1);
    }

    public void putExtraIfNotNull(String s, Serializable serializable0) {
        if(serializable0 == null) {
            return;
        }
        this.a.putExtra(s, serializable0);
    }
}

