package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.J;
import androidx.compose.ui.text.a0;
import androidx.compose.ui.text.h0;
import kotlin.LazyThreadSafetyMode;
import kotlin.l;

public abstract class u {
    public static final n a(m m0, boolean z, boolean z1, int v, c c0) {
        int v1 = z1 ? m0.getRawStartHandleOffset() : m0.getRawEndHandleOffset();
        if(v != m0.getSlot()) {
            return m0.anchorForOffset(v1);
        }
        long v2 = c0.getBoundary-fzxv0v0(m0, v1);
        return (z ^ z1) == 0 ? m0.anchorForOffset(h0.getEnd-impl(v2)) : m0.anchorForOffset(h0.getStart-impl(v2));
    }

    public static final o access$adjustToBoundaries(z z0, c c0) {
        return z0.getCrossStatus() == CrossStatus.CROSSED ? new o(u.a(z0.getStartInfo(), true, true, z0.getStartSlot(), c0), u.a(z0.getEndInfo(), true, false, z0.getEndSlot(), c0), true) : new o(u.a(z0.getStartInfo(), false, true, z0.getStartSlot(), c0), u.a(z0.getEndInfo(), false, false, z0.getEndSlot(), c0), false);
    }

    public static final n access$snapToWordBoundary(m m0, int v, int v1, int v2, boolean z, boolean z1) {
        int v5;
        int v4;
        long v3 = m0.getTextLayoutResult().getWordBoundary--jx7JFs(v1);
        if(m0.getTextLayoutResult().getLineForOffset(h0.getStart-impl(v3)) == v) {
            v4 = h0.getStart-impl(v3);
        }
        else {
            v4 = v < m0.getTextLayoutResult().getLineCount() ? m0.getTextLayoutResult().getLineStart(v) : m0.getTextLayoutResult().getLineStart(m0.getTextLayoutResult().getLineCount() - 1);
        }
        if(m0.getTextLayoutResult().getLineForOffset(h0.getEnd-impl(v3)) == v) {
            v5 = h0.getEnd-impl(v3);
        }
        else {
            v5 = v < m0.getTextLayoutResult().getLineCount() ? a0.getLineEnd$default(m0.getTextLayoutResult(), v, false, 2, null) : a0.getLineEnd$default(m0.getTextLayoutResult(), m0.getTextLayoutResult().getLineCount() - 1, false, 2, null);
        }
        if(v4 == v2) {
            return m0.anchorForOffset(v5);
        }
        if(v5 == v2) {
            return m0.anchorForOffset(v4);
        }
        if((z ^ z1) != 0) {
            return v1 > v5 ? m0.anchorForOffset(v5) : m0.anchorForOffset(v4);
        }
        if(v1 >= v4) {
            v4 = v5;
        }
        return m0.anchorForOffset(v4);
    }

    public static final n access$updateSelectionBoundary(z z0, m m0, n n0) {
        int v = z0.isStartHandle() ? m0.getRawStartHandleOffset() : m0.getRawEndHandleOffset();
        if((z0.isStartHandle() ? z0.getStartSlot() : z0.getEndSlot()) != m0.getSlot()) {
            return m0.anchorForOffset(v);
        }
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, new SelectionAdjustmentKt.updateSelectionBoundary.currentRawLine.2(m0, v));
        int v1 = z0.isStartHandle() ? m0.getRawEndHandleOffset() : m0.getRawStartHandleOffset();
        l l1 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, new SelectionAdjustmentKt.updateSelectionBoundary.anchorSnappedToWordBoundary.2(m0, v, v1, z0, l0));
        if(m0.getSelectableId() != n0.getSelectableId()) {
            return (n)l1.getValue();
        }
        int v2 = m0.getRawPreviousHandleOffset();
        if(v != v2) {
            int v3 = m0.getTextLayoutResult().getLineForOffset(v2);
            if(((Number)l0.getValue()).intValue() != v3) {
                return (n)l1.getValue();
            }
            int v4 = n0.getOffset();
            long v5 = m0.getTextLayoutResult().getWordBoundary--jx7JFs(v4);
            boolean z1 = z0.isStartHandle();
            if(m0.getRawPreviousHandleOffset() != -1) {
                if(v == m0.getRawPreviousHandleOffset()) {
                    return m0.anchorForOffset(v);
                }
                if((z1 ^ m0.getRawCrossStatus() == CrossStatus.CROSSED) != 0) {
                    if(v >= m0.getRawPreviousHandleOffset()) {
                        return m0.anchorForOffset(v);
                    }
                    return v4 == h0.getStart-impl(v5) || v4 == h0.getEnd-impl(v5) ? ((n)l1.getValue()) : m0.anchorForOffset(v);
                }
                if(v <= m0.getRawPreviousHandleOffset()) {
                    return m0.anchorForOffset(v);
                }
            }
            return v4 == h0.getStart-impl(v5) || v4 == h0.getEnd-impl(v5) ? ((n)l1.getValue()) : m0.anchorForOffset(v);
        }
        return n0;
    }

    public static final int access$updateSelectionBoundary$lambda$0(l l0) {
        return ((Number)l0.getValue()).intValue();
    }

    public static final n b(n n0, m m0, int v) {
        return n.copy$default(n0, m0.getTextLayoutResult().getBidiRunDirection(v), v, 0L, 4, null);
    }

    public static final o ensureAtLeastOneChar(o o0, z z0) {
        if(!SelectionLayoutKt.isCollapsed(o0, z0)) {
            return o0;
        }
        String s = z0.getCurrentInfo().getInputText();
        if(z0.getSize() <= 1 && z0.getPreviousSelection() != null && s.length() != 0) {
            m m0 = z0.getCurrentInfo();
            String s1 = m0.getInputText();
            int v = m0.getRawStartHandleOffset();
            int v1 = s1.length();
            if(v == 0) {
                int v2 = J.findFollowingBreak(s1, 0);
                return z0.isStartHandle() ? o.copy$default(o0, u.b(o0.getStart(), m0, v2), null, true, 2, null) : o.copy$default(o0, null, u.b(o0.getEnd(), m0, v2), false, 1, null);
            }
            if(v == v1) {
                int v3 = J.findPrecedingBreak(s1, v1);
                return z0.isStartHandle() ? o.copy$default(o0, u.b(o0.getStart(), m0, v3), null, false, 2, null) : o.copy$default(o0, null, u.b(o0.getEnd(), m0, v3), true, 1, null);
            }
            o o1 = z0.getPreviousSelection();
            boolean z1 = o1 != null && o1.getHandlesCrossed();
            int v4 = (z0.isStartHandle() ^ z1) == 0 ? J.findFollowingBreak(s1, v) : J.findPrecedingBreak(s1, v);
            return z0.isStartHandle() ? o.copy$default(o0, u.b(o0.getStart(), m0, v4), null, z1, 2, null) : o.copy$default(o0, null, u.b(o0.getEnd(), m0, v4), z1, 1, null);
        }
        return o0;
    }
}

