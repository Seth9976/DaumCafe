package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.lang.reflect.Field;

public final class GeneratedMessageLite.SerializedForm implements Serializable {
    private final byte[] asBytes;
    private final Class messageClass;
    private final String messageClassName;
    private static final long serialVersionUID;

    public GeneratedMessageLite.SerializedForm(J1 j10) {
        super();
        this.messageClass = j10.getClass();
        this.messageClassName = j10.getClass().getName();
        this.asBytes = ((c)j10).toByteArray();
    }

    public static GeneratedMessageLite.SerializedForm of(J1 j10) {
        return new GeneratedMessageLite.SerializedForm(j10);
    }

    public Object readResolve() {
        try {
            Field field0 = this.resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
            field0.setAccessible(true);
            return ((S0)((b)((J1)field0.get(null)).newBuilderForType()).mergeFrom(this.asBytes)).buildPartial();
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new RuntimeException("Unable to find proto buffer class: " + this.messageClassName, classNotFoundException0);
        }
        catch(NoSuchFieldException noSuchFieldException0) {
            throw new RuntimeException("Unable to find DEFAULT_INSTANCE in " + this.messageClassName, noSuchFieldException0);
        }
        catch(SecurityException securityException0) {
            throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.messageClassName, securityException0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("Unable to call parsePartialFrom", illegalAccessException0);
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw new RuntimeException("Unable to understand proto buffer", invalidProtocolBufferException0);
        }
    }

    private Class resolveMessageClass() {
        return this.messageClass == null ? Class.forName(this.messageClassName) : this.messageClass;
    }
}

