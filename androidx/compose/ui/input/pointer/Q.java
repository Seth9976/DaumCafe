package androidx.compose.ui.input.pointer;

public abstract class q {
    public static final int EmptyPointerKeyboardModifiers() {
        return 0;
    }

    public static final boolean getAreAnyPressed-aHzCx-E(int v) {
        return v != 0;
    }

    public static final int indexOfFirstPressed-aHzCx-E(int v) {
        if(v == 0) {
            return -1;
        }
        int v1 = v & -97 | (v & 0x60) >>> 5;
        int v2 = 0;
        while((v1 & 1) == 0) {
            ++v2;
            v1 >>>= 1;
        }
        return v2;
    }

    public static final int indexOfLastPressed-aHzCx-E(int v) {
        int v1 = v & -97 | (v & 0x60) >>> 5;
        int v2 = -1;
        while(v1 != 0) {
            ++v2;
            v1 >>>= 1;
        }
        return v2;
    }

    public static final boolean isAltGraphPressed-5xRPYO0(int v) {
        return false;
    }

    public static final boolean isAltPressed-5xRPYO0(int v) {
        return (v & 2) != 0;
    }

    public static final boolean isBackPressed-aHzCx-E(int v) {
        return (v & 8) != 0;
    }

    public static final boolean isCapsLockOn-5xRPYO0(int v) {
        return (v & 0x100000) != 0;
    }

    public static final boolean isCtrlPressed-5xRPYO0(int v) {
        return (v & 0x1000) != 0;
    }

    public static final boolean isForwardPressed-aHzCx-E(int v) {
        return (v & 16) != 0;
    }

    public static final boolean isFunctionPressed-5xRPYO0(int v) {
        return (v & 8) != 0;
    }

    public static final boolean isMetaPressed-5xRPYO0(int v) {
        return (v & 0x10000) != 0;
    }

    public static final boolean isNumLockOn-5xRPYO0(int v) {
        return (v & 0x200000) != 0;
    }

    public static final boolean isPressed-bNIWhpI(int v, int v1) {
        switch(v1) {
            case 0: {
                return q.isPrimaryPressed-aHzCx-E(v);
            }
            case 1: {
                return q.isSecondaryPressed-aHzCx-E(v);
            }
            case 2: 
            case 3: 
            case 4: {
                return (v & 1 << v1) != 0;
            }
            default: {
                return (v & 1 << v1 + 2) != 0;
            }
        }
    }

    public static final boolean isPrimaryPressed-aHzCx-E(int v) {
        return (v & 33) != 0;
    }

    public static final boolean isScrollLockOn-5xRPYO0(int v) {
        return (v & 0x400000) != 0;
    }

    public static final boolean isSecondaryPressed-aHzCx-E(int v) {
        return (v & 66) != 0;
    }

    public static final boolean isShiftPressed-5xRPYO0(int v) {
        return (v & 1) != 0;
    }

    public static final boolean isSymPressed-5xRPYO0(int v) {
        return (v & 4) != 0;
    }

    public static final boolean isTertiaryPressed-aHzCx-E(int v) {
        return (v & 4) != 0;
    }
}

