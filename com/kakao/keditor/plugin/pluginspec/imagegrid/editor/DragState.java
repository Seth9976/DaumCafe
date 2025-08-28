package com.kakao.keditor.plugin.pluginspec.imagegrid.editor;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/imagegrid/editor/DragState;", "", "(Ljava/lang/String;I)V", "OnDrag", "Idle", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DragState extends Enum {
    private static final a $ENTRIES;
    private static final DragState[] $VALUES;
    public static final enum DragState Idle;
    public static final enum DragState OnDrag;

    private static final DragState[] $values() [...] // Inlined contents

    static {
        DragState.OnDrag = new DragState("OnDrag", 0);
        DragState.Idle = new DragState("Idle", 1);
        DragState[] arr_dragState = {DragState.OnDrag, DragState.Idle};
        DragState.$VALUES = arr_dragState;
        A.checkNotNullParameter(arr_dragState, "entries");
        DragState.$ENTRIES = new EnumEntriesList(arr_dragState);
    }

    private DragState(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return DragState.$ENTRIES;
    }

    public static DragState valueOf(String s) {
        return (DragState)Enum.valueOf(DragState.class, s);
    }

    public static DragState[] values() {
        return (DragState[])DragState.$VALUES.clone();
    }
}

