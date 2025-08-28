package androidx.glance.appwidget.proto;

import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;
import androidx.glance.appwidget.protobuf.e1;
import b1.q;
import b1.r;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LayoutProto.LayoutType extends Enum implements c1 {
    private static final LayoutProto.LayoutType[] $VALUES = null;
    public static final enum LayoutProto.LayoutType ANDROID_REMOTE_VIEWS = null;
    public static final int ANDROID_REMOTE_VIEWS_VALUE = 11;
    public static final enum LayoutProto.LayoutType BOX = null;
    public static final int BOX_VALUE = 3;
    public static final enum LayoutProto.LayoutType BUTTON = null;
    public static final int BUTTON_VALUE = 8;
    public static final enum LayoutProto.LayoutType CHECK_BOX = null;
    public static final int CHECK_BOX_VALUE = 7;
    public static final enum LayoutProto.LayoutType CIRCULAR_PROGRESS_INDICATOR = null;
    public static final int CIRCULAR_PROGRESS_INDICATOR_VALUE = 15;
    public static final enum LayoutProto.LayoutType COLUMN = null;
    public static final int COLUMN_VALUE = 2;
    public static final enum LayoutProto.LayoutType IMAGE = null;
    public static final int IMAGE_VALUE = 13;
    public static final enum LayoutProto.LayoutType LAZY_COLUMN = null;
    public static final int LAZY_COLUMN_VALUE = 5;
    public static final enum LayoutProto.LayoutType LAZY_VERTICAL_GRID = null;
    public static final int LAZY_VERTICAL_GRID_VALUE = 16;
    public static final enum LayoutProto.LayoutType LINEAR_PROGRESS_INDICATOR = null;
    public static final int LINEAR_PROGRESS_INDICATOR_VALUE = 14;
    public static final enum LayoutProto.LayoutType LIST_ITEM = null;
    public static final int LIST_ITEM_VALUE = 6;
    public static final enum LayoutProto.LayoutType RADIO_BUTTON = null;
    public static final int RADIO_BUTTON_VALUE = 19;
    public static final enum LayoutProto.LayoutType RADIO_COLUMN = null;
    public static final int RADIO_COLUMN_VALUE = 21;
    public static final enum LayoutProto.LayoutType RADIO_GROUP = null;
    public static final int RADIO_GROUP_VALUE = 18;
    public static final enum LayoutProto.LayoutType RADIO_ROW = null;
    public static final int RADIO_ROW_VALUE = 20;
    public static final enum LayoutProto.LayoutType REMOTE_VIEWS_ROOT = null;
    public static final int REMOTE_VIEWS_ROOT_VALUE = 12;
    public static final enum LayoutProto.LayoutType ROW = null;
    public static final int ROW_VALUE = 1;
    public static final enum LayoutProto.LayoutType SIZE_BOX = null;
    public static final int SIZE_BOX_VALUE = 22;
    public static final enum LayoutProto.LayoutType SPACER = null;
    public static final int SPACER_VALUE = 9;
    public static final enum LayoutProto.LayoutType SWITCH = null;
    public static final int SWITCH_VALUE = 10;
    public static final enum LayoutProto.LayoutType TEXT = null;
    public static final int TEXT_VALUE = 4;
    public static final enum LayoutProto.LayoutType UNKNOWN_TYPE = null;
    public static final int UNKNOWN_TYPE_VALUE = 0;
    public static final enum LayoutProto.LayoutType UNRECOGNIZED = null;
    public static final enum LayoutProto.LayoutType VERTICAL_GRID_ITEM = null;
    public static final int VERTICAL_GRID_ITEM_VALUE = 17;
    private static final d1 internalValueMap;
    private final int value;

    private static LayoutProto.LayoutType[] $values() [...] // Inlined contents

    static {
        LayoutProto.LayoutType.UNKNOWN_TYPE = new LayoutProto.LayoutType("UNKNOWN_TYPE", 0, 0);
        LayoutProto.LayoutType.ROW = new LayoutProto.LayoutType("ROW", 1, 1);
        LayoutProto.LayoutType.COLUMN = new LayoutProto.LayoutType("COLUMN", 2, 2);
        LayoutProto.LayoutType.BOX = new LayoutProto.LayoutType("BOX", 3, 3);
        LayoutProto.LayoutType.TEXT = new LayoutProto.LayoutType("TEXT", 4, 4);
        LayoutProto.LayoutType.LAZY_COLUMN = new LayoutProto.LayoutType("LAZY_COLUMN", 5, 5);
        LayoutProto.LayoutType.LIST_ITEM = new LayoutProto.LayoutType("LIST_ITEM", 6, 6);
        LayoutProto.LayoutType.CHECK_BOX = new LayoutProto.LayoutType("CHECK_BOX", 7, 7);
        LayoutProto.LayoutType.BUTTON = new LayoutProto.LayoutType("BUTTON", 8, 8);
        LayoutProto.LayoutType.SPACER = new LayoutProto.LayoutType("SPACER", 9, 9);
        LayoutProto.LayoutType.SWITCH = new LayoutProto.LayoutType("SWITCH", 10, 10);
        LayoutProto.LayoutType.ANDROID_REMOTE_VIEWS = new LayoutProto.LayoutType("ANDROID_REMOTE_VIEWS", 11, 11);
        LayoutProto.LayoutType.REMOTE_VIEWS_ROOT = new LayoutProto.LayoutType("REMOTE_VIEWS_ROOT", 12, 12);
        LayoutProto.LayoutType.IMAGE = new LayoutProto.LayoutType("IMAGE", 13, 13);
        LayoutProto.LayoutType.LINEAR_PROGRESS_INDICATOR = new LayoutProto.LayoutType("LINEAR_PROGRESS_INDICATOR", 14, 14);
        LayoutProto.LayoutType.CIRCULAR_PROGRESS_INDICATOR = new LayoutProto.LayoutType("CIRCULAR_PROGRESS_INDICATOR", 15, 15);
        LayoutProto.LayoutType.LAZY_VERTICAL_GRID = new LayoutProto.LayoutType("LAZY_VERTICAL_GRID", 16, 16);
        LayoutProto.LayoutType.VERTICAL_GRID_ITEM = new LayoutProto.LayoutType("VERTICAL_GRID_ITEM", 17, 17);
        LayoutProto.LayoutType.RADIO_GROUP = new LayoutProto.LayoutType("RADIO_GROUP", 18, 18);
        LayoutProto.LayoutType.RADIO_BUTTON = new LayoutProto.LayoutType("RADIO_BUTTON", 19, 19);
        LayoutProto.LayoutType.RADIO_ROW = new LayoutProto.LayoutType("RADIO_ROW", 20, 20);
        LayoutProto.LayoutType.RADIO_COLUMN = new LayoutProto.LayoutType("RADIO_COLUMN", 21, 21);
        LayoutProto.LayoutType.SIZE_BOX = new LayoutProto.LayoutType("SIZE_BOX", 22, 22);
        LayoutProto.LayoutType.UNRECOGNIZED = new LayoutProto.LayoutType("UNRECOGNIZED", 23, -1);
        LayoutProto.LayoutType.$VALUES = new LayoutProto.LayoutType[]{LayoutProto.LayoutType.UNKNOWN_TYPE, LayoutProto.LayoutType.ROW, LayoutProto.LayoutType.COLUMN, LayoutProto.LayoutType.BOX, LayoutProto.LayoutType.TEXT, LayoutProto.LayoutType.LAZY_COLUMN, LayoutProto.LayoutType.LIST_ITEM, LayoutProto.LayoutType.CHECK_BOX, LayoutProto.LayoutType.BUTTON, LayoutProto.LayoutType.SPACER, LayoutProto.LayoutType.SWITCH, LayoutProto.LayoutType.ANDROID_REMOTE_VIEWS, LayoutProto.LayoutType.REMOTE_VIEWS_ROOT, LayoutProto.LayoutType.IMAGE, LayoutProto.LayoutType.LINEAR_PROGRESS_INDICATOR, LayoutProto.LayoutType.CIRCULAR_PROGRESS_INDICATOR, LayoutProto.LayoutType.LAZY_VERTICAL_GRID, LayoutProto.LayoutType.VERTICAL_GRID_ITEM, LayoutProto.LayoutType.RADIO_GROUP, LayoutProto.LayoutType.RADIO_BUTTON, LayoutProto.LayoutType.RADIO_ROW, LayoutProto.LayoutType.RADIO_COLUMN, LayoutProto.LayoutType.SIZE_BOX, LayoutProto.LayoutType.UNRECOGNIZED};
        LayoutProto.LayoutType.internalValueMap = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private LayoutProto.LayoutType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static LayoutProto.LayoutType forNumber(int v) {
        switch(v) {
            case 0: {
                return LayoutProto.LayoutType.UNKNOWN_TYPE;
            }
            case 1: {
                return LayoutProto.LayoutType.ROW;
            }
            case 2: {
                return LayoutProto.LayoutType.COLUMN;
            }
            case 3: {
                return LayoutProto.LayoutType.BOX;
            }
            case 4: {
                return LayoutProto.LayoutType.TEXT;
            }
            case 5: {
                return LayoutProto.LayoutType.LAZY_COLUMN;
            }
            case 6: {
                return LayoutProto.LayoutType.LIST_ITEM;
            }
            case 7: {
                return LayoutProto.LayoutType.CHECK_BOX;
            }
            case 8: {
                return LayoutProto.LayoutType.BUTTON;
            }
            case 9: {
                return LayoutProto.LayoutType.SPACER;
            }
            case 10: {
                return LayoutProto.LayoutType.SWITCH;
            }
            case 11: {
                return LayoutProto.LayoutType.ANDROID_REMOTE_VIEWS;
            }
            case 12: {
                return LayoutProto.LayoutType.REMOTE_VIEWS_ROOT;
            }
            case 13: {
                return LayoutProto.LayoutType.IMAGE;
            }
            case 14: {
                return LayoutProto.LayoutType.LINEAR_PROGRESS_INDICATOR;
            }
            case 15: {
                return LayoutProto.LayoutType.CIRCULAR_PROGRESS_INDICATOR;
            }
            case 16: {
                return LayoutProto.LayoutType.LAZY_VERTICAL_GRID;
            }
            case 17: {
                return LayoutProto.LayoutType.VERTICAL_GRID_ITEM;
            }
            case 18: {
                return LayoutProto.LayoutType.RADIO_GROUP;
            }
            case 19: {
                return LayoutProto.LayoutType.RADIO_BUTTON;
            }
            case 20: {
                return LayoutProto.LayoutType.RADIO_ROW;
            }
            case 21: {
                return LayoutProto.LayoutType.RADIO_COLUMN;
            }
            case 22: {
                return LayoutProto.LayoutType.SIZE_BOX;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.glance.appwidget.protobuf.c1
    public final int getNumber() {
        if(this == LayoutProto.LayoutType.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return LayoutProto.LayoutType.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return r.a;
    }

    @Deprecated
    public static LayoutProto.LayoutType valueOf(int v) {
        return LayoutProto.LayoutType.forNumber(v);
    }

    public static LayoutProto.LayoutType valueOf(String s) {
        return (LayoutProto.LayoutType)Enum.valueOf(LayoutProto.LayoutType.class, s);
    }

    public static LayoutProto.LayoutType[] values() {
        return (LayoutProto.LayoutType[])LayoutProto.LayoutType.$VALUES.clone();
    }
}

