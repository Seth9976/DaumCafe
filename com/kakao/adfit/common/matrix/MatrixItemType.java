package com.kakao.adfit.common.matrix;

import com.kakao.adfit.n.r;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@r
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000E\n\u0002\b\u000E\b\u0087\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/adfit/common/matrix/MatrixItemType;", "", "", "a", "Ljava/lang/String;", "getItemType", "()Ljava/lang/String;", "itemType", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "Session", "Event", "Attachment", "Transaction", "Unknown", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class MatrixItemType extends Enum {
    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }
    }

    public static final enum MatrixItemType Attachment;
    public static final a Companion;
    public static final enum MatrixItemType Event;
    public static final enum MatrixItemType Session;
    public static final enum MatrixItemType Transaction;
    public static final enum MatrixItemType Unknown;
    private final String a;
    private static final MatrixItemType[] b;

    static {
        MatrixItemType.Session = new MatrixItemType("Session", 0, "session");
        MatrixItemType.Event = new MatrixItemType("Event", 1, "event");
        MatrixItemType.Attachment = new MatrixItemType("Attachment", 2, "attachment");
        MatrixItemType.Transaction = new MatrixItemType("Transaction", 3, "transaction");
        MatrixItemType.Unknown = new MatrixItemType("Unknown", 4, "__unknown__");
        MatrixItemType.b = new MatrixItemType[]{MatrixItemType.Session, MatrixItemType.Event, MatrixItemType.Attachment, MatrixItemType.Transaction, MatrixItemType.Unknown};
        MatrixItemType.Companion = new a(null);
    }

    private MatrixItemType(String s, int v, String s1) {
        super(s, v);
        this.a = s1;
    }

    private static final MatrixItemType[] a() [...] // Inlined contents

    public final String getItemType() {
        return this.a;
    }

    public static MatrixItemType valueOf(String s) {
        return (MatrixItemType)Enum.valueOf(MatrixItemType.class, s);
    }

    public static MatrixItemType[] values() {
        return (MatrixItemType[])MatrixItemType.b.clone();
    }
}

