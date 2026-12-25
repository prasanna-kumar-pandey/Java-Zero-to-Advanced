// Day 105 · The Java Platform Module System (JPMS) — A class in an internal package (not exported)
package com.grid.internal;

public class Calibration {                  // public, but hidden outside the module because the package is not exported
    public static double correct(double raw) { return raw * 0.9975 + 0.12; }
}
