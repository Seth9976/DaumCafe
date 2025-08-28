package com.bumptech.glide;

public class Registry.NoSourceEncoderAvailableException extends Registry.MissingComponentException {
    public Registry.NoSourceEncoderAvailableException(Class class0) {
        super("Failed to find source encoder for data class: " + class0);
    }
}

