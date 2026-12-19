package com.glace.block.custom;

public record TNTSettings(float power, int fuse, boolean breaksBlocks, float damageMultiplier, float knockbackMultiplier, boolean autoIgnite, float bounciness) {
    public static final TNTSettings DEFAULT = new TNTSettings(4, 80, true, 1, 1, false, 0f);
}
