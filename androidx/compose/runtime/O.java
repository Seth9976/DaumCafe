package androidx.compose.runtime;

import U7.a;
import U7.p;
import java.util.List;
import kotlin.coroutines.m;

public interface o {
    public static final n Companion;

    static {
        o.Companion = n.a;
    }

    void apply(Object arg1, p arg2);

    v buildContext();

    default boolean changed(byte b) {
        return ((s)this).changed(b);
    }

    default boolean changed(char c) {
        return ((s)this).changed(c);
    }

    default boolean changed(double f) {
        return ((s)this).changed(f);
    }

    default boolean changed(float f) {
        return ((s)this).changed(f);
    }

    default boolean changed(int v) {
        return ((s)this).changed(v);
    }

    default boolean changed(long v) {
        return ((s)this).changed(v);
    }

    boolean changed(Object arg1);

    default boolean changed(short v) {
        return ((s)this).changed(v);
    }

    default boolean changed(boolean z) {
        return ((s)this).changed(z);
    }

    default boolean changedInstance(Object object0) {
        return ((s)this).changed(object0);
    }

    void collectParameterInformation();

    Object consume(B arg1);

    void createNode(a arg1);

    void deactivateToEndGroup(boolean arg1);

    void disableReusing();

    void disableSourceInformation();

    void enableReusing();

    void endDefaults();

    void endMovableGroup();

    void endNode();

    void endProvider();

    void endProviders();

    void endReplaceGroup();

    void endReplaceableGroup();

    u1 endRestartGroup();

    void endReusableGroup();

    void endToMarker(int arg1);

    f getApplier();

    static void getApplier$annotations() {
    }

    m getApplyCoroutineContext();

    static void getApplyCoroutineContext$annotations() {
    }

    N getComposition();

    androidx.compose.runtime.tooling.a getCompositionData();

    int getCompoundKeyHash();

    static void getCompoundKeyHash$annotations() {
    }

    F getCurrentCompositionLocalMap();

    int getCurrentMarker();

    static void getCurrentMarker$annotations() {
    }

    boolean getDefaultsInvalid();

    static void getDefaultsInvalid$annotations() {
    }

    boolean getInserting();

    static void getInserting$annotations() {
    }

    b1 getRecomposeScope();

    static void getRecomposeScope$annotations() {
    }

    Object getRecomposeScopeIdentity();

    static void getRecomposeScopeIdentity$annotations() {
    }

    boolean getSkipping();

    static void getSkipping$annotations() {
    }

    void insertMovableContent(v0 arg1, Object arg2);

    void insertMovableContentReferences(List arg1);

    Object joinKey(Object arg1, Object arg2);

    void recordSideEffect(a arg1);

    void recordUsed(b1 arg1);

    Object rememberedValue();

    void skipCurrentGroup();

    void skipToGroupEnd();

    void sourceInformation(String arg1);

    void sourceInformationMarkerEnd();

    void sourceInformationMarkerStart(int arg1, String arg2);

    void startDefaults();

    void startMovableGroup(int arg1, Object arg2);

    void startNode();

    void startProvider(a1 arg1);

    void startProviders(a1[] arg1);

    void startReplaceGroup(int arg1);

    void startReplaceableGroup(int arg1);

    o startRestartGroup(int arg1);

    void startReusableGroup(int arg1, Object arg2);

    void startReusableNode();

    void updateRememberedValue(Object arg1);

    void useNode();
}

