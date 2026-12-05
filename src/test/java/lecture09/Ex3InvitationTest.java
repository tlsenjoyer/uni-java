package lecture09;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayDeque;
import java.util.List;
import org.junit.jupiter.api.Test;

// "throws Exception" on the tests lets them compile whatever throws clauses you add.
class Ex3InvitationTest {
    @Test
    void nextNameThrowsCheckedWhenUnavailable() throws Exception {
        var e = assertThrows(WaitlistUnavailableException.class,
                () -> Ex3Invitation.nextName(new ArrayDeque<>(List.of("Борис")), false));
        assertEquals("Сервис недоступен", e.getMessage());
    }

    @Test
    void invitationTextPassesFailureUp() throws Exception {
        assertThrows(WaitlistUnavailableException.class,
                () -> Ex3Invitation.invitationText(new ArrayDeque<>(List.of("Борис")), false));
        assertEquals("Приглашение: Борис", Ex3Invitation.invitationText(new ArrayDeque<>(List.of("Борис")), true));
        assertEquals("Никто не ждёт", Ex3Invitation.invitationText(new ArrayDeque<>(), true));
    }

    @Test
    void showInvitationHandlesFailure() throws Exception {
        assertEquals("Не удалось получить список. Повторите позже",
                Ex3Invitation.showInvitation(new ArrayDeque<>(List.of("Борис")), false));
        assertEquals("Приглашение: Борис", Ex3Invitation.showInvitation(new ArrayDeque<>(List.of("Борис")), true));
    }

    @Test
    void showInvitationDeclaresNoThrows() throws Exception {
        var m = Ex3Invitation.class.getMethod("showInvitation", java.util.Queue.class, boolean.class);
        assertEquals(0, m.getExceptionTypes().length, "showInvitation handles everything, so it needs no throws");
    }
}
