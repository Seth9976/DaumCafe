package b1;

import androidx.glance.appwidget.proto.LayoutProto.ContentScale;
import androidx.glance.appwidget.proto.LayoutProto.DimensionType;
import androidx.glance.appwidget.proto.LayoutProto.HorizontalAlignment;
import androidx.glance.appwidget.proto.LayoutProto.LayoutType;
import androidx.glance.appwidget.proto.LayoutProto.NodeIdentity;
import androidx.glance.appwidget.proto.LayoutProto.VerticalAlignment;
import androidx.glance.appwidget.protobuf.J1;
import androidx.glance.appwidget.protobuf.K1;
import java.util.List;

public interface p extends K1 {
    o getChildren(int arg1);

    int getChildrenCount();

    List getChildrenList();

    @Override  // androidx.glance.appwidget.protobuf.K1
    J1 getDefaultInstanceForType();

    boolean getHasAction();

    boolean getHasImageColorFilter();

    boolean getHasImageDescription();

    LayoutProto.DimensionType getHeight();

    int getHeightValue();

    LayoutProto.HorizontalAlignment getHorizontalAlignment();

    int getHorizontalAlignmentValue();

    LayoutProto.NodeIdentity getIdentity();

    int getIdentityValue();

    LayoutProto.ContentScale getImageScale();

    int getImageScaleValue();

    LayoutProto.LayoutType getType();

    int getTypeValue();

    LayoutProto.VerticalAlignment getVerticalAlignment();

    int getVerticalAlignmentValue();

    LayoutProto.DimensionType getWidth();

    int getWidthValue();

    @Override  // androidx.glance.appwidget.protobuf.K1
    boolean isInitialized();
}

