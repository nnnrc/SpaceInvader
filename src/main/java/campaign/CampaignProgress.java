package campaign;

import java.util.prefs.Preferences;

/** Saves the campaign progress between game sessions. */
public final class CampaignProgress {

    private static final String STAGE_KEY = "highestStage";
    private static final String CLEARED_KEY = "allStagesCleared";

    private CampaignProgress() {
    }

    /** Loads the saved progress into CampaignManager. */
    public static void load() {
        int stage = resolveStage(prefs().getInt(STAGE_KEY, 1),
                CampaignStageData.getTotalStages());
        CampaignManager.restore(stage, prefs().getBoolean(CLEARED_KEY, false));
    }

    /** Saves the progress held by CampaignManager. */
    public static void save() {
        prefs().putInt(STAGE_KEY, CampaignManager.getMaxCampaignStage());
        prefs().putBoolean(CLEARED_KEY, CampaignManager.isAllStagesCleared());
    }

    /** Keeps a saved stage inside the existing stages. */
    static int resolveStage(final int saved, final int totalStages) {
        return Math.max(1, Math.min(saved, totalStages));
    }

    /** Looked up on each call, so tests of resolveStage never open the real store. */
    private static Preferences prefs() {
        return Preferences.userNodeForPackage(CampaignProgress.class);
    }
}
