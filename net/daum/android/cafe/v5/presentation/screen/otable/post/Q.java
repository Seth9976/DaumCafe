package net.daum.android.cafe.v5.presentation.screen.otable.post;

import com.google.common.base.z;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.WriterSuspendStatus;

public final class q {
    public static final int $stable;
    public final boolean a;
    public final WriterSuspendStatus b;
    public final boolean c;

    public q(boolean z, WriterSuspendStatus writerSuspendStatus0, boolean z1) {
        A.checkNotNullParameter(writerSuspendStatus0, "commentWriterSuspended");
        super();
        this.a = z;
        this.b = writerSuspendStatus0;
        this.c = z1;
    }

    public final boolean component1() {
        return this.a;
    }

    public final WriterSuspendStatus component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final q copy(boolean z, WriterSuspendStatus writerSuspendStatus0, boolean z1) {
        A.checkNotNullParameter(writerSuspendStatus0, "commentWriterSuspended");
        return new q(z, writerSuspendStatus0, z1);
    }

    public static q copy$default(q q0, boolean z, WriterSuspendStatus writerSuspendStatus0, boolean z1, int v, Object object0) {
        if((v & 1) != 0) {
            z = q0.a;
        }
        if((v & 2) != 0) {
            writerSuspendStatus0 = q0.b;
        }
        if((v & 4) != 0) {
            z1 = q0.c;
        }
        return q0.copy(z, writerSuspendStatus0, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q)) {
            return false;
        }
        if(this.a != ((q)object0).a) {
            return false;
        }
        return this.b == ((q)object0).b ? this.c == ((q)object0).c : false;
    }

    public final WriterSuspendStatus getCommentWriterSuspended() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() + Boolean.hashCode(this.a) * 0x1F) * 0x1F;
    }

    public final boolean isMyComment() {
        return this.c;
    }

    public final boolean isTableCreator() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("OtableCommentMenuAuthParam(isTableCreator=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", commentWriterSuspended=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", isMyComment=");
        return z.l(stringBuilder0, this.c, ")");
    }
}

