package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087@\u0018\u0000 \u001E*\u0006\b\u0000\u0010\u0001 \u00012\u00060\u0002j\u0002`\u0003:\u0002\u001E\u001FB\u0013\b\u0001\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0010\u001A\u0004\u0018\u00018\u0000H\u0087\b¢\u0006\u0004\b\u0011\u0010\u0007J\u000F\u0010\u0012\u001A\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000F\u0010\u0016\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001A\u001A\u00020\u000B2\b\u0010\u001B\u001A\u0004\u0018\u00010\u0005HÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001R\u0018\u0010\u0004\u001A\u0004\u0018\u00010\u00058\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\tR\u0011\u0010\n\u001A\u00020\u000B8F¢\u0006\u0006\u001A\u0004\b\f\u0010\rR\u0011\u0010\u000E\u001A\u00020\u000B8F¢\u0006\u0006\u001A\u0004\b\u000F\u0010\r\u0088\u0001\u0004\u0092\u0001\u0004\u0018\u00010\u0005¨\u0006 "}, d2 = {"Lkotlin/Result;", "T", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "value", "", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "getValue$annotations", "()V", "isSuccess", "", "isSuccess-impl", "(Ljava/lang/Object;)Z", "isFailure", "isFailure-impl", "getOrNull", "getOrNull-impl", "exceptionOrNull", "", "exceptionOrNull-impl", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "equals", "other", "hashCode", "", "Companion", "Failure", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Result implements Serializable {
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001A\u00020\b2\b\u0010\t\u001A\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000B\u001A\u00020\fH\u0016J\b\u0010\r\u001A\u00020\u000EH\u0016R\u0010\u0010\u0003\u001A\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000F"}, d2 = {"Lkotlin/Result$Failure;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "exception", "", "<init>", "(Ljava/lang/Throwable;)V", "equals", "", "other", "", "hashCode", "", "toString", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Failure implements Serializable {
        public final Throwable exception;

        public Failure(Throwable throwable0) {
            A.checkNotNullParameter(throwable0, "exception");
            super();
            this.exception = throwable0;
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return object0 instanceof Failure && A.areEqual(this.exception, ((Failure)object0).exception);
        }

        @Override
        public int hashCode() {
            return this.exception.hashCode();
        }

        @Override
        public String toString() {
            return "Failure(" + this.exception + ')';
        }
    }

    public static final q Companion;
    private final Object value;

    static {
        Result.Companion = new q(null);
    }

    private Result(Object object0) {
        super();
        this.value = object0;
    }

    public static final Result box-impl(Object object0) {
        return new Result(object0);
    }

    public static Object constructor-impl(Object object0) [...] // Inlined contents

    @Override
    public boolean equals(Object object0) {
        return Result.equals-impl(this.value, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(Object object0, Object object1) {
        return object1 instanceof Result ? A.areEqual(object0, ((Result)object1).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    // 去混淆评级： 低(20)
    public static final Throwable exceptionOrNull-impl(Object object0) {
        return object0 instanceof Failure ? ((Failure)object0).exception : null;
    }

    // 去混淆评级： 低(20)
    private static final Object getOrNull-impl(Object object0) {
        return Result.isFailure-impl(object0) ? null : object0;
    }

    public static void getValue$annotations() {
    }

    @Override
    public int hashCode() {
        return Result.hashCode-impl(this.value);
    }

    public static int hashCode-impl(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }

    public static final boolean isFailure-impl(Object object0) {
        return object0 instanceof Failure;
    }

    public static final boolean isSuccess-impl(Object object0) {
        return !(object0 instanceof Failure);
    }

    @Override
    public String toString() {
        return Result.toString-impl(this.value);
    }

    // 去混淆评级： 低(20)
    public static String toString-impl(Object object0) {
        return object0 instanceof Failure ? ((Failure)object0).toString() : "Success(" + object0 + ')';
    }

    public final Object unbox-impl() {
        return this.value;
    }
}

