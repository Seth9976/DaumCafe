package androidx.compose.foundation.layout;

import androidx.compose.runtime.o;
import androidx.compose.ui.B;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.a;
import x0.f;

public abstract class w1 {
    public static final m1 ValueInsets(f f0, String s) {
        return new m1(w1.toInsetsValues(f0), s);
    }

    public static final boolean getAreNavigationBarsVisible(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getNavigationBars().isVisible();
    }

    public static void getAreNavigationBarsVisible$annotations(o1 o10) {
    }

    public static final boolean getAreStatusBarsVisible(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getStatusBars().isVisible();
    }

    public static void getAreStatusBarsVisible$annotations(o1 o10) {
    }

    public static final boolean getAreSystemBarsVisible(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSystemBars().isVisible();
    }

    public static void getAreSystemBarsVisible$annotations(o1 o10) {
    }

    public static final p1 getCaptionBar(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getCaptionBar();
    }

    public static final p1 getCaptionBarIgnoringVisibility(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getCaptionBarIgnoringVisibility();
    }

    public static void getCaptionBarIgnoringVisibility$annotations(o1 o10) {
    }

    public static final boolean getConsumeWindowInsets(ComposeView composeView0) {
        Object object0 = composeView0.getTag(B.consume_window_insets_tag);
        Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
        return boolean0 == null ? true : boolean0.booleanValue();
    }

    public static final boolean getConsumeWindowInsets(a a0) {
        Object object0 = a0.getTag(B.consume_window_insets_tag);
        Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
        return boolean0 == null ? true : boolean0.booleanValue();
    }

    @kotlin.f
    public static void getConsumeWindowInsets$annotations(ComposeView composeView0) {
    }

    public static final p1 getDisplayCutout(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getDisplayCutout();
    }

    public static final p1 getIme(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getIme();
    }

    public static final p1 getImeAnimationSource(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getImeAnimationSource();
    }

    public static void getImeAnimationSource$annotations(o1 o10) {
    }

    public static final p1 getImeAnimationTarget(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getImeAnimationTarget();
    }

    public static void getImeAnimationTarget$annotations(o1 o10) {
    }

    public static final p1 getMandatorySystemGestures(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getMandatorySystemGestures();
    }

    public static final p1 getNavigationBars(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getNavigationBars();
    }

    public static final p1 getNavigationBarsIgnoringVisibility(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getNavigationBarsIgnoringVisibility();
    }

    public static void getNavigationBarsIgnoringVisibility$annotations(o1 o10) {
    }

    public static final p1 getSafeContent(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSafeContent();
    }

    public static final p1 getSafeDrawing(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSafeDrawing();
    }

    public static final p1 getSafeGestures(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSafeGestures();
    }

    public static final p1 getStatusBars(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getStatusBars();
    }

    public static final p1 getStatusBarsIgnoringVisibility(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getStatusBarsIgnoringVisibility();
    }

    public static void getStatusBarsIgnoringVisibility$annotations(o1 o10) {
    }

    public static final p1 getSystemBars(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSystemBars();
    }

    public static final p1 getSystemBarsIgnoringVisibility(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSystemBarsIgnoringVisibility();
    }

    public static void getSystemBarsIgnoringVisibility$annotations(o1 o10) {
    }

    public static final p1 getSystemGestures(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getSystemGestures();
    }

    public static final p1 getTappableElement(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getTappableElement();
    }

    public static final p1 getTappableElementIgnoringVisibility(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getTappableElementIgnoringVisibility();
    }

    public static void getTappableElementIgnoringVisibility$annotations(o1 o10) {
    }

    public static final p1 getWaterfall(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getWaterfall();
    }

    public static final boolean isCaptionBarVisible(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getCaptionBar().isVisible();
    }

    public static void isCaptionBarVisible$annotations(o1 o10) {
    }

    public static final boolean isImeVisible(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getIme().isVisible();
    }

    public static void isImeVisible$annotations(o1 o10) {
    }

    public static final boolean isTappableElementVisible(o1 o10, o o0, int v) {
        return s1.Companion.current(o0, 6).getTappableElement().isVisible();
    }

    public static void isTappableElementVisible$annotations(o1 o10) {
    }

    public static final void setConsumeWindowInsets(ComposeView composeView0, boolean z) {
        composeView0.setTag(B.consume_window_insets_tag, Boolean.valueOf(z));
    }

    public static final void setConsumeWindowInsets(a a0, boolean z) {
        a0.setTag(B.consume_window_insets_tag, Boolean.valueOf(z));
    }

    public static final H0 toInsetsValues(f f0) {
        return new H0(f0.left, f0.top, f0.right, f0.bottom);
    }
}

