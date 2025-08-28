package kotlin.enums;

import kotlin.NotImplementedError;
import kotlin.jvm.internal.A;

public abstract class b {
    public static final a enumEntries() {
        throw new NotImplementedError(null, 1, null);
    }

    public static final a enumEntries(U7.a a0) {
        A.checkNotNullParameter(a0, "entriesProvider");
        return new EnumEntriesList(((Enum[])a0.invoke()));
    }

    public static final a enumEntries(Enum[] arr_enum) [...] // Inlined contents
}

