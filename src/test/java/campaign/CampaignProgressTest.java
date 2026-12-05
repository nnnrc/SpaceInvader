package campaign;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CampaignProgressTest {

    @Test
    void savedStageIsUsedWhenItIsInRange() {
        assertEquals(4, CampaignProgress.resolveStage(4, 7));
    }

    @Test
    void savedStageIsKeptInsideTheExistingStages() {
        assertEquals(1, CampaignProgress.resolveStage(0, 7));
        assertEquals(7, CampaignProgress.resolveStage(99, 7));
    }
}
