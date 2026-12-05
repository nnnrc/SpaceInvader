package campaign;

/**
 * Manages campaign progression and unlocked stages.
 */
public class CampaignManager {
    private static int maxCampaignStage = 1;
    private static boolean allStagesCleared;

    public static int getMaxCampaignStage() {
        return maxCampaignStage;
    }

    public static void updateMaxCampaignStage(int stage) {
        maxCampaignStage = Math.max(maxCampaignStage, stage);
    }

    public static boolean isAllStagesCleared() {
        return allStagesCleared;
    }

    public static void markAllStagesCleared() {
        allStagesCleared = true;
    }

    /** Replaces the progress with the values loaded from the save. */
    public static void restore(final int stage, final boolean allCleared) {
        maxCampaignStage = stage;
        allStagesCleared = allCleared;
    }

    /**
     * Returns the stage Continue starts from, or 0 when there is nothing to
     * continue: no stage cleared yet, or every stage cleared.
     */
    public static int getContinueStage() {
        if (allStagesCleared || maxCampaignStage <= 1)
            return 0;
        return maxCampaignStage;
    }
}
