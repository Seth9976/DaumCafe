package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class QosTier extends Enum {
    private static final QosTier[] $VALUES;
    public static final enum QosTier DEFAULT;
    public static final enum QosTier FAST_IF_RADIO_AWAKE;
    public static final enum QosTier NEVER;
    public static final enum QosTier UNMETERED_ONLY;
    public static final enum QosTier UNMETERED_OR_DAILY;
    public static final enum QosTier UNRECOGNIZED;
    private final int value;
    private static final SparseArray valueMap;

    static {
        QosTier.DEFAULT = new QosTier("DEFAULT", 0, 0);
        QosTier.UNMETERED_ONLY = new QosTier("UNMETERED_ONLY", 1, 1);
        QosTier.UNMETERED_OR_DAILY = new QosTier("UNMETERED_OR_DAILY", 2, 2);
        QosTier.FAST_IF_RADIO_AWAKE = new QosTier("FAST_IF_RADIO_AWAKE", 3, 3);
        QosTier.NEVER = new QosTier("NEVER", 4, 4);
        QosTier.UNRECOGNIZED = new QosTier("UNRECOGNIZED", 5, -1);
        QosTier.$VALUES = new QosTier[]{QosTier.DEFAULT, QosTier.UNMETERED_ONLY, QosTier.UNMETERED_OR_DAILY, QosTier.FAST_IF_RADIO_AWAKE, QosTier.NEVER, QosTier.UNRECOGNIZED};
        SparseArray sparseArray0 = new SparseArray();
        QosTier.valueMap = sparseArray0;
        sparseArray0.put(0, QosTier.DEFAULT);
        sparseArray0.put(1, QosTier.UNMETERED_ONLY);
        sparseArray0.put(2, QosTier.UNMETERED_OR_DAILY);
        sparseArray0.put(3, QosTier.FAST_IF_RADIO_AWAKE);
        sparseArray0.put(4, QosTier.NEVER);
        sparseArray0.put(-1, QosTier.UNRECOGNIZED);
    }

    private QosTier(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static QosTier forNumber(int v) {
        switch(v) {
            case 0: {
                return QosTier.DEFAULT;
            }
            case 1: {
                return QosTier.UNMETERED_ONLY;
            }
            case 2: {
                return QosTier.UNMETERED_OR_DAILY;
            }
            case 3: {
                return QosTier.FAST_IF_RADIO_AWAKE;
            }
            case 4: {
                return QosTier.NEVER;
            }
            default: {
                return null;
            }
        }
    }

    public final int getNumber() {
        return this.value;
    }

    public static QosTier valueOf(String s) {
        return (QosTier)Enum.valueOf(QosTier.class, s);
    }

    public static QosTier[] values() {
        return (QosTier[])QosTier.$VALUES.clone();
    }
}

