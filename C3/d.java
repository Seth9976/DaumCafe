package c3;

import com.google.android.datatransport.Priority;

public abstract class d {
    public d() {
        super();
    }

    public abstract Integer getCode();

    public abstract Object getPayload();

    public abstract Priority getPriority();

    public abstract e getProductData();

    public static d ofData(int v, Object object0) {
        return new a(v, object0, Priority.DEFAULT, null);
    }

    public static d ofData(int v, Object object0, e e0) {
        return new a(v, object0, Priority.DEFAULT, e0);
    }

    public static d ofData(Object object0) {
        return new a(null, object0, Priority.DEFAULT, null);
    }

    public static d ofData(Object object0, e e0) {
        return new a(null, object0, Priority.DEFAULT, e0);
    }

    public static d ofTelemetry(int v, Object object0) {
        return new a(v, object0, Priority.VERY_LOW, null);
    }

    public static d ofTelemetry(int v, Object object0, e e0) {
        return new a(v, object0, Priority.VERY_LOW, e0);
    }

    public static d ofTelemetry(Object object0) {
        return new a(null, object0, Priority.VERY_LOW, null);
    }

    public static d ofTelemetry(Object object0, e e0) {
        return new a(null, object0, Priority.VERY_LOW, e0);
    }

    public static d ofUrgent(int v, Object object0) {
        return new a(v, object0, Priority.HIGHEST, null);
    }

    public static d ofUrgent(int v, Object object0, e e0) {
        return new a(v, object0, Priority.HIGHEST, e0);
    }

    public static d ofUrgent(Object object0) {
        return new a(null, object0, Priority.HIGHEST, null);
    }

    public static d ofUrgent(Object object0, e e0) {
        return new a(null, object0, Priority.HIGHEST, e0);
    }
}

