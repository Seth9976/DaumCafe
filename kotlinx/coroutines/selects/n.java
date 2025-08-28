package kotlinx.coroutines.selects;

import kotlin.coroutines.m;
import kotlinx.coroutines.l0;

public interface n {
    void disposeOnCompletion(l0 arg1);

    m getContext();

    void selectInRegistrationPhase(Object arg1);

    boolean trySelect(Object arg1, Object arg2);
}

