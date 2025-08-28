package com.google.android.exoplayer2.util;

import java.io.IOException;

public class PriorityTaskManager.PriorityTooLowException extends IOException {
    public PriorityTaskManager.PriorityTooLowException(int v, int v1) {
        super("Priority too low [priority=" + v + ", highest=" + v1 + "]");
    }
}

