package com.studyplanner.model;

/**
 * Priority based on days until exam.
 * ≤ 7 days  → CRITICAL  (changed from ≤3)
 * ≤ 14 days → HIGH
 * ≤ 21 days → MEDIUM
 * > 21 days → LOW
 */
public enum Priority {
    CRITICAL("Critical", "#ef4444", 4),
    HIGH    ("High",     "#f97316", 3),
    MEDIUM  ("Medium",  "#eab308", 2),
    LOW     ("Low",      "#22c55e", 1),
    PAST    ("Past",     "#6b7280", 0);

    private final String label;
    private final String hex;
    private final int baseHours;

    Priority(String label, String hex, int baseHours) {
        this.label = label; this.hex = hex; this.baseHours = baseHours;
    }

    public String getLabel()    { return label; }
    public String getHex()      { return hex; }
    public int    getBaseHours(){ return baseHours; }
}
