package androidx.compose.ui.text;

public abstract class c {
    public static final boolean DefaultIncludeFontPadding = false;

    public static final M createPlatformTextStyle(K k0, I i0) {
        return new M(k0, i0);
    }

    public static final I lerp(I i0, I i1, float f) {
        return i0.getIncludeFontPadding() == i1.getIncludeFontPadding() ? i0 : new I(((n)SpanStyleKt.lerpDiscrete(n.box-impl(i0.getEmojiSupportMatch-_3YsG6Y()), n.box-impl(i1.getEmojiSupportMatch-_3YsG6Y()), f)).unbox-impl(), ((Boolean)SpanStyleKt.lerpDiscrete(Boolean.valueOf(i0.getIncludeFontPadding()), Boolean.valueOf(i1.getIncludeFontPadding()), f)).booleanValue(), null);
    }

    public static final K lerp(K k0, K k1, float f) [...] // Inlined contents
}

