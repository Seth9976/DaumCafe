package androidx.recyclerview.widget;

public interface a {
    z1 findViewHolder(int arg1);

    void markViewHoldersUpdated(int arg1, int arg2, Object arg3);

    void offsetPositionsForAdd(int arg1, int arg2);

    void offsetPositionsForMove(int arg1, int arg2);

    void offsetPositionsForRemovingInvisible(int arg1, int arg2);

    void offsetPositionsForRemovingLaidOutOrNewView(int arg1, int arg2);

    void onDispatchFirstPass(b arg1);

    void onDispatchSecondPass(b arg1);
}

