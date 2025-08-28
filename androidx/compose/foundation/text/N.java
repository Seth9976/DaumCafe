package androidx.compose.foundation.text;

import T.g;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;

public final class n {
    public static final int $stable = 8;
    public Integer a;

    public n() {
        super();
    }

    public final Integer consume-ZmokQxo(KeyEvent keyEvent0) {
        int v = g.getUtf16CodePoint-ZmokQxo(keyEvent0);
        Integer integer0 = null;
        if((0x80000000 & v) != 0) {
            this.a = (int)(v & 0x7FFFFFFF);
            return null;
        }
        Integer integer1 = this.a;
        if(integer1 != null) {
            this.a = null;
            Integer integer2 = KeyCharacterMap.getDeadChar(((int)integer1), v);
            if(integer2.intValue() != 0) {
                integer0 = integer2;
            }
            return integer0 == null ? v : integer0;
        }
        return v;
    }
}

