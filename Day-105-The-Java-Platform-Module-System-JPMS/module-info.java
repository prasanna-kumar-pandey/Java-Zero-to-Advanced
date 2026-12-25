// Day 105 · The Java Platform Module System (JPMS) — A module descriptor
module com.grid.app {
    requires java.logging;          // a JDK module we depend on
    exports com.grid.app;           // the only package visible to other modules
}
