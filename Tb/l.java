package Tb;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Date;
import kotlin.jvm.internal.A;

public abstract class l {
    public static final Date toDate(LocalDateTime localDateTime0) {
        A.checkNotNullParameter(localDateTime0, "<this>");
        return new Date(localDateTime0.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli());
    }

    public static final Date toDate(OffsetDateTime offsetDateTime0) {
        A.checkNotNullParameter(offsetDateTime0, "<this>");
        return new Date(offsetDateTime0.toInstant().toEpochMilli());
    }
}

