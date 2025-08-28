package androidx.compose.ui.text.input;

public abstract class j {
    // 去混淆评级： 低(20)
    public static final boolean access$isSurrogatePair(char c, char c1) {
        return Character.isHighSurrogate(c) && Character.isLowSurrogate(c1);
    }
}

