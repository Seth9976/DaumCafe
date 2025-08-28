package androidx.compose.foundation.gestures;

public final class b implements a {
    public Object a;
    public Object b;
    public float c;
    public final AnchoredDraggableState d;

    public b(AnchoredDraggableState anchoredDraggableState0) {
        super();
        this.d = anchoredDraggableState0;
        this.c = NaNf;
    }

    @Override  // androidx.compose.foundation.gestures.a
    public void dragTo(float f, float f1) {
        float f2 = this.d.getOffset();
        AnchoredDraggableState.access$setOffset(this.d, f);
        AnchoredDraggableState.access$setLastVelocity(this.d, f1);
        if(Float.isNaN(f2)) {
            return;
        }
        this.updateIfNeeded(f >= f2);
    }

    public final float getDistance() {
        return this.c;
    }

    public final Object getLeftBound() {
        return this.a;
    }

    public final Object getRightBound() {
        return this.b;
    }

    public final void setDistance(float f) {
        this.c = f;
    }

    public final void setLeftBound(Object object0) {
        this.a = object0;
    }

    public final void setRightBound(Object object0) {
        this.b = object0;
    }

    public final void updateBounds(boolean z) {
        AnchoredDraggableState anchoredDraggableState0 = this.d;
        float f = ((F)anchoredDraggableState0.getAnchors()).positionOf(anchoredDraggableState0.getCurrentValue());
        if(anchoredDraggableState0.getOffset() == f) {
            float f1 = anchoredDraggableState0.getOffset();
            Object object0 = ((F)anchoredDraggableState0.getAnchors()).closestAnchor(f1 + (z ? 1.0f : -1.0f), z);
            if(object0 == null) {
                object0 = anchoredDraggableState0.getCurrentValue();
            }
            if(z) {
                this.a = anchoredDraggableState0.getCurrentValue();
                this.b = object0;
            }
            else {
                this.a = object0;
                this.b = anchoredDraggableState0.getCurrentValue();
            }
        }
        else {
            Object object1 = ((F)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset(), false);
            if(object1 == null) {
                object1 = anchoredDraggableState0.getCurrentValue();
            }
            Object object2 = ((F)anchoredDraggableState0.getAnchors()).closestAnchor(anchoredDraggableState0.getOffset(), true);
            if(object2 == null) {
                object2 = anchoredDraggableState0.getCurrentValue();
            }
            this.a = object1;
            this.b = object2;
        }
        A a0 = anchoredDraggableState0.getAnchors();
        Object object3 = this.a;
        kotlin.jvm.internal.A.checkNotNull(object3);
        float f2 = ((F)a0).positionOf(object3);
        A a1 = anchoredDraggableState0.getAnchors();
        Object object4 = this.b;
        kotlin.jvm.internal.A.checkNotNull(object4);
        this.c = Math.abs(f2 - ((F)a1).positionOf(object4));
    }

    public final void updateIfNeeded(boolean z) {
        this.updateBounds(z);
        AnchoredDraggableState anchoredDraggableState0 = this.d;
        if(Math.abs(anchoredDraggableState0.getOffset() - ((F)anchoredDraggableState0.getAnchors()).positionOf(anchoredDraggableState0.getCurrentValue())) >= this.c / 2.0f) {
            Object object0 = z ? this.b : this.a;
            if(object0 == null) {
                object0 = anchoredDraggableState0.getCurrentValue();
            }
            if(((Boolean)anchoredDraggableState0.getConfirmValueChange$foundation_release().invoke(object0)).booleanValue()) {
                AnchoredDraggableState.access$setCurrentValue(anchoredDraggableState0, object0);
            }
        }
    }
}

