package com.google.common.collect;

public final class H3 implements B3 {
    public static final H3 a;

    static {
        H3.a = new H3();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.collect.B3
    public A3 copy(Segment mapMakerInternalMap$Segment0, A3 a30, A3 a31) {
        return this.copy(((StrongKeyStrongValueSegment)mapMakerInternalMap$Segment0), ((I3)a30), ((I3)a31));
    }

    public I3 copy(StrongKeyStrongValueSegment mapMakerInternalMap$StrongKeyStrongValueSegment0, I3 i30, I3 i31) {
        I3 i32 = new I3(i30.b, i30.c, i31);
        i32.e = i30.e;
        return i32;
    }

    @Override  // com.google.common.collect.B3
    public Strength keyStrength() {
        return Strength.STRONG;
    }

    @Override  // com.google.common.collect.B3
    public A3 newEntry(Segment mapMakerInternalMap$Segment0, Object object0, int v, A3 a30) {
        return this.newEntry(((StrongKeyStrongValueSegment)mapMakerInternalMap$Segment0), object0, v, ((I3)a30));
    }

    public I3 newEntry(StrongKeyStrongValueSegment mapMakerInternalMap$StrongKeyStrongValueSegment0, Object object0, int v, I3 i30) {
        return new I3(object0, v, i30);
    }

    @Override  // com.google.common.collect.B3
    public Segment newSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
        return this.newSegment(mapMakerInternalMap0, v, v1);
    }

    public StrongKeyStrongValueSegment newSegment(MapMakerInternalMap mapMakerInternalMap0, int v, int v1) {
        return new StrongKeyStrongValueSegment(mapMakerInternalMap0, v, v1);
    }

    @Override  // com.google.common.collect.B3
    public void setValue(Segment mapMakerInternalMap$Segment0, A3 a30, Object object0) {
        this.setValue(((StrongKeyStrongValueSegment)mapMakerInternalMap$Segment0), ((I3)a30), object0);
    }

    public void setValue(StrongKeyStrongValueSegment mapMakerInternalMap$StrongKeyStrongValueSegment0, I3 i30, Object object0) {
        i30.e = object0;
    }

    @Override  // com.google.common.collect.B3
    public Strength valueStrength() {
        return Strength.STRONG;
    }
}

