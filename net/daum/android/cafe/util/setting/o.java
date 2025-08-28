package net.daum.android.cafe.util.setting;

import kotlin.jvm.internal.s;

public final class o {
    public o(s s0) {
        super();
    }

    public final OldPhotoSize get(int v) {
        try {
            return OldPhotoSize.values()[v];
        }
        catch(Exception unused_ex) {
            return OldPhotoSize.NORMAL;
        }
    }
}

