package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.J1;
import androidx.datastore.preferences.protobuf.K1;
import java.util.List;

public interface k extends K1 {
    @Override  // androidx.datastore.preferences.protobuf.K1
    J1 getDefaultInstanceForType();

    String getStrings(int arg1);

    ByteString getStringsBytes(int arg1);

    int getStringsCount();

    List getStringsList();

    @Override  // androidx.datastore.preferences.protobuf.K1
    boolean isInitialized();
}

