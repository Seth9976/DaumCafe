package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.J1;
import androidx.datastore.preferences.protobuf.K1;

public interface n extends K1 {
    boolean getBoolean();

    ByteString getBytes();

    @Override  // androidx.datastore.preferences.protobuf.K1
    J1 getDefaultInstanceForType();

    double getDouble();

    float getFloat();

    int getInteger();

    long getLong();

    String getString();

    ByteString getStringBytes();

    j getStringSet();

    PreferencesProto.Value.ValueCase getValueCase();

    boolean hasBoolean();

    boolean hasBytes();

    boolean hasDouble();

    boolean hasFloat();

    boolean hasInteger();

    boolean hasLong();

    boolean hasString();

    boolean hasStringSet();

    @Override  // androidx.datastore.preferences.protobuf.K1
    boolean isInitialized();
}

