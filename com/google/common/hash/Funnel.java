package com.google.common.hash;

import java.io.Serializable;

public interface Funnel extends Serializable {
    void funnel(Object arg1, U arg2);
}

