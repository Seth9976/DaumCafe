package androidx.compose.foundation.text.selection;

import U7.l;
import androidx.collection.C;

public interface z {
    C createSubSelections(o arg1);

    void forEachMiddleInfo(l arg1);

    CrossStatus getCrossStatus();

    m getCurrentInfo();

    m getEndInfo();

    int getEndSlot();

    m getFirstInfo();

    m getLastInfo();

    o getPreviousSelection();

    int getSize();

    m getStartInfo();

    int getStartSlot();

    boolean isStartHandle();

    boolean shouldRecomputeSelection(z arg1);
}

