public class LowStockMonitoring {
    private int threshold;

    public LowStockMonitoring(int thresholdValue) {
        if (thresholdValue < 0) {
            this.threshold = 0;
        } else {
            this.threshold = thresholdValue;
        }
    }

    public void updateThresholdValue(int updatedThreshold) {
        if (updatedThreshold >= 0) {
            this.threshold = updatedThreshold;
        }
    }

    public int getThresholdValue() {
        return this.threshold;
    }

    public String stockStatus(int quantity) {
        if (threshold < 0 || quantity < 0) {
            return "It can't be a negative number";
        } else {
            if (quantity < threshold) {
                return "Low stock";
            } else {
                return "High stock";
            }
        }
    }
}
