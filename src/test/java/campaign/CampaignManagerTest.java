package campaign;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CampaignManagerTest {

    private int savedStage;
    private boolean savedAllCleared;

    @BeforeEach
    void rememberProgress() {
        savedStage = CampaignManager.getMaxCampaignStage();
        savedAllCleared = CampaignManager.isAllStagesCleared();
    }

    @AfterEach
    void restoreProgress() {
        CampaignManager.restore(savedStage, savedAllCleared);
    }

    @Test
    void continueIsDisabledBeforeAnyStageIsCleared() {
        CampaignManager.restore(1, false);
        assertEquals(0, CampaignManager.getContinueStage());
    }

    @Test
    void continueStartsFromTheHighestReachedStage() {
        CampaignManager.restore(4, false);
        assertEquals(4, CampaignManager.getContinueStage());
    }

    @Test
    void continueIsDisabledAfterAllStagesAreCleared() {
        CampaignManager.restore(7, true);
        assertEquals(0, CampaignManager.getContinueStage());
    }

    @Test
    void aLowerStageDoesNotLowerTheProgress() {
        CampaignManager.restore(4, false);
        CampaignManager.updateMaxCampaignStage(2);
        assertEquals(4, CampaignManager.getMaxCampaignStage());
    }
}
