package b1;

import androidx.glance.appwidget.proto.LayoutProto.ContentScale;
import androidx.glance.appwidget.proto.LayoutProto.DimensionType;
import androidx.glance.appwidget.proto.LayoutProto.HorizontalAlignment;
import androidx.glance.appwidget.proto.LayoutProto.LayoutType;
import androidx.glance.appwidget.proto.LayoutProto.NodeIdentity;
import androidx.glance.appwidget.proto.LayoutProto.VerticalAlignment;
import androidx.glance.appwidget.protobuf.S0;
import java.util.Collections;
import java.util.List;

public final class n extends S0 implements p {
    public n addAllChildren(Iterable iterable0) {
        this.c();
        o.V(((o)this.c), iterable0);
        return this;
    }

    public n addChildren(int v, n n0) {
        this.c();
        o.U(((o)this.c), v, ((o)n0.build()));
        return this;
    }

    public n addChildren(int v, o o0) {
        this.c();
        o.U(((o)this.c), v, o0);
        return this;
    }

    public n addChildren(n n0) {
        this.c();
        o.T(((o)this.c), ((o)n0.build()));
        return this;
    }

    public n addChildren(o o0) {
        this.c();
        o.T(((o)this.c), o0);
        return this;
    }

    public n clearChildren() {
        this.c();
        o.W(((o)this.c));
        return this;
    }

    public n clearHasAction() {
        this.c();
        o.R(((o)this.c));
        return this;
    }

    public n clearHasImageColorFilter() {
        this.c();
        o.b0(((o)this.c));
        return this;
    }

    public n clearHasImageDescription() {
        this.c();
        o.Z(((o)this.c));
        return this;
    }

    public n clearHeight() {
        this.c();
        o.D(((o)this.c));
        return this;
    }

    public n clearHorizontalAlignment() {
        this.c();
        o.G(((o)this.c));
        return this;
    }

    public n clearIdentity() {
        this.c();
        o.P(((o)this.c));
        return this;
    }

    public n clearImageScale() {
        this.c();
        o.M(((o)this.c));
        return this;
    }

    public n clearType() {
        this.c();
        o.x(((o)this.c));
        return this;
    }

    public n clearVerticalAlignment() {
        this.c();
        o.J(((o)this.c));
        return this;
    }

    public n clearWidth() {
        this.c();
        o.A(((o)this.c));
        return this;
    }

    @Override  // b1.p
    public o getChildren(int v) {
        return ((o)this.c).getChildren(v);
    }

    @Override  // b1.p
    public int getChildrenCount() {
        return ((o)this.c).getChildrenCount();
    }

    @Override  // b1.p
    public List getChildrenList() {
        return Collections.unmodifiableList(((o)this.c).getChildrenList());
    }

    @Override  // b1.p
    public boolean getHasAction() {
        return ((o)this.c).getHasAction();
    }

    @Override  // b1.p
    public boolean getHasImageColorFilter() {
        return ((o)this.c).getHasImageColorFilter();
    }

    @Override  // b1.p
    public boolean getHasImageDescription() {
        return ((o)this.c).getHasImageDescription();
    }

    @Override  // b1.p
    public LayoutProto.DimensionType getHeight() {
        return ((o)this.c).getHeight();
    }

    @Override  // b1.p
    public int getHeightValue() {
        return ((o)this.c).getHeightValue();
    }

    @Override  // b1.p
    public LayoutProto.HorizontalAlignment getHorizontalAlignment() {
        return ((o)this.c).getHorizontalAlignment();
    }

    @Override  // b1.p
    public int getHorizontalAlignmentValue() {
        return ((o)this.c).getHorizontalAlignmentValue();
    }

    @Override  // b1.p
    public LayoutProto.NodeIdentity getIdentity() {
        return ((o)this.c).getIdentity();
    }

    @Override  // b1.p
    public int getIdentityValue() {
        return ((o)this.c).getIdentityValue();
    }

