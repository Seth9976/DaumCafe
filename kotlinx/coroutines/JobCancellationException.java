package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u0003B!\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BJ\u000F\u0010\f\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000E\u001A\u0004\u0018\u00010\u0000H\u0016¢\u0006\u0004\b\u000E\u0010\u000FJ\u000F\u0010\u0010\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001A\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000F\u0010\u0018\u001A\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001A\u00020\b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001A¨\u0006\u001B"}, d2 = {"Lkotlinx/coroutines/JobCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Lkotlinx/coroutines/I;", "", "message", "", "cause", "Lkotlinx/coroutines/N0;", "job", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Lkotlinx/coroutines/N0;)V", "fillInStackTrace", "()Ljava/lang/Throwable;", "createCopy", "()Lkotlinx/coroutines/JobCancellationException;", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlinx/coroutines/N0;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class JobCancellationException extends CancellationException implements I {
    public final transient N0 job;

    public JobCancellationException(String s, Throwable throwable0, N0 n00) {
        super(s);
        this.job = n00;
        if(throwable0 != null) {
            this.initCause(throwable0);
        }
    }

    @Override  // kotlinx.coroutines.I
    public Throwable createCopy() {
        return null;
    }

    public JobCancellationException createCopy() [...] // Inlined contents

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof JobCancellationException && A.areEqual(((JobCancellationException)object0).getMessage(), this.getMessage()) && A.areEqual(((JobCancellationException)object0).job, this.job) && A.areEqual(((JobCancellationException)object0).getCause(), this.getCause());
    }

    @Override
    public Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override
    public int hashCode() {
        String s = this.getMessage();
        A.checkNotNull(s);
        int v = s.hashCode();
        int v1 = this.job.hashCode();
        Throwable throwable0 = this.getCause();
        return throwable0 == null ? (v1 + v * 0x1F) * 0x1F : (v1 + v * 0x1F) * 0x1F + throwable0.hashCode();
    }

    @Override
    public String toString() {
        return super.toString() + "; job=" + this.job;
    }
}

