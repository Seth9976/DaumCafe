package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.J1;
import androidx.datastore.preferences.protobuf.K1;
import java.util.Map;

public interface h extends K1 {
    boolean containsPreferences(String arg1);

    @Override  // androidx.datastore.preferences.protobuf.K1
    J1 getDefaultInstanceForType();

    @Deprecated
    Map getPreferences();

    int getPreferencesCount();

    Map getPreferencesMap();

    m getPreferencesOrDefault(String arg1, m arg2);

    m getPreferencesOrThrow(String arg1);

    @Override  // androidx.datastore.preferences.protobuf.K1
    boolean isInitialized();
}

