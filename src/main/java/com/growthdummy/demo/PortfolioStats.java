package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class PortfolioStats {

    private PortfolioStats() {
    }

    public static int count(List<Portfolio> items) {
        return items == null ? 0 : items.size();
    }
}