    @Override  // b1.p
    public LayoutProto.ContentScale getImageScale() {
        return ((o)this.c).getImageScale();
    }

    @Override  // b1.p
    public int getImageScaleValue() {
        return ((o)this.c).getImageScaleValue();
    }

    @Override  // b1.p
    public LayoutProto.LayoutType getType() {
        return ((o)this.c).getType();
    }

    @Override  // b1.p
    public int getTypeValue() {
        return ((o)this.c).getTypeValue();
    }

    @Override  // b1.p
    public LayoutProto.VerticalAlignment getVerticalAlignment() {
        return ((o)this.c).getVerticalAlignment();
    }

    @Override  // b1.p
    public int getVerticalAlignmentValue() {
        return ((o)this.c).getVerticalAlignmentValue();
    }

    @Override  // b1.p
    public LayoutProto.DimensionType getWidth() {
        return ((o)this.c).getWidth();
    }

    @Override  // b1.p
    public int getWidthValue() {
        return ((o)this.c).getWidthValue();
    }

    public n removeChildren(int v) {
        this.c();
        o.X(v, ((o)this.c));
        return this;
    }

    public n setChildren(int v, n n0) {
        this.c();
        o.S(((o)this.c), v, ((o)n0.build()));
        return this;
    }

    public n setChildren(int v, o o0) {
        this.c();
        o.S(((o)this.c), v, o0);
        return this;
    }

    public n setHasAction(boolean z) {
        this.c();
        o.Q(((o)this.c), z);
        return this;
    }

    public n setHasImageColorFilter(boolean z) {
        this.c();
        o.a0(((o)this.c), z);
        return this;
    }

    public n setHasImageDescription(boolean z) {
        this.c();
        o.Y(((o)this.c), z);
        return this;
    }

    public n setHeight(LayoutProto.DimensionType layoutProto$DimensionType0) {
        this.c();
        o.C(((o)this.c), layoutProto$DimensionType0);
        return this;
    }

    public n setHeightValue(int v) {
        this.c();
        o.B(v, ((o)this.c));
        return this;
    }

    public n setHorizontalAlignment(LayoutProto.HorizontalAlignment layoutProto$HorizontalAlignment0) {
        this.c();
        o.F(((o)this.c), layoutProto$HorizontalAlignment0);
        return this;
    }

    public n setHorizontalAlignmentValue(int v) {
        this.c();
        o.E(v, ((o)this.c));
        return this;
    }

    public n setIdentity(LayoutProto.NodeIdentity layoutProto$NodeIdentity0) {
        this.c();
        o.O(((o)this.c), layoutProto$NodeIdentity0);
        return this;
    }

    public n setIdentityValue(int v) {
        this.c();
        o.N(v, ((o)this.c));
        return this;
    }

    public n setImageScale(LayoutProto.ContentScale layoutProto$ContentScale0) {
        this.c();
        o.L(((o)this.c), layoutProto$ContentScale0);
        return this;
    }

    public n setImageScaleValue(int v) {
        this.c();
        o.K(v, ((o)this.c));
        return this;
    }

    public n setType(LayoutProto.LayoutType layoutProto$LayoutType0) {
        this.c();
        o.w(((o)this.c), layoutProto$LayoutType0);
        return this;
    }

    public n setTypeValue(int v) {
        this.c();
        o.v(v, ((o)this.c));
        return this;
    }

    public n setVerticalAlignment(LayoutProto.VerticalAlignment layoutProto$VerticalAlignment0) {
        this.c();
        o.I(((o)this.c), layoutProto$VerticalAlignment0);
        return this;
    }

    public n setVerticalAlignmentValue(int v) {
        this.c();
        o.H(v, ((o)this.c));
        return this;
    }

    public n setWidth(LayoutProto.DimensionType layoutProto$DimensionType0) {
        this.c();
        o.z(((o)this.c), layoutProto$DimensionType0);
        return this;
    }

    public n setWidthValue(int v) {
        this.c();
        o.y(v, ((o)this.c));
        return this;
    }
}

