package c0;

import kotlin.jvm.internal.s;

public final class j {
    public j(s s0) {
        super();
    }

    public final boolean isPunctuation$ui_text_release(int v) {
        switch(Character.getType(v)) {
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 29: 
            case 30: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
}

