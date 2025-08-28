package b1;

import androidx.glance.appwidget.protobuf.J1;
import androidx.glance.appwidget.protobuf.K1;
import java.util.List;

public interface j extends K1 {
    @Override  // androidx.glance.appwidget.protobuf.K1
    J1 getDefaultInstanceForType();

    l getLayout(int arg1);

    int getLayoutCount();

    List getLayoutList();

    int getNextIndex();

    @Override  // androidx.glance.appwidget.protobuf.K1
    boolean isInitialized();
}

