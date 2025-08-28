package kotlinx.serialization;

import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001D\b\u0016\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0002\u0010\u0006B\u0017\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0002\u0010\bB\u000F\b\u0011\u0012\u0006\u0010\u0007\u001A\u00020\u0004¢\u0006\u0002\u0010\tB\'\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lkotlinx/serialization/MissingFieldException;", "Lkotlinx/serialization/SerializationException;", "missingFields", "", "", "serialName", "(Ljava/util/List;Ljava/lang/String;)V", "missingField", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "message", "cause", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Throwable;)V", "getMissingFields", "()Ljava/util/List;", "kotlinx-serialization-core"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MissingFieldException extends SerializationException {
    private final List missingFields;

    public MissingFieldException(String s) {
        A.checkNotNullParameter(s, "missingField");
        this(f0.listOf(s), "Field \'" + s + "\' is required, but it was missing", null);
    }

    public MissingFieldException(String s, String s1) {
        A.checkNotNullParameter(s, "missingField");
        A.checkNotNullParameter(s1, "serialName");
        this(f0.listOf(s), "Field \'" + s + "\' is required for type with serial name \'" + s1 + "\', but it was missing", null);
    }

    public MissingFieldException(List list0, String s) {
        A.checkNotNullParameter(list0, "missingFields");
        A.checkNotNullParameter(s, "serialName");
        this(list0, (list0.size() == 1 ? a.t(new StringBuilder("Field \'"), ((String)list0.get(0)), "\' is required for type with serial name \'", s, "\', but it was missing") : "Fields " + list0 + " are required for type with serial name \'" + s + "\', but they were missing"), null);
    }

    public MissingFieldException(List list0, String s, Throwable throwable0) {
        A.checkNotNullParameter(list0, "missingFields");
        super(s, throwable0);
        this.missingFields = list0;
    }

    public final List getMissingFields() {
        return this.missingFields;
    }
}

