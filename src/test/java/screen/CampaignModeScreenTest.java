package screen;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CampaignModeScreenTest {

    @Test
    void cursorStartsOnContinueWhenItIsAvailable() {
        assertEquals(CampaignModeScreen.CONTINUE,
                CampaignModeScreen.initialSelection(true));
    }

    @Test
    void cursorStartsOnNewGameWhenContinueIsDisabled() {
        assertEquals(CampaignModeScreen.NEW_GAME,
                CampaignModeScreen.initialSelection(false));
    }

    @Test
    void selectionMovesOneStepWhenContinueIsAvailable() {
        assertEquals(CampaignModeScreen.CONTINUE,
                CampaignModeScreen.move(CampaignModeScreen.NEW_GAME, 1, true));
    }

    @Test
    void disabledContinueIsSkippedInBothDirections() {
        assertEquals(CampaignModeScreen.BACK,
                CampaignModeScreen.move(CampaignModeScreen.NEW_GAME, 1, false));
        assertEquals(CampaignModeScreen.NEW_GAME,
                CampaignModeScreen.move(CampaignModeScreen.BACK, -1, false));
    }

    @Test
    void selectionWrapsAround() {
        assertEquals(CampaignModeScreen.NEW_GAME,
                CampaignModeScreen.move(CampaignModeScreen.BACK, 1, true));
        assertEquals(CampaignModeScreen.BACK,
                CampaignModeScreen.move(CampaignModeScreen.NEW_GAME, -1, false));
    }
}
