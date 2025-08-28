package com.google.firebase.sessions;

import X5.g;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001A\u0010\u0004\u001A\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001A\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000F¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/sessions/DataCollectionState;", "", "LX5/g;", "", "number", "<init>", "(Ljava/lang/String;II)V", "I", "getNumber", "()I", "COLLECTION_UNKNOWN", "COLLECTION_SDK_NOT_INSTALLED", "COLLECTION_ENABLED", "COLLECTION_DISABLED", "COLLECTION_DISABLED_REMOTE", "COLLECTION_SAMPLED", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class DataCollectionState extends Enum implements g {
    private static final DataCollectionState[] $VALUES;
    public static final enum DataCollectionState COLLECTION_DISABLED;
    public static final enum DataCollectionState COLLECTION_DISABLED_REMOTE;
    public static final enum DataCollectionState COLLECTION_ENABLED;
    public static final enum DataCollectionState COLLECTION_SAMPLED;
    public static final enum DataCollectionState COLLECTION_SDK_NOT_INSTALLED;
    public static final enum DataCollectionState COLLECTION_UNKNOWN;
    private final int number;

    private static final DataCollectionState[] $values() [...] // Inlined contents

    static {
        DataCollectionState.COLLECTION_UNKNOWN = new DataCollectionState("COLLECTION_UNKNOWN", 0, 0);
        DataCollectionState.COLLECTION_SDK_NOT_INSTALLED = new DataCollectionState("COLLECTION_SDK_NOT_INSTALLED", 1, 1);
        DataCollectionState.COLLECTION_ENABLED = new DataCollectionState("COLLECTION_ENABLED", 2, 2);
        DataCollectionState.COLLECTION_DISABLED = new DataCollectionState("COLLECTION_DISABLED", 3, 3);
        DataCollectionState.COLLECTION_DISABLED_REMOTE = new DataCollectionState("COLLECTION_DISABLED_REMOTE", 4, 4);
        DataCollectionState.COLLECTION_SAMPLED = new DataCollectionState("COLLECTION_SAMPLED", 5, 5);
        DataCollectionState.$VALUES = new DataCollectionState[]{DataCollectionState.COLLECTION_UNKNOWN, DataCollectionState.COLLECTION_SDK_NOT_INSTALLED, DataCollectionState.COLLECTION_ENABLED, DataCollectionState.COLLECTION_DISABLED, DataCollectionState.COLLECTION_DISABLED_REMOTE, DataCollectionState.COLLECTION_SAMPLED};
    }

    private DataCollectionState(String s, int v, int v1) {
        super(s, v);
        this.number = v1;
    }

    @Override  // X5.g
    public int getNumber() {
        return this.number;
    }

    public static DataCollectionState valueOf(String s) {
        return (DataCollectionState)Enum.valueOf(DataCollectionState.class, s);
    }

    public static DataCollectionState[] values() {
        return (DataCollectionState[])DataCollectionState.$VALUES.clone();
    }
}

