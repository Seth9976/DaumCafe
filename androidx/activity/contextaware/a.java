package androidx.activity.contextaware;

import android.content.Context;

public interface a {
    void addOnContextAvailableListener(d arg1);

    Context peekAvailableContext();

    void removeOnContextAvailableListener(d arg1);
}

